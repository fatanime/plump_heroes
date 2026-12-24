package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.i18n.localizedName
import com.example.i18n.tr
import com.example.model.*
import com.example.ui.components.ArtifactItemView
import com.example.ui.components.getRarityColor
import com.example.ui.theme.*

@Composable
fun ForgeScreen(
    artifacts: List<Artifact>,
    selectedArtifactIds: List<String>,
    equippedArtifactIds: Set<String> = emptySet(),
    allHeroes: List<HeroCard> = emptyList(),
    playerLevel: Int = 1,
    isHoningTutorialCompleted: Boolean = true,
    playerGold: Int = 0,
    onToggleSelectArtifact: (String) -> Unit,
    onCombineArtifacts: () -> Unit,
    onSellArtifact: ((String, Int) -> Unit)? = null,
    onEnhanceArtifact: ((String) -> Boolean)? = null,
    onCompleteHoningTutorial: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var forgeModeTab by remember { mutableIntStateOf(0) } // 0: Synthesis, 1: Honing
    var slotFilter by remember { mutableStateOf<ArtifactSlot?>(null) }
    var honingSlotFilter by remember { mutableStateOf<ArtifactSlot?>(null) }
    var artifactToSell by remember { mutableStateOf<Artifact?>(null) }
    var artifactToEnhance by remember { mutableStateOf<Artifact?>(null) }
    var honingTutorialStep by remember { mutableIntStateOf(0) } // 0: Greenpie, 1: Bluesweet

    val isHoningUnlocked = playerLevel >= FORGE_HONING_MIN_PLAYER_LEVEL

    // Map artifactId -> hero display name for Honing list
    val artifactOwnerMap = remember(allHeroes) {
        val map = mutableMapOf<String, String>()
        allHeroes.forEach { hero ->
            hero.equippedArtifactIds.forEach { artId ->
                map[artId] = hero.localizedName()
            }
        }
        map
    }

    // Only unequipped artifacts can be used in synthesis
    val availableArtifacts = artifacts.filter { it.id !in equippedArtifactIds }
    val filteredArtifacts = availableArtifacts.filter { slotFilter == null || it.slot == slotFilter }
    val honingFilteredArtifacts = artifacts
        .filter { honingSlotFilter == null || it.slot == honingSlotFilter }
        .sortedWith(compareByDescending<Artifact> { it.id in artifactOwnerMap }.thenByDescending { it.enhanceLevel }.thenByDescending { it.rarity.ordinal })
    val selectedArtifacts = selectedArtifactIds.mapNotNull { id -> artifacts.firstOrNull { it.id == id } }

    val canCombine = selectedArtifacts.size == 3 &&
        selectedArtifacts.map { it.rarity }.distinct().size == 1

    val currentRarity = selectedArtifacts.firstOrNull()?.rarity
    val combineCost = when (currentRarity) {
        CardRarity.BASIC -> 100
        CardRarity.SPECIAL -> 200
        CardRarity.RARE -> 400
        else -> 0
    }
    val hasEnoughGold = playerGold >= combineCost
    val canCombineWithGold = canCombine && hasEnoughGold
    val targetRarity = when (currentRarity) {
        CardRarity.BASIC -> CardRarity.SPECIAL
        CardRarity.SPECIAL -> CardRarity.RARE
        CardRarity.RARE -> CardRarity.MYTHIC
        CardRarity.MYTHIC -> CardRarity.MYTHIC
        null -> null
    }

    val majoritySlot = selectedArtifacts
        .groupingBy { it.slot }
        .eachCount()
        .entries
        .firstOrNull { it.value >= 2 }
        ?.key

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(GameBgDark)
            .padding(horizontal = 12.dp)
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = tr("Кузница Артефактов", "Artifact Forge"),
            fontSize = 17.sp,
            fontWeight = FontWeight.ExtraBold,
            color = GameGoldLight
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Top Forge Mode Tabs: Synthesis vs Honing
        TabRow(
            selectedTabIndex = forgeModeTab,
            containerColor = GameSurfaceDark,
            contentColor = GameGold,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
        ) {
            Tab(
                selected = forgeModeTab == 0,
                onClick = { forgeModeTab = 0 },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("forge_tab_synthesis"),
                text = {
                    Text(
                        text = tr("⚒️ Синтез", "⚒️ Synthesis"),
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            )
            Tab(
                selected = forgeModeTab == 1,
                onClick = { forgeModeTab = 1 },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("forge_tab_honing"),
                text = {
                    Text(
                        text = if (isHoningUnlocked) {
                            tr("✨ Заточка", "✨ Honing")
                        } else {
                            tr("🔒 Заточка ($FORGE_HONING_MIN_PLAYER_LEVEL ур.)", "🔒 Honing (Lv.$FORGE_HONING_MIN_PLAYER_LEVEL)")
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (forgeModeTab == 0) {
            // -----------------------------
            // TAB 0: SYNTHESIS
            // -----------------------------
            Text(
                text = tr(
                    "Синтезируйте 3 артефакта одной редкости! Если 2 из 3 одного типа — результат сохранит этот тип.",
                    "Synthesize 3 artifacts of the same rarity! If 2 of 3 share a type, the result keeps that type."
                ),
                fontSize = 11.sp,
                color = Color(0xFFAFA2C6)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // FORGE ANVIL CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = GameSurfaceDark),
                border = BorderStroke(1.5.dp, if (canCombine) GameGold else Color(0xFF4C3E6B))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (targetRarity != null) {
                            val slotSuffix = majoritySlot?.let { " • ${it.localizedName()}" } ?: ""
                            tr(
                                "Результат: 1x Артефакт [${targetRarity.localizedName()}$slotSuffix]",
                                "Result: 1x Artifact [${targetRarity.localizedName()}$slotSuffix]"
                            )
                        } else {
                            tr("Выберите 3 артефакта одной редкости", "Select 3 artifacts of the same rarity")
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (targetRarity != null) getRarityColor(targetRarity) else Color.White
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        repeat(3) { slotIdx ->
                            val art = selectedArtifacts.getOrNull(slotIdx)
                            ForgeSlot(
                                artifact = art,
                                onRemove = { art?.let { onToggleSelectArtifact(it.id) } }
                            )
                        }
                    }

                    Button(
                        onClick = onCombineArtifacts,
                        enabled = canCombineWithGold,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GameGold,
                            contentColor = Color.Black,
                            disabledContainerColor = Color(0xFF2C2241),
                            disabledContentColor = Color(0xFF675B83)
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("combine_artifacts_button")
                    ) {
                        Text("✨", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when {
                                !canCombine -> tr(
                                    "ВЫБЕРИТЕ 3 АРТЕФАКТА (${selectedArtifacts.size}/3)",
                                    "SELECT 3 ARTIFACTS (${selectedArtifacts.size}/3)"
                                )
                                !hasEnoughGold -> tr(
                                    "НЕДОСТАТОЧНО МОНЕТ ($combineCost 🪙)",
                                    "NOT ENOUGH COINS ($combineCost 🪙)"
                                )
                                else -> tr(
                                    "ВЫКОВАТЬ АРТЕФАКТ ($combineCost 🪙)",
                                    "FORGE ARTIFACT ($combineCost 🪙)"
                                )
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = tr(
                    "Продай лишние артефакты долгим нажатием на лишний артефакт.",
                    "Long-press a spare artifact to sell it."
                ),
                fontSize = 11.sp,
                color = Color(0xFFFFD54F),
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterTabButton(label = tr("Все", "All"), isSelected = slotFilter == null, onClick = { slotFilter = null }, modifier = Modifier.weight(1f))
                FilterTabButton(label = tr("Оружие", "Weapons"), isSelected = slotFilter == ArtifactSlot.WEAPON, onClick = { slotFilter = ArtifactSlot.WEAPON }, modifier = Modifier.weight(1f))
                FilterTabButton(label = tr("Доспехи", "Armor"), isSelected = slotFilter == ArtifactSlot.ARMOR, onClick = { slotFilter = ArtifactSlot.ARMOR }, modifier = Modifier.weight(1f))
                FilterTabButton(label = tr("Реликвии", "Relics"), isSelected = slotFilter == ArtifactSlot.RELIC, onClick = { slotFilter = ArtifactSlot.RELIC }, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = tr("Ваш инвентарь (${filteredArtifacts.size}):", "Your inventory (${filteredArtifacts.size}):"),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(filteredArtifacts, key = { it.id }) { artifact ->
                    val isSelected = selectedArtifactIds.contains(artifact.id)
                    ArtifactItemView(
                        artifact = artifact,
                        isSelected = isSelected,
                        onClick = { onToggleSelectArtifact(artifact.id) },
                        onLongClick = { artifactToSell = artifact }
                    )
                }
            }
        } else {
            // -----------------------------
            // TAB 1: HONING (ENHANCEMENT)
            // -----------------------------
            if (!isHoningUnlocked) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                        .testTag("forge_honing_locked_card"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = GameSurfaceDark),
                    border = BorderStroke(1.5.dp, Color(0xFF7D5EA8))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = tr("Закрыто", "Locked"),
                            tint = GameGold,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = tr(
                                "Заточка откроется на $FORGE_HONING_MIN_PLAYER_LEVEL уровне игрока!",
                                "Honing unlocks at player level $FORGE_HONING_MIN_PLAYER_LEVEL!"
                            ),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GameGoldLight,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = tr(
                                "Ваш текущий уровень: $playerLevel / $FORGE_HONING_MIN_PLAYER_LEVEL. Повышайте уровень, чтобы усиливать оружие, доспехи и реликвии до (+$ARTIFACT_MAX_ENHANCE_LEVEL).",
                                "Your current level: $playerLevel / $FORGE_HONING_MIN_PLAYER_LEVEL. Level up to enhance weapons, armor, and relics up to (+$ARTIFACT_MAX_ENHANCE_LEVEL)."
                            ),
                            fontSize = 12.sp,
                            color = Color(0xFFC9BDDF),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                Text(
                    text = tr(
                        "Нажмите на любое оружие, доспех или реликвию, чтобы усилить до (+$ARTIFACT_MAX_ENHANCE_LEVEL).",
                        "Tap any weapon, armor, or relic to enhance it up to (+$ARTIFACT_MAX_ENHANCE_LEVEL)."
                    ),
                    fontSize = 11.sp,
                    color = Color(0xFFAFA2C6)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterTabButton(label = tr("Все", "All"), isSelected = honingSlotFilter == null, onClick = { honingSlotFilter = null }, modifier = Modifier.weight(1f))
                    FilterTabButton(label = tr("Оружие", "Weapons"), isSelected = honingSlotFilter == ArtifactSlot.WEAPON, onClick = { honingSlotFilter = ArtifactSlot.WEAPON }, modifier = Modifier.weight(1f))
                    FilterTabButton(label = tr("Доспехи", "Armor"), isSelected = honingSlotFilter == ArtifactSlot.ARMOR, onClick = { honingSlotFilter = ArtifactSlot.ARMOR }, modifier = Modifier.weight(1f))
                    FilterTabButton(label = tr("Реликвии", "Relics"), isSelected = honingSlotFilter == ArtifactSlot.RELIC, onClick = { honingSlotFilter = ArtifactSlot.RELIC }, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = tr(
                        "Доступно снаряжения (${honingFilteredArtifacts.size}):",
                        "Available gear (${honingFilteredArtifacts.size}):"
                    ),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                if (honingFilteredArtifacts.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tr("У вас пока нет артефактов этой категории.", "You have no artifacts in this category yet."),
                            fontSize = 12.sp,
                            color = Color(0xFFAFA2C6),
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("forge_honing_list"),
                        contentPadding = PaddingValues(bottom = 80.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(honingFilteredArtifacts, key = { "hone_${it.id}" }) { artifact ->
                            val ownerName = artifactOwnerMap[artifact.id]
                            val ownerCaption = ownerName?.let { tr("На героине: $it", "Equipped: $it") }
                            ArtifactItemView(
                                artifact = artifact,
                                equippedHeroName = ownerCaption,
                                onClick = { artifactToEnhance = artifact },
                                modifier = Modifier.testTag("hone_item_${artifact.id}")
                            )
                        }
                    }
                }
            }
        }

        // Sell Dialog (Synthesis tab)
        if (artifactToSell != null) {
            val art = artifactToSell!!
            val price = artifactSellPrice(art)
            AlertDialog(
                onDismissRequest = { artifactToSell = null },
                title = {
                    Text(
                        text = tr("Продажа артефакта", "Sell Artifact"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = tr(
                                "Вы хотите продать [${art.localizedName()}]?",
                                "Do you want to sell [${art.localizedName()}]?"
                            ),
                            fontSize = 13.5.sp,
                            color = Color(0xFFDDD2F0)
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFF1B142D),
                            border = BorderStroke(1.dp, GameGold),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = tr("Цена продажи:", "Sell price:"), fontSize = 12.sp, color = Color(0xFFAFA2C6))
                                Text(text = "+$price 🪙", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = GameGoldLight)
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            onSellArtifact?.invoke(art.id, price)
                            artifactToSell = null
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GameGold,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text(tr("Продать", "Sell"), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                },
                dismissButton = {
                    OutlinedButton(
                        onClick = { artifactToSell = null },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = BorderStroke(1.dp, Color(0xFF5A497A)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text(tr("Отмена", "Cancel"), fontSize = 13.sp)
                    }
                },
                containerColor = GameSurfaceDark,
                shape = RoundedCornerShape(14.dp)
            )
        }

        // Honing Confirmation Dialog
        artifactToEnhance?.let { currentArt ->
            // Refresh from latest artifacts list so repeated clicks reflect updated level
            val liveArt = artifacts.firstOrNull { it.id == currentArt.id } ?: currentArt
            val isMaxed = liveArt.enhanceLevel >= ARTIFACT_MAX_ENHANCE_LEVEL
            val cost = artifactHoningCost(liveArt)
            val canAfford = playerGold >= cost
            val curAtk = liveArt.effectiveAtkBonus()
            val curArmor = liveArt.effectiveArmorBonus()
            val curHp = liveArt.effectiveHpBonus()
            val nextArt = liveArt.copy(enhanceLevel = (liveArt.enhanceLevel + 1).coerceAtMost(ARTIFACT_MAX_ENHANCE_LEVEL))
            val nextAtk = nextArt.effectiveAtkBonus()
            val nextArmor = nextArt.effectiveArmorBonus()
            val nextHp = nextArt.effectiveHpBonus()
            val ownerName = artifactOwnerMap[liveArt.id]

            AlertDialog(
                onDismissRequest = { artifactToEnhance = null },
                modifier = Modifier.testTag("forge_honing_confirm_dialog"),
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = liveArt.localizedName(),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.5.sp,
                            color = Color.White,
                            softWrap = true
                        )
                        Text(
                            text = if (isMaxed) {
                                tr("Максимальное усиление (+$ARTIFACT_MAX_ENHANCE_LEVEL)", "Max enhancement (+$ARTIFACT_MAX_ENHANCE_LEVEL)")
                            } else {
                                tr(
                                    "Заточка: (+${liveArt.enhanceLevel}) → (+${nextArt.enhanceLevel})",
                                    "Enhancement: (+${liveArt.enhanceLevel}) → (+${nextArt.enhanceLevel})"
                                )
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = GameGoldLight
                        )
                        if (!ownerName.isNullOrBlank()) {
                            Text(
                                text = tr("На героине: $ownerName", "Equipped on: $ownerName"),
                                fontSize = 11.sp,
                                color = Color(0xFF81C784),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFF1B142D),
                            border = BorderStroke(1.dp, getRarityColor(liveArt.rarity)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = tr("Эффект улучшения:", "Upgrade effect:"),
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFD8CBEF)
                                )
                                if (curAtk != 0 || nextAtk != curAtk) {
                                    Text(
                                        text = if (isMaxed) {
                                            tr("⚔️ Атака: +$curAtk", "⚔️ Attack: +$curAtk")
                                        } else {
                                            tr(
                                                "⚔️ Атака: +$curAtk → +$nextAtk (+${nextAtk - curAtk})",
                                                "⚔️ Attack: +$curAtk → +$nextAtk (+${nextAtk - curAtk})"
                                            )
                                        },
                                        fontSize = 12.5.sp,
                                        color = StatAtkBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (curArmor != 0 || nextArmor != curArmor) {
                                    Text(
                                        text = if (isMaxed) {
                                            tr("🛡️ Броня: +$curArmor", "🛡️ Armor: +$curArmor")
                                        } else {
                                            tr(
                                                "🛡️ Броня: +$curArmor → +$nextArmor (+${nextArmor - curArmor})",
                                                "🛡️ Armor: +$curArmor → +$nextArmor (+${nextArmor - curArmor})"
                                            )
                                        },
                                        fontSize = 12.5.sp,
                                        color = StatArmorSteel,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (curHp != 0 || nextHp != curHp) {
                                    Text(
                                        text = if (isMaxed) {
                                            tr("❤️ Здоровье: +$curHp", "❤️ Health: +$curHp")
                                        } else {
                                            tr(
                                                "❤️ Здоровье: +$curHp → +$nextHp (+${nextHp - curHp})",
                                                "❤️ Health: +$curHp → +$nextHp (+${nextHp - curHp})"
                                            )
                                        },
                                        fontSize = 12.5.sp,
                                        color = StatHpRed,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        if (!isMaxed) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFF1B142D),
                                border = BorderStroke(1.dp, if (canAfford) GameGold else Color(0xFFE57373)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = tr("Стоимость:", "Cost:"), fontSize = 12.sp, color = Color(0xFFAFA2C6))
                                    Text(
                                        text = "$cost 🪙",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (canAfford) GameGoldLight else Color(0xFFFF8A80)
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (!isMaxed && onEnhanceArtifact?.invoke(liveArt.id) == true) {
                                if (liveArt.enhanceLevel + 1 >= ARTIFACT_MAX_ENHANCE_LEVEL) {
                                    artifactToEnhance = null
                                }
                            }
                        },
                        enabled = !isMaxed && canAfford,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GameGold,
                            contentColor = Color.Black,
                            disabledContainerColor = Color(0xFF2C2241),
                            disabledContentColor = Color(0xFF7D7094)
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("forge_honing_upgrade_button")
                    ) {
                        Text(
                            text = if (isMaxed) tr("Максимум", "Maxed") else tr("Улучшить", "Upgrade"),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 13.sp
                        )
                    }
                },
                dismissButton = {
                    OutlinedButton(
                        onClick = { artifactToEnhance = null },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        border = BorderStroke(1.dp, Color(0xFF5A497A)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("forge_honing_cancel_button")
                    ) {
                        Text(tr("Отмена", "Cancel"), fontSize = 13.sp)
                    }
                },
                containerColor = GameSurfaceDark,
                shape = RoundedCornerShape(14.dp)
            )
        }

        // First-visit 2-screen Honing Tutorial (Greenpie -> Bluesweet)
        if (forgeModeTab == 1 && isHoningUnlocked && !isHoningTutorialCompleted) {
            val isFirstStep = honingTutorialStep == 0
            val speakerName = if (isFirstStep) tr("Гринпай", "Greenpie") else tr("Блюсвит", "Bluesweet")
            val speakerDrawable = if (isFirstStep) R.drawable.fairy_greenpie else R.drawable.fairy_bluesweet
            val speakerAccent = if (isFirstStep) Color(0xFF66BB6A) else Color(0xFFEC407A)
            val tutorialText = if (isFirstStep) {
                tr("Здесь вы можете улучшить свое оружие.", "Here you can enhance your equipment.")
            } else {
                tr("Любой каприз за золотишко!", "Anything you wish for a bit of gold!")
            }

            Dialog(onDismissRequest = {}) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = GameSurfaceDark,
                    border = BorderStroke(2.dp, speakerAccent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("forge_honing_tutorial_dialog")
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = speakerDrawable),
                            contentDescription = speakerName,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(120.dp)
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = speakerAccent.copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, speakerAccent)
                        ) {
                            Text(
                                text = speakerName,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = tutorialText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFFFF8E8),
                            textAlign = TextAlign.Center,
                            lineHeight = 20.sp
                        )
                        Text(
                            text = "${honingTutorialStep + 1} / 2",
                            fontSize = 11.sp,
                            color = Color(0xFFAFA2C6),
                            fontWeight = FontWeight.Bold
                        )
                        Button(
                            onClick = {
                                if (isFirstStep) {
                                    honingTutorialStep = 1
                                } else {
                                    honingTutorialStep = 0
                                    onCompleteHoningTutorial?.invoke()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GameGold,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("forge_honing_tutorial_next")
                        ) {
                            Text(
                                text = if (isFirstStep) tr("Далее", "Next") else tr("Понятно!", "Got it!"),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.5.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ForgeSlot(
    artifact: Artifact?,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .size(64.dp)
            .clickable(enabled = artifact != null, onClick = onRemove),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B142D)),
        border = BorderStroke(
            1.5.dp,
            if (artifact != null) getRarityColor(artifact.rarity) else Color(0xFF453664)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (artifact != null) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = artifact.iconSymbol, fontSize = 20.sp)
                    Text(
                        text = artifact.rarity.localizedName().take(4),
                        fontSize = 8.sp,
                        color = getRarityColor(artifact.rarity),
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = tr("Пустой слот", "Empty slot"),
                    tint = Color(0xFF5A497A),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
