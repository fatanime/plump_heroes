package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.i18n.localizedEffectDescription
import com.example.i18n.localizedName
import com.example.model.Artifact
import com.example.model.ArtifactSlot
import com.example.model.effectiveArmorBonus
import com.example.model.effectiveAtkBonus
import com.example.model.effectiveHpBonus
import com.example.ui.theme.*

private fun cleanArtifactTitle(name: String): String {
    return name
        .replace("Базовая", "")
        .replace("Базовый", "")
        .replace("Базовое", "")
        .replace("Особая", "")
        .replace("Особый", "")
        .replace("Особое", "")
        .replace("Редкая", "")
        .replace("Редкий", "")
        .replace("Редкое", "")
        .replace("Мифическая", "")
        .replace("Мифический", "")
        .replace("Мифическое", "")
        .replace(Regex("\\s+"), " ")
        .trim()
}

fun cleanArtifactDescription(description: String): String {
    val trimmed = description.trim()
    val dotIndex = trimmed.indexOf(". ")
    if (dotIndex != -1) {
        val prefix = trimmed.substring(0, dotIndex)
        if (prefix.contains("к ") || prefix.contains("HP") || prefix.contains("атак") || prefix.contains("брон") || prefix.contains("здоров")) {
            return trimmed.substring(dotIndex + 2).trim()
        }
    }
    return trimmed
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ArtifactItemView(
    artifact: Artifact,
    isSelected: Boolean = false,
    equippedHeroName: String? = null,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val rarityColor = getRarityColor(artifact.rarity)
    val effAtk = artifact.effectiveAtkBonus()
    val effArmor = artifact.effectiveArmorBonus()
    val effHp = artifact.effectiveHpBonus()

    Card(
        modifier = modifier
            .testTag("artifact_${artifact.id}")
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            ),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(
            width = if (isSelected) 2.5.dp else 1.dp,
            color = if (isSelected) GameGold else rarityColor
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFF32284D) else GameCardBg
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon in rarity frame
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF140F22),
                border = BorderStroke(1.5.dp, rarityColor),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = artifact.iconSymbol, fontSize = 20.sp)
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Name column: strictly word-wrapped and never truncated
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.42f)
                    .padding(end = 6.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = cleanArtifactTitle(artifact.localizedName()),
                    color = Color.White,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.Bold,
                    softWrap = true,
                    maxLines = 3,
                    lineHeight = 14.sp
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(3.dp),
                        color = rarityColor.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = artifact.rarity.localizedName(),
                            fontSize = 8.5.sp,
                            color = rarityColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                    if (artifact.enhanceLevel > 0) {
                        Text(
                            text = "(+${artifact.enhanceLevel})",
                            fontSize = 10.sp,
                            color = GameGoldLight,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
                if (!equippedHeroName.isNullOrBlank()) {
                    Text(
                        text = equippedHeroName,
                        fontSize = 9.sp,
                        color = Color(0xFF81C784),
                        fontWeight = FontWeight.Bold,
                        softWrap = true,
                        maxLines = 2
                    )
                }
            }

            // Stats & Description taking remaining space (Line 2: Stats, Line 3: Cleaned Lore Description)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Line 2: Stats badges
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (effAtk != 0) {
                        Text(
                            text = (if (effAtk > 0) "+$effAtk" else "$effAtk") + " ⚔️",
                            color = if (effAtk > 0) StatAtkBlue else Color(0xFFFF8A80),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (effArmor != 0) {
                        Text(
                            text = (if (effArmor > 0) "+$effArmor" else "$effArmor") + " 🛡️",
                            color = if (effArmor > 0) StatArmorSteel else Color(0xFFFF8A80),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (effHp != 0) {
                        Text(
                            text = (if (effHp > 0) "+$effHp" else "$effHp") + " ❤️",
                            color = if (effHp > 0) StatHpRed else Color(0xFFFF8A80),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Line 3: Cleaned short description (max 2 lines, without duplicate stats)
                val cleanedDesc = cleanArtifactDescription(artifact.localizedEffectDescription())
                if (cleanedDesc.isNotBlank()) {
                    Text(
                        text = cleanedDesc,
                        fontSize = 9.sp,
                        color = Color(0xFFC0B3DC),
                        lineHeight = 11.5.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Slot badge
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0x33FFFFFF),
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = artifact.slot.localizedName(),
                    fontSize = 8.5.sp,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                )
            }
        }
    }
}
