package com.example.model

data class AchievementDef(
    val id: String,
    val icon: String,
    val titleRu: String,
    val titleEn: String,
    val descRu: String,
    val descEn: String,
    val target: Int,
    val rewardGold: Int,
    val rewardGems: Int
)

data class AchievementState(
    val def: AchievementDef,
    val progress: Int,
    val isClaimed: Boolean
) {
    val isCompleted: Boolean get() = progress >= def.target
    val isClaimable: Boolean get() = isCompleted && !isClaimed
}

val ALL_ACHIEVEMENTS: List<AchievementDef> = listOf(
    AchievementDef(
        id = "ach_win_1",
        icon = "⚔️",
        titleRu = "Первая победа",
        titleEn = "First Victory",
        descRu = "Одержите 1 победу в любом бою",
        descEn = "Win 1 battle in any mode",
        target = 1,
        rewardGold = 250,
        rewardGems = 15
    ),
    AchievementDef(
        id = "ach_win_20",
        icon = "🏅",
        titleRu = "Ветеран битв",
        titleEn = "Battle Veteran",
        descRu = "Одержите 20 побед",
        descEn = "Win 20 battles",
        target = 20,
        rewardGold = 700,
        rewardGems = 35
    ),
    AchievementDef(
        id = "ach_win_50",
        icon = "👑",
        titleRu = "Легенда Аврезии",
        titleEn = "Legend of Avresia",
        descRu = "Одержите 50 побед",
        descEn = "Win 50 battles",
        target = 50,
        rewardGold = 1500,
        rewardGems = 75
    ),
    AchievementDef(
        id = "ach_amulets_4",
        icon = "🧭",
        titleRu = "Хранительница Амулетов",
        titleEn = "Keeper of Amulets",
        descRu = "Соберите все 4 древних амулета",
        descEn = "Collect all 4 ancient amulets",
        target = 4,
        rewardGold = 1200,
        rewardGems = 60
    ),
    AchievementDef(
        id = "ach_heroes_8",
        icon = "🛡️",
        titleRu = "Большой отряд",
        titleEn = "Growing Roster",
        descRu = "Откройте 8 героинь",
        descEn = "Unlock 8 heroines",
        target = 8,
        rewardGold = 800,
        rewardGems = 40
    ),
    AchievementDef(
        id = "ach_artifacts_10",
        icon = "💎",
        titleRu = "Оружейная мастера",
        titleEn = "Master Armory",
        descRu = "Соберите 10 артефактов",
        descEn = "Collect 10 artifacts",
        target = 10,
        rewardGold = 600,
        rewardGems = 30
    ),
    AchievementDef(
        id = "ach_arena_300",
        icon = "🏆",
        titleRu = "Звезда Арены",
        titleEn = "Arena Star",
        descRu = "Достигните 300 кубков Арены",
        descEn = "Reach 300 Arena trophies",
        target = 300,
        rewardGold = 900,
        rewardGems = 45
    ),
    AchievementDef(
        id = "ach_story_12",
        icon = "📖",
        titleRu = "Летописец",
        titleEn = "Chronicler",
        descRu = "Посмотрите 12 сюжетных сцен",
        descEn = "View 12 story scenes",
        target = 12,
        rewardGold = 500,
        rewardGems = 25
    ),
    AchievementDef(
        id = "ach_world_boss_1500",
        icon = "🔥",
        titleRu = "Покорительница боссов",
        titleEn = "World Boss Challenger",
        descRu = "Нанесите 1500 урона Мировому Боссу за неделю",
        descEn = "Deal 1500 damage to the Weekly World Boss",
        target = 1500,
        rewardGold = 1000,
        rewardGems = 50
    )
)

fun computeAchievementStates(
    profile: PlayerProfile,
    heroes: List<HeroCard>,
    artifacts: List<Artifact>,
    nowMs: Long = System.currentTimeMillis()
): List<AchievementState> {
    val unlockedHeroes = heroes.count { it.isUnlocked }
    val worldBossDmg = computeWorldBossTotalDamageThisWeek(profile, nowMs)
    return ALL_ACHIEVEMENTS.map { def ->
        val rawProgress = when (def.id) {
            "ach_win_1", "ach_win_20", "ach_win_50" -> profile.battlesWon
            "ach_amulets_4" -> profile.foundAmulets.distinct().size
            "ach_heroes_8" -> unlockedHeroes
            "ach_artifacts_10" -> artifacts.size
            "ach_arena_300" -> profile.trophies
            "ach_story_12" -> profile.viewedStorySceneIds.size
            "ach_world_boss_1500" -> worldBossDmg
            else -> 0
        }
        AchievementState(
            def = def,
            progress = rawProgress.coerceAtMost(def.target),
            isClaimed = def.id in profile.claimedAchievementIds
        )
    }
}
