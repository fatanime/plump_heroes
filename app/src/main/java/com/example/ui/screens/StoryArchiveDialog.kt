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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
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
import com.example.data.StoryRepository
import com.example.i18n.GameLocaleState
import com.example.i18n.localizedName
import com.example.i18n.localizedSubtitle
import com.example.i18n.localizedTitle
import com.example.i18n.tr
import com.example.model.CampaignChapter
import com.example.model.CampaignStage
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger
import com.example.ui.components.StoryDialogueOverlay
import com.example.ui.theme.GameBgDark
import com.example.ui.theme.GameCardBg
import com.example.ui.theme.GameGold
import com.example.ui.theme.GameGoldLight
import com.example.ui.theme.GameSurfaceDark

@Composable
fun StoryArchiveDialog(
    chapters: List<CampaignChapter>,
    viewedSceneIds: Set<String>,
    filterLinesForScene: (StoryScene) -> List<StoryLine>,
    onOpenPrologue: () -> Unit,
    onDismiss: () -> Unit
) {
    var selectedChapterId by remember { mutableIntStateOf(1) }
    var replayingScene by remember { mutableStateOf<StoryScene?>(null) }
    val selectedChapter = chapters.firstOrNull { it.id == selectedChapterId } ?: chapters.firstOrNull()
    val allScenes = remember { StoryRepository.getAllStoryScenes() }
    val unlockedTotal = remember(allScenes, viewedSceneIds, chapters) {
        allScenes.count { StoryRepository.isSceneUnlockedInArchive(it, viewedSceneIds, chapters) }
    }

    Dialog(
        onDismissRequest = {
            if (replayingScene != null) replayingScene = null else onDismiss()
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(GameBgDark)
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .testTag("story_archive_dialog"),
                color = GameBgDark
            ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = tr("📖 Сюжет Аврезии", "📖 Story of Avresia"),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GameGoldLight
                        )
                        Text(
                            text = tr(
                                "Открыто сцен: $unlockedTotal / ${allScenes.size}",
                                "Scenes unlocked: $unlockedTotal / ${allScenes.size}"
                            ),
                            fontSize = 11.5.sp,
                            color = Color(0xFFB5A7CE)
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("story_archive_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = tr("Закрыть", "Close"),
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Prologue card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onOpenPrologue() }
                        .testTag("story_archive_prologue_card"),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF24193A)),
                    border = BorderStroke(1.2.dp, GameGold.copy(alpha = 0.7f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr("📜 Пролог: Разлом у вулкана Патрея", "📜 Prologue: Rift at Mount Patreya"),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = GameGoldLight
                            )
                            Text(
                                text = tr(
                                    "Начало похода четырёх героинь за четырьмя амулетами",
                                    "The beginning of the four heroines' quest for the amulets"
                                ),
                                fontSize = 10.5.sp,
                                color = Color(0xFFC5B8DF)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = tr("Читать →", "Read →"),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = GameGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Chapter Tabs
                ScrollableTabRow(
                    selectedTabIndex = chapters.indexOfFirst { it.id == selectedChapterId }.coerceAtLeast(0),
                    containerColor = GameSurfaceDark,
                    contentColor = GameGold,
                    edgePadding = 0.dp
                ) {
                    chapters.forEach { chapter ->
                        Tab(
                            selected = chapter.id == selectedChapterId,
                            onClick = { selectedChapterId = chapter.id },
                            modifier = Modifier.testTag("story_archive_chapter_tab_${chapter.id}"),
                            text = {
                                Text(
                                    text = tr("Глава ${chapter.id}", "Chapter ${chapter.id}"),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                selectedChapter?.let { chapter ->
                    val chapterScenes = remember(chapter.id) {
                        StoryRepository.getScenesForChapter(chapter.id)
                    }

                    // Chapter summary banner
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFF1E1530),
                        border = BorderStroke(1.dp, Color(0xFF453664))
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                            Text(
                                text = chapter.localizedName(),
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Text(
                                text = chapter.localizedSubtitle(),
                                fontSize = 11.sp,
                                color = Color(0xFFB5A7CE)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (chapterScenes.isEmpty()) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = GameCardBg,
                            border = BorderStroke(1.dp, Color(0xFF4C3D6E))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = tr(
                                        "⏳ Сюжетные диалоги этой главы скоро появятся",
                                        "⏳ Story dialogues for this chapter are coming soon"
                                    ),
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GameGoldLight
                                )
                                Text(
                                    text = tr(
                                        "Сейчас доступен полный сюжет Главы 1 (этапы 1-1 — 1-6). Пройденные уровни остальных глав сохраняются автоматически.",
                                        "Chapter 1 (stages 1-1 — 1-6) is currently live for testing. Your clears for later chapters are already tracked."
                                    ),
                                    fontSize = 11.5.sp,
                                    color = Color(0xFFC5B8DF)
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(chapter.stages, key = { it.id }) { stage ->
                                val preScene = chapterScenes.firstOrNull {
                                    it.stageId == stage.id && it.trigger == StoryTrigger.BEFORE_BATTLE
                                }
                                val postScene = chapterScenes.firstOrNull {
                                    it.stageId == stage.id && it.trigger == StoryTrigger.AFTER_VICTORY
                                }
                                StoryArchiveStageCard(
                                    stage = stage,
                                    preScene = preScene,
                                    postScene = postScene,
                                    isPreUnlocked = preScene != null &&
                                        StoryRepository.isSceneUnlockedInArchive(preScene, viewedSceneIds, chapters),
                                    isPostUnlocked = postScene != null &&
                                        StoryRepository.isSceneUnlockedInArchive(postScene, viewedSceneIds, chapters),
                                    onReplayScene = { scene -> replayingScene = scene }
                                )
                            }
                        }
                    }
                }
            }
        }

            replayingScene?.let { activeReplay ->
                StoryDialogueOverlay(
                    scene = activeReplay,
                    lines = filterLinesForScene(activeReplay),
                    isReplay = true,
                    onComplete = { replayingScene = null }
                )
            }
        }
    }
}

@Composable
private fun StoryArchiveStageCard(
    stage: CampaignStage,
    preScene: StoryScene?,
    postScene: StoryScene?,
    isPreUnlocked: Boolean,
    isPostUnlocked: Boolean,
    onReplayScene: (StoryScene) -> Unit
) {
    val bgRes = stage.battleBgRes ?: preScene?.backgroundRes
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("story_archive_stage_${stage.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = GameCardBg),
        border = BorderStroke(
            width = if (stage.isBoss) 1.5.dp else 1.dp,
            color = if (stage.isBoss) GameGold.copy(alpha = 0.8f) else Color(0xFF4C3D6E)
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Location header strip
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
            ) {
                if (bgRes != null) {
                    Image(
                        painter = painterResource(id = bgRes),
                        contentDescription = stage.localizedTitle(),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .alpha(if (isPreUnlocked || isPostUnlocked) 0.55f else 0.22f)
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0x99120B20))
                )
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = (if (stage.isBoss) "👑 " else "") + stage.localizedTitle(),
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (stage.stars > 0) {
                                tr("Пройдено (${stage.stars}★)", "Cleared (${stage.stars}★)")
                            } else {
                                tr("Пройдите уровень, чтобы открыть все сцены", "Clear this stage to unlock all scenes")
                            },
                            fontSize = 10.5.sp,
                            color = if (stage.stars > 0) Color(0xFF81C784) else Color(0xFFB5A7CE)
                        )
                    }
                }
            }

            // Scene buttons row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (preScene != null) {
                    StorySceneReplayChip(
                        label = tr("До боя", "Before Battle"),
                        subtitle = if (GameLocaleState.isEnglish) preScene.titleEn else preScene.titleRu,
                        unlocked = isPreUnlocked,
                        testTag = "story_replay_${preScene.id}",
                        onClick = { onReplayScene(preScene) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (postScene != null) {
                    StorySceneReplayChip(
                        label = tr("После победы", "After Victory"),
                        subtitle = if (GameLocaleState.isEnglish) postScene.titleEn else postScene.titleRu,
                        unlocked = isPostUnlocked,
                        testTag = "story_replay_${postScene.id}",
                        onClick = { onReplayScene(postScene) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun StorySceneReplayChip(
    label: String,
    subtitle: String,
    unlocked: Boolean,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(enabled = unlocked) { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(10.dp),
        color = if (unlocked) Color(0xFF2D2047) else Color(0xFF171124),
        border = BorderStroke(1.dp, if (unlocked) GameGold.copy(alpha = 0.8f) else Color(0xFF33264D))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = if (unlocked) Icons.Default.PlayArrow else Icons.Default.Lock,
                contentDescription = label,
                tint = if (unlocked) GameGold else Color(0xFF7B6F94),
                modifier = Modifier.size(16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (unlocked) Color.White else Color(0xFF8F82A8),
                    maxLines = 1,
                    softWrap = false
                )
                Text(
                    text = subtitle.substringAfter("— ").trim(),
                    fontSize = 9.5.sp,
                    color = if (unlocked) Color(0xFFC5B8DF) else Color(0xFF6B5E86),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
