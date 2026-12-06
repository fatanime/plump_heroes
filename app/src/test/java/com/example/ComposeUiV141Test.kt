package com.example

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.example.i18n.AppLanguage
import com.example.i18n.GameLocaleState
import com.example.model.BattleCard
import com.example.model.BattlePhase
import com.example.model.BattleState
import com.example.model.CardRarity
import com.example.model.Element
import com.example.model.HeroSkill
import com.example.model.HeroType
import com.example.model.PlayerProfile
import com.example.model.SkillType
import com.example.ui.screens.BattleScreen
import com.example.ui.screens.SummonScreen
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h915dp")
class ComposeUiV141Test {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `SummonScreen shows Mystery Casket in RU only when locked secret heroes exist`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = true)
            var hasLocked by mutableStateOf(true)
            composeTestRule.setContent {
                SummonScreen(
                    profile = PlayerProfile(name = "UiTest", level = 10, gems = 500, isTutorialCompleted = true),
                    hasLockedSecretHeroes = hasLocked,
                    onOpenChest = {}
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("open_mystery_chest").assertExists()
            composeTestRule.onNodeWithText("Шкатулка редкостей").assertExists()

            // When all secret heroines are unlocked, Mystery Casket disappears completely
            hasLocked = false
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("open_mystery_chest").assertDoesNotExist()
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }

    @Test
    fun `SummonScreen shows Mystery Casket in EN when locked secret heroes exist`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.EN, chosen = true)
            composeTestRule.setContent {
                SummonScreen(
                    profile = PlayerProfile(name = "UiTest", level = 10, gems = 500, isTutorialCompleted = true),
                    hasLockedSecretHeroes = true,
                    onOpenChest = {}
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("open_mystery_chest").assertExists()
            composeTestRule.onNodeWithText("Mystery Casket").assertExists()
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }

    @Test
    fun `BattleScreen shows ally targeting prompt and allows tapping frozen ally when Leya skill is pending`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = true)
            var tappedSlot: Int? = null
            val leya = BattleCard(
                heroId = "leya",
                name = "Лея",
                title = "Лесная дикарка",
                heroType = HeroType.HYBRID,
                rarity = CardRarity.SPECIAL,
                element = Element.LIGHT,
                imageRes = R.drawable.hero_leya_1,
                slotIndex = 0,
                isPlayer = true,
                level = 5,
                maxHp = 100,
                currentHp = 100,
                maxArmor = 0,
                currentArmor = 0,
                atk = 20,
                skill = HeroSkill("leya_skill_2", "Очищение", "", energyCost = 3, skillType = SkillType.SUPPORT, unlockLevel = 5)
            )
            val frozenAlly = BattleCard(
                heroId = "olga",
                name = "Ольга",
                title = "",
                heroType = HeroType.MELEE,
                rarity = CardRarity.BASIC,
                element = Element.STEEL,
                imageRes = R.drawable.hero_olga,
                slotIndex = 1,
                isPlayer = true,
                level = 5,
                maxHp = 100,
                currentHp = 80,
                maxArmor = 0,
                currentArmor = 0,
                atk = 15,
                isFrozen = true,
                freezeRounds = 1
            )
            val enemy = BattleCard(
                heroId = "witch",
                name = "Ведьма",
                title = "",
                heroType = HeroType.RANGED,
                rarity = CardRarity.BASIC,
                element = Element.BLIGHT,
                imageRes = R.drawable.hero_witch,
                slotIndex = 0,
                isPlayer = false,
                level = 5,
                maxHp = 100,
                currentHp = 100,
                maxArmor = 0,
                currentArmor = 0,
                atk = 10
            )
            val state = BattleState(
                playerCards = listOf(leya, frozenAlly),
                enemyCards = listOf(enemy),
                enemyName = "Тест",
                enemyTitle = "Арена",
                selectedPlayerSlot = 0,
                pendingSkillSlot = 0,
                playerTeamMana = 3,
                phase = BattlePhase.PLAYER_TURN
            )

            composeTestRule.setContent {
                BattleScreen(
                    battleState = state,
                    canCardTargetSlot = { _, _, _ -> true },
                    onSelectPlayerSlot = { tappedSlot = it },
                    onAttackTarget = {},
                    onCastSkill = {},
                    onToggleAuto = {},
                    onSetSpeed = {},
                    onExitBattle = {}
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithText("Выберите союзницу 🌿").assertExists()
            composeTestRule.onNodeWithText("Отмена").assertExists()
            composeTestRule.onNodeWithTag("player_slot_1").performClick()
            composeTestRule.waitForIdle()
            assertEquals(1, tappedSlot)
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }

    @Test
    fun `StoryDialogueOverlay displays speaker without role status, highlights boss frame, and triggers onComplete on skip`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = true)
            val bossScene = com.example.data.StoryRepository.getSceneForStage(106, com.example.model.StoryTrigger.BEFORE_BATTLE)!!
            var completed = false
            composeTestRule.setContent {
                com.example.ui.components.StoryDialogueOverlay(
                    scene = bossScene,
                    lines = bossScene.lines.take(2),
                    isReplay = false,
                    onComplete = { completed = true }
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_dialogue_overlay").assertExists()
            composeTestRule.onNodeWithTag("story_scene_title", useUnmergedTree = true).assertExists()
            composeTestRule.onNodeWithTag("story_speaker_badge", useUnmergedTree = true).assertExists()
            composeTestRule.onNodeWithTag("story_dialog_boss_frame", useUnmergedTree = true).assertExists()
            composeTestRule.onNodeWithText("Воительница Юга", useUnmergedTree = true).assertDoesNotExist()
            composeTestRule.onNodeWithText("Рыцарь Севера", useUnmergedTree = true).assertDoesNotExist()

            // Tap to finish typing + advance to Olga's normal frame
            composeTestRule.onNodeWithTag("story_dialog_box").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_dialog_box").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_dialog_normal_frame", useUnmergedTree = true).assertExists()

            composeTestRule.onNodeWithTag("story_skip_button").performClick()
            composeTestRule.waitForIdle()
            assertEquals(true, completed)
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }

    @Test
    fun `StoryArchiveDialog divides by chapters and replays unlocked stage scene inline`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = true)
            val chapters = listOf(
                com.example.model.CampaignChapter(
                    id = 1,
                    name = "Глава 1. Амулет Юга",
                    subtitle = "Южные земли",
                    stages = listOf(
                        com.example.model.CampaignStage(
                            id = 101, chapterId = 1, stageNumber = 1,
                            title = "1-1 Домик Морганы", recommendedPower = 5,
                            enemyHeroIds = listOf("brunhilde", "olga", "berta", "witch"),
                            enemyLevels = listOf(1, 1, 1, 1),
                            stars = 3, isUnlocked = true,
                            rewardGold = 100, rewardGems = 10, rewardExp = 20
                        ),
                        com.example.model.CampaignStage(
                            id = 102, chapterId = 1, stageNumber = 2,
                            title = "1-2 Лагерь бандитов", recommendedPower = 10,
                            enemyHeroIds = listOf("brunhilde", "olga", "berta", "witch"),
                            enemyLevels = listOf(1, 1, 1, 1),
                            stars = 0, isUnlocked = true,
                            rewardGold = 150, rewardGems = 15, rewardExp = 30
                        )
                    )
                ),
                com.example.model.CampaignChapter(
                    id = 2,
                    name = "Глава 2. Амулет Востока",
                    subtitle = "Восточное королевство",
                    stages = emptyList()
                )
            )
            composeTestRule.setContent {
                com.example.ui.screens.StoryArchiveDialog(
                    chapters = chapters,
                    viewedSceneIds = setOf("stage_101_pre"),
                    filterLinesForScene = { it.lines },
                    onOpenPrologue = {},
                    onDismiss = {}
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_archive_dialog").assertExists()
            composeTestRule.onNodeWithTag("story_archive_chapter_tab_1").assertExists()
            composeTestRule.onNodeWithTag("story_archive_chapter_tab_2").assertExists()
            composeTestRule.onNodeWithTag("story_archive_stage_101").assertExists()

            // Replay unlocked 1-1 pre-battle scene -> opens StoryDialogueOverlay inline
            composeTestRule.onNodeWithTag("story_replay_stage_101_pre").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_dialogue_overlay").assertExists()

            // Closing replay returns cleanly to archive list
            composeTestRule.onNodeWithTag("story_skip_button").performClick()
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("story_dialogue_overlay").assertDoesNotExist()
            composeTestRule.onNodeWithTag("story_archive_dialog").assertExists()
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }

    @Test
    fun `BattleScreen displays boss mid-battle quote banner when bossMidBattleQuote is present`() {
        try {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = true)
            val player = BattleCard(
                heroId = "olga", name = "Ольга", title = "",
                heroType = HeroType.MELEE, rarity = CardRarity.BASIC, element = Element.STEEL,
                imageRes = R.drawable.hero_olga, slotIndex = 0, isPlayer = true,
                level = 5, maxHp = 100, currentHp = 100, maxArmor = 10, currentArmor = 10, atk = 20
            )
            val boss = BattleCard(
                heroId = "enemy_106_0", portraitHeroId = "alisa", name = "Алиса", title = "",
                heroType = HeroType.MELEE, rarity = CardRarity.SPECIAL, element = Element.STEEL,
                imageRes = R.drawable.hero_alisa, slotIndex = 0, isPlayer = false,
                level = 5, maxHp = 200, currentHp = 80, maxArmor = 0, currentArmor = 0, atk = 20
            )
            val quote = com.example.model.HeroBattleQuote(
                heroId = "alisa",
                heroName = "Алиса",
                heroLevel = 5,
                imageRes = R.drawable.hero_alice_face,
                text = "Сильны... Но щит Рэдвола не падёт!",
                context = com.example.model.QuoteContext.BATTLE_START
            )
            val state = BattleState(
                playerCards = listOf(player),
                enemyCards = listOf(boss),
                enemyName = "1-6 У сокровищницы Людвига",
                enemyTitle = "Карьера",
                isBoss = true,
                campaignStageId = 106,
                bossMidBattleQuote = quote,
                hasTriggeredBossMidQuote = true
            )
            composeTestRule.setContent {
                BattleScreen(
                    battleState = state,
                    canCardTargetSlot = { _, _, _ -> true },
                    onSelectPlayerSlot = {},
                    onAttackTarget = {},
                    onCastSkill = {},
                    onToggleAuto = {},
                    onSetSpeed = {},
                    onExitBattle = {}
                )
            }
            composeTestRule.waitForIdle()
            composeTestRule.onNodeWithTag("boss_mid_battle_quote_banner").assertExists()
            composeTestRule.onNodeWithText("«Сильны... Но щит Рэдвола не падёт!»").assertExists()
        } finally {
            GameLocaleState.resetForTest(AppLanguage.RU, chosen = false)
        }
    }
}
