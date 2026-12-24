package com.example.model

import com.example.R
import java.util.Calendar
import java.util.Locale

const val WORLD_BOSS_DAILY_ATTEMPTS = 2
const val WORLD_BOSS_MIN_PLAYER_LEVEL = 4

data class WorldBossMilestone(
    val damageThreshold: Int,
    val rewardGold: Int,
    val rewardGems: Int,
    val rewardShards: Int
)

data class WeeklyWorldBossConfig(
    val weekKey: String,
    val bossHeroId: String,
    val supportHeroIds: List<String>,
    val nameRu: String,
    val nameEn: String,
    val titleRu: String,
    val titleEn: String,
    val backgroundRes: Int,
    val maxPoolHp: Int,
    val milestones: List<WorldBossMilestone>
)

val WORLD_BOSS_MILESTONES = listOf(
    WorldBossMilestone(damageThreshold = 500, rewardGold = 400, rewardGems = 20, rewardShards = 5),
    WorldBossMilestone(damageThreshold = 1500, rewardGold = 750, rewardGems = 35, rewardShards = 8),
    WorldBossMilestone(damageThreshold = 3500, rewardGold = 1200, rewardGems = 55, rewardShards = 12),
    WorldBossMilestone(damageThreshold = 7000, rewardGold = 2000, rewardGems = 90, rewardShards = 18)
)

fun computeCurrentWorldBossWeekKey(nowMs: Long = System.currentTimeMillis()): String {
    val cal = Calendar.getInstance().apply {
        timeInMillis = nowMs
        firstDayOfWeek = Calendar.MONDAY
        minimalDaysInFirstWeek = 4
    }
    val year = cal.get(Calendar.YEAR)
    val week = cal.get(Calendar.WEEK_OF_YEAR)
    return String.format(Locale.US, "%d-W%02d", year, week)
}

fun resolveCurrentWeeklyWorldBoss(nowMs: Long = System.currentTimeMillis()): WeeklyWorldBossConfig {
    val cal = Calendar.getInstance().apply {
        timeInMillis = nowMs
        firstDayOfWeek = Calendar.MONDAY
    }
    val weekIndex = cal.get(Calendar.WEEK_OF_YEAR)
    val weekKey = computeCurrentWorldBossWeekKey(nowMs)
    return when (weekIndex % 4) {
        0 -> WeeklyWorldBossConfig(
            weekKey = weekKey,
            bossHeroId = "demoness",
            supportHeroIds = listOf("alisa", "vlasta", "isolda"),
            nameRu = "Владычица Разлома",
            nameEn = "Rift Sovereign",
            titleRu = "Еженедельный Мировой Босс",
            titleEn = "Weekly World Boss",
            backgroundRes = R.drawable.bg_lilith,
            maxPoolHp = 7000,
            milestones = WORLD_BOSS_MILESTONES
        )
        1 -> WeeklyWorldBossConfig(
            weekKey = weekKey,
            bossHeroId = "vlasta",
            supportHeroIds = listOf("baker", "alisa", "mi_and_na"),
            nameRu = "Алая Королева Власта",
            nameEn = "Crimson Queen Vlasta",
            titleRu = "Еженедельный Мировой Босс",
            titleEn = "Weekly World Boss",
            backgroundRes = R.drawable.bg_vlasta,
            maxPoolHp = 7000,
            milestones = WORLD_BOSS_MILESTONES
        )
        2 -> WeeklyWorldBossConfig(
            weekKey = weekKey,
            bossHeroId = "isolda",
            supportHeroIds = listOf("olga", "leya", "evanda"),
            nameRu = "Ледяная Царица Изольда",
            nameEn = "Frost Queen Isolda",
            titleRu = "Еженедельный Мировой Босс",
            titleEn = "Weekly World Boss",
            backgroundRes = R.drawable.bg_isolda,
            maxPoolHp = 7000,
            milestones = WORLD_BOSS_MILESTONES
        )
        else -> WeeklyWorldBossConfig(
            weekKey = weekKey,
            bossHeroId = "alisa",
            supportHeroIds = listOf("brunhilde", "iva", "witch"),
            nameRu = "Валькирия Алиса",
            nameEn = "Valkyrie Alice",
            titleRu = "Еженедельный Мировой Босс",
            titleEn = "Weekly World Boss",
            backgroundRes = R.drawable.bg_alisa,
            maxPoolHp = 7000,
            milestones = WORLD_BOSS_MILESTONES
        )
    }
}

fun computeWorldBossTotalDamageThisWeek(
    profile: PlayerProfile,
    nowMs: Long = System.currentTimeMillis()
): Int {
    val weekKey = computeCurrentWorldBossWeekKey(nowMs)
    return if (profile.worldBossWeekKey == weekKey) profile.worldBossTotalDamage.coerceAtLeast(0) else 0
}

fun computeWorldBossClaimedMilestonesThisWeek(
    profile: PlayerProfile,
    nowMs: Long = System.currentTimeMillis()
): Set<Int> {
    val weekKey = computeCurrentWorldBossWeekKey(nowMs)
    return if (profile.worldBossWeekKey == weekKey) profile.worldBossClaimedMilestones else emptySet()
}

fun computeWorldBossRemainingAttemptsToday(
    profile: PlayerProfile,
    nowMs: Long = System.currentTimeMillis()
): Int {
    if (nowMs + 5 * 60_000L < profile.maxSeenTimestamp) return 0
    val today = formatColiseumCalendarDate(nowMs)
    val used = if (profile.worldBossAttemptsDate == today) profile.worldBossAttemptsUsedToday else 0
    return (WORLD_BOSS_DAILY_ATTEMPTS - used).coerceIn(0, WORLD_BOSS_DAILY_ATTEMPTS)
}

fun hasClaimableWorldBossMilestones(
    profile: PlayerProfile,
    nowMs: Long = System.currentTimeMillis()
): Boolean {
    val dmg = computeWorldBossTotalDamageThisWeek(profile, nowMs)
    val claimed = computeWorldBossClaimedMilestonesThisWeek(profile, nowMs)
    return WORLD_BOSS_MILESTONES.any { dmg >= it.damageThreshold && it.damageThreshold !in claimed }
}

/**
 * World Boss unlocks once all Career stages (all 24 levels across Chapters 1-4) are cleared
 * with at least 1 star (no 4-star requirement).
 */
fun isWorldBossUnlocked(chapters: List<CampaignChapter>): Boolean {
    val stages = chapters.flatMap { it.stages }
    return stages.isNotEmpty() && stages.all { it.stars > 0 }
}

data class WorldBossSlotAssignment(
    val slotIndex: Int,
    val hero: HeroCard,
    val isBoss: Boolean
)

private fun canHeroOccupySlot(heroType: HeroType, slotIndex: Int): Boolean {
    return when {
        slotIndex in 0..1 -> heroType == HeroType.MELEE || heroType == HeroType.HYBRID
        slotIndex in 2..3 -> heroType == HeroType.RANGED || heroType == HeroType.HYBRID
        else -> false
    }
}

/**
 * Builds a single-stage 4-card World Boss lineup:
 * - Always keeps the weekly Boss heroine on the board in a placement-valid slot.
 * - Picks 3 companions different from [previousCompanionIds] whenever possible,
 *   strictly respecting placement rules (0..1 front: MELEE/HYBRID, 2..3 back: RANGED/HYBRID).
 */
fun selectWorldBossLineup(
    bossHeroId: String,
    allTemplates: List<HeroCard>,
    previousCompanionIds: Set<String> = emptySet(),
    random: kotlin.random.Random = kotlin.random.Random.Default
): List<WorldBossSlotAssignment> {
    if (allTemplates.isEmpty()) return emptyList()
    val bossHero = allTemplates.firstOrNull { it.id == bossHeroId } ?: allTemplates.first()
    val validBossSlots = (0..3).filter { canHeroOccupySlot(bossHero.heroType, it) }
    val bossSlot = when (bossHero.heroType) {
        HeroType.MELEE -> validBossSlots.firstOrNull() ?: 0
        HeroType.RANGED -> validBossSlots.lastOrNull() ?: 3
        HeroType.HYBRID -> validBossSlots.firstOrNull() ?: 0
    }

    val chosenCompanions = mutableSetOf<String>()
    val assignments = mutableListOf(WorldBossSlotAssignment(bossSlot, bossHero, isBoss = true))

    val remainingSlots = (0..3).filter { it != bossSlot }
    for (slot in remainingSlots) {
        val slotEligible = allTemplates.filter {
            it.id != bossHero.id &&
                it.id !in chosenCompanions &&
                canHeroOccupySlot(it.heroType, slot)
        }
        val freshEligible = slotEligible.filter { it.id !in previousCompanionIds }
        val pool = freshEligible.ifEmpty {
            slotEligible.ifEmpty {
                allTemplates.filter { it.id != bossHero.id && it.id !in chosenCompanions }
                    .ifEmpty { listOf(bossHero) }
            }
        }
        val picked = pool.random(random)
        chosenCompanions.add(picked.id)
        assignments.add(WorldBossSlotAssignment(slot, picked, isBoss = false))
    }

    return assignments.sortedBy { it.slotIndex }
}

fun pickWorldBossReplacementCompanion(
    slotIndex: Int,
    bossHeroId: String,
    activeHeroIds: Set<String>,
    allTemplates: List<HeroCard>,
    random: kotlin.random.Random = kotlin.random.Random.Default
): HeroCard {
    val slotEligible = allTemplates.filter {
        it.id != bossHeroId &&
            it.id !in activeHeroIds &&
            canHeroOccupySlot(it.heroType, slotIndex)
    }
    val relaxed = slotEligible.ifEmpty {
        allTemplates.filter { it.id != bossHeroId && canHeroOccupySlot(it.heroType, slotIndex) }
    }.ifEmpty {
        allTemplates.filter { it.id != bossHeroId }
    }.ifEmpty { allTemplates }
    return relaxed.random(random)
}
