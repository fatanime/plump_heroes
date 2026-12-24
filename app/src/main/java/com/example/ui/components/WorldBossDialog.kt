package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.i18n.tr
import com.example.model.*
import com.example.ui.theme.*

@Composable
fun WorldBossDialog(
    profile: PlayerProfile,
    chapters: List<CampaignChapter> = emptyList(),
    onStartBattle: () -> Unit,
    onClaimMilestone: (Int) -> Unit,
    onDismiss: () -> Unit,
    onEditSquad: (() -> Unit)? = null,
    nowMs: Long = System.currentTimeMillis()
) {
    val bossConfig = remember(nowMs) { resolveCurrentWeeklyWorldBoss(nowMs) }
    val totalDmg = remember(profile.worldBossWeekKey, profile.worldBossTotalDamage, nowMs) {
        computeWorldBossTotalDamageThisWeek(profile, nowMs)
    }
    val claimedMilestones = remember(profile.worldBossWeekKey, profile.worldBossClaimedMilestones, nowMs) {
        computeWorldBossClaimedMilestonesThisWeek(profile, nowMs)
    }
    val remainingAttempts = remember(
        profile.worldBossAttemptsDate,
        profile.worldBossAttemptsUsedToday,
        profile.maxSeenTimestamp,
        nowMs
    ) {
        computeWorldBossRemainingAttemptsToday(profile, nowMs)
    }

    val isUnlocked = remember(chapters) { isWorldBossUnlocked(chapters) }
    val canFight = isUnlocked && remainingAttempts > 0
    val progressFraction = (totalDmg.toFloat() / bossConfig.maxPoolHp.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    val bossPortraitRes = remember(bossConfig.bossHeroId) {
        resolveHeroImageForEnemyTier(bossConfig.bossHeroId, ENEMY_PORTRAIT_TIER_3, R.drawable.app_logo)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 520.dp)
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .testTag("world_boss_dialog"),
            shape = RoundedCornerShape(18.dp),
            color = GameSurfaceDark,
            border = BorderStroke(1.8.dp, Color(0xFFFF7043))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Hero Banner Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(166.dp)
                ) {
                    Image(
                        painter = painterResource(id = bossConfig.backgroundRes),
                        contentDescription = tr(bossConfig.nameRu, bossConfig.nameEn),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xEE12091E),
                                        Color(0xAA1B0A18),
                                        Color(0x5512091E)
                                    )
                                )
                            )
                    )

                    Image(
                        painter = painterResource(id = bossPortraitRes),
                        contentDescription = tr(bossConfig.nameRu, bossConfig.nameEn),
                        contentScale = ContentScale.Fit,
                        alignment = Alignment.BottomEnd,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 8.dp)
                            .size(148.dp)
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(4.dp)
                            .testTag("world_boss_close_button")
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xBB160E24),
                            border = BorderStroke(1.dp, Color(0xFF7D5EA8))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = tr("Закрыть", "Close"),
                                tint = Color.White,
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(18.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth(0.68f)
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xCC5A1320),
                            border = BorderStroke(1.dp, Color(0xFFFF7043))
                        ) {
                            Text(
                                text = tr(bossConfig.titleRu, bossConfig.titleEn),
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFFFCCBC),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = tr(bossConfig.nameRu, bossConfig.nameEn),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = tr(
                                "Попыток сегодня: $remainingAttempts/$WORLD_BOSS_DAILY_ATTEMPTS",
                                "Attempts today: $remainingAttempts/$WORLD_BOSS_DAILY_ATTEMPTS"
                            ),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (remainingAttempts > 0) GameGoldLight else Color(0xFFFFAB91)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Single-stage rules card
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFF1D132B),
                        border = BorderStroke(1.dp, Color(0xFF5D3A4F)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = tr(
                                "Единый бой против босса с общим запасом HP всех волн. Побеждённые спутники заменяются со следующего хода. Каждый заход — 3 новые карты поддержки!",
                                "Single battle against the boss with a shared HP pool of all waves. Defeated companions are replaced next turn. Each entry brings 3 fresh companions!"
                            ),
                            fontSize = 11.sp,
                            color = Color(0xFFDCD0EC),
                            lineHeight = 15.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                        )
                    }

                    // Weekly Damage Progress Bar
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tr("Урон за неделю", "Weekly Damage"),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE1D5F5)
                            )
                            Text(
                                text = "$totalDmg / ${bossConfig.maxPoolHp} 🔥",
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(0xFFFFAB91),
                                modifier = Modifier.testTag("world_boss_damage_text")
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFF211633))
                                .border(1.dp, Color(0xFF5D3A4F), RoundedCornerShape(6.dp))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(progressFraction)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(Color(0xFFD84315), Color(0xFFFF7043), GameGold)
                                        )
                                    )
                            )
                        }
                    }

                    // Milestones
                    Text(
                        text = tr("Награды за суммарный урон:", "Cumulative Damage Rewards:"),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = GameGoldLight
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        bossConfig.milestones.forEach { milestone ->
                            val isReached = totalDmg >= milestone.damageThreshold
                            val isClaimed = milestone.damageThreshold in claimedMilestones
                            val canClaim = isReached && !isClaimed

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = when {
                                    isClaimed -> Color(0xFF1A2923)
                                    canClaim -> Color(0xFF3A251B)
                                    else -> Color(0xFF1D1530)
                                },
                                border = BorderStroke(
                                    1.2.dp,
                                    when {
                                        isClaimed -> Color(0xFF4CAF50)
                                        canClaim -> GameGold
                                        else -> Color(0xFF40315E)
                                    }
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = tr(
                                                "${milestone.damageThreshold} урона",
                                                "${milestone.damageThreshold} damage"
                                            ),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "+${milestone.rewardGold}💰  +${milestone.rewardGems}💎  +${milestone.rewardShards}🧩",
                                            fontSize = 10.5.sp,
                                            color = GameGoldLight,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    when {
                                        isClaimed -> Text(
                                            text = tr("Получено ✓", "Claimed ✓"),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF81C784)
                                        )
                                        canClaim -> Button(
                                            onClick = { onClaimMilestone(milestone.damageThreshold) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = GameGold,
                                                contentColor = Color.Black
                                            ),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("world_boss_claim_${milestone.damageThreshold}")
                                        ) {
                                            Text(
                                                text = tr("Забрать", "Claim"),
                                                fontSize = 11.5.sp,
                                                fontWeight = FontWeight.Black,
                                                maxLines = 1,
                                                softWrap = false
                                            )
                                        }
                                        else -> Text(
                                            text = "${totalDmg}/${milestone.damageThreshold}",
                                            fontSize = 10.5.sp,
                                            color = Color(0xFFAFA2C6),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Action buttons: Edit Squad + Launch
                    if (isUnlocked && onEditSquad != null) {
                        OutlinedButton(
                            onClick = onEditSquad,
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = GameGoldLight),
                            border = BorderStroke(1.dp, GameGold.copy(alpha = 0.7f)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("world_boss_edit_squad_button")
                        ) {
                            Text(
                                text = tr("Выбрать отряд", "Choose Squad"),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }

                    Button(
                        onClick = onStartBattle,
                        enabled = canFight,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE64A19),
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFF2B223B),
                            disabledContentColor = Color(0xFF9C8FB3)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("world_boss_fight_button")
                    ) {
                        if (!isUnlocked) {
                            Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = tr(
                                    "Пройдите всю Карьеру",
                                    "Clear the entire Career"
                                ),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp
                            )
                        } else if (remainingAttempts <= 0) {
                            Text(
                                text = tr("Попытки на сегодня закончились", "No attempts left today"),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp
                            )
                        } else {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = tr("В БОЙ ($remainingAttempts/$WORLD_BOSS_DAILY_ATTEMPTS)", "FIGHT ($remainingAttempts/$WORLD_BOSS_DAILY_ATTEMPTS)"),
                                fontWeight = FontWeight.Black,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
