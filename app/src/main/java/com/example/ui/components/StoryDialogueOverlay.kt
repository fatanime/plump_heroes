package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.R
import com.example.i18n.GameLocaleState
import com.example.i18n.tr
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.resolveHeroFaceDrawableRes
import com.example.model.resolveHeroImageForLevel
import com.example.ui.theme.GameGold
import com.example.ui.theme.GameGoldLight
import kotlinx.coroutines.delay

@Composable
fun StoryDialogueOverlay(
    scene: StoryScene,
    lines: List<StoryLine>,
    isReplay: Boolean,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val safeLines = remember(lines, scene.id) { lines.ifEmpty { scene.lines } }
    var currentIndex by remember(scene.id) { mutableIntStateOf(0) }
    val clampedIndex = currentIndex.coerceIn(0, (safeLines.size - 1).coerceAtLeast(0))
    val currentLine = safeLines.getOrNull(clampedIndex)

    val fullText = if (currentLine != null) {
        if (GameLocaleState.isEnglish) currentLine.textEn else currentLine.textRu
    } else ""

    var visibleChars by remember(scene.id, clampedIndex) { mutableIntStateOf(0) }
    val isTypingComplete = visibleChars >= fullText.length

    LaunchedEffect(scene.id, clampedIndex, fullText) {
        visibleChars = 0
        while (visibleChars < fullText.length) {
            delay(18)
            visibleChars++
        }
    }

    // Track last left and right speakers so both remain framed on stage during conversation
    val leftLine = remember(safeLines, clampedIndex) {
        safeLines.take(clampedIndex + 1).lastOrNull { it.side == SpeakerSide.LEFT }
    }
    val rightLine = remember(safeLines, clampedIndex) {
        safeLines.take(clampedIndex + 1).lastOrNull { it.side == SpeakerSide.RIGHT }
    }

    val advanceOrComplete = {
        if (!isTypingComplete) {
            visibleChars = fullText.length
        } else if (clampedIndex + 1 < safeLines.size) {
            currentIndex = clampedIndex + 1
        } else {
            onComplete()
        }
    }

    BackHandler {
        onComplete()
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0B0714))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { advanceOrComplete() }
            .testTag("story_dialogue_overlay")
    ) {
        val isCompactWidth = maxWidth < 350.dp
        val isCompactHeight = maxHeight < 580.dp
        val isWideScreen = maxWidth >= 600.dp
        val maxContentWidth = if (isWideScreen) 640.dp else maxWidth

        val titleFontSize = when {
            isCompactWidth -> 10.5.sp
            isWideScreen -> 13.sp
            else -> 11.5.sp
        }
        val titleLineHeight = when {
            isCompactWidth -> 13.sp
            isWideScreen -> 16.sp
            else -> 14.sp
        }
        val dialogFontSize = when {
            isCompactWidth || isCompactHeight -> 12.sp
            isWideScreen -> 15.sp
            else -> 13.5.sp
        }
        val dialogLineHeight = when {
            isCompactWidth || isCompactHeight -> 17.sp
            isWideScreen -> 21.sp
            else -> 19.sp
        }
        val badgeFontSize = when {
            isCompactWidth -> 11.sp
            isWideScreen -> 13.5.sp
            else -> 12.5.sp
        }
        val promptFontSize = when {
            isCompactWidth -> 10.sp
            isWideScreen -> 12.sp
            else -> 11.sp
        }
        val portraitSize = minOf(maxWidth * 0.34f, maxHeight * 0.23f).coerceIn(88.dp, 148.dp)
        val minDialogTextHeight = if (isCompactHeight) 52.dp else 68.dp
        val maxDialogTextHeight = (maxHeight * 0.28f).coerceIn(92.dp, 220.dp)

        // Fullscreen Animated Live Location Background with Parallax
        LiveParallaxBackground(
            imageRes = scene.backgroundRes,
            contentDescription = if (GameLocaleState.isEnglish) scene.titleEn else scene.titleRu,
            imageAlpha = 0.92f,
            particleColor = Color(0xFFFFE082),
            particleCount = 16,
            driftScale = 1.12f,
            maxPanDp = 18f,
            modifier = Modifier.fillMaxSize()
        )

        // Atmospheric Visual Novel Vignette
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xBB090512),
                            Color(0x33090512),
                            Color(0x990D0819),
                            Color(0xEE0A0614)
                        )
                    )
                )
        )

        // Top Bar: Scene Location Title & Skip Button
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .widthIn(max = maxContentWidth)
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp)
                .zIndex(3f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xCC19102C),
                border = BorderStroke(1.dp, GameGold.copy(alpha = 0.55f)),
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isReplay) "📖" else "✨",
                        fontSize = 13.sp
                    )
                    Text(
                        text = if (GameLocaleState.isEnglish) scene.titleEn else scene.titleRu,
                        color = GameGoldLight,
                        fontSize = titleFontSize,
                        fontWeight = FontWeight.Bold,
                        lineHeight = titleLineHeight,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("story_scene_title")
                    )
                    Text(
                        text = "${clampedIndex + 1}/${safeLines.size}",
                        color = Color(0xFFC5B8DF),
                        fontSize = (titleFontSize.value - 1f).coerceAtLeast(9.5f).sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xD8211638),
                border = BorderStroke(1.dp, Color(0xFF6B5399))
            ) {
                TextButton(
                    onClick = onComplete,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFFFE082)),
                    modifier = Modifier
                        .defaultMinSize(minWidth = 1.dp, minHeight = 40.dp)
                        .testTag("story_skip_button")
                ) {
                    Text(
                        text = if (isReplay) tr("Закрыть ✕", "Close ✕") else tr("Пропустить ⏭", "Skip ⏭"),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        // Bottom-anchored Stage: Left & Right Portraits + Dialogue Window
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = maxContentWidth)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 18.dp)
                .zIndex(2f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Character Portrait Stage (Left & Right, frameless transparent busts)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .offset(y = 10.dp)
                    .zIndex(0f),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                StorySpeakerPortraitSlot(
                    line = leftLine,
                    isActive = currentLine?.side == SpeakerSide.LEFT,
                    isBoss = leftLine?.isBossSpeaker == true,
                    size = portraitSize
                )
                StorySpeakerPortraitSlot(
                    line = rightLine,
                    isActive = currentLine?.side == SpeakerSide.RIGHT,
                    isBoss = rightLine?.isBossSpeaker == true,
                    size = portraitSize
                )
            }

            // Visual Novel Dialogue Box
            val isBossTurn = currentLine?.isBossSpeaker == true
            val dialogBorderColor = if (isBossTurn) Color(0xFFFF4D4D) else GameGold
            val dialogSurfaceColor = if (isBossTurn) Color(0xF5280D16) else Color(0xF5150D26)

            Box(modifier = Modifier.fillMaxWidth().zIndex(1f)) {
                val badgeColor = resolveSpeakerBadgeColor(currentLine?.speakerId ?: "")
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { advanceOrComplete() }
                        .testTag("story_dialog_box"),
                    shape = RoundedCornerShape(16.dp),
                    color = dialogSurfaceColor,
                    border = BorderStroke(2.dp, dialogBorderColor),
                    shadowElevation = 0.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 22.dp, bottom = 14.dp)
                            .testTag(if (isBossTurn) "story_dialog_boss_frame" else "story_dialog_normal_frame")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = minDialogTextHeight, max = maxDialogTextHeight)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = fullText.take(visibleChars),
                                fontSize = dialogFontSize,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFFFFF8E8),
                                lineHeight = dialogLineHeight,
                                modifier = Modifier.testTag("story_dialog_text")
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val isLast = clampedIndex + 1 >= safeLines.size
                            Text(
                                text = when {
                                    !isTypingComplete -> tr("Нажмите...", "Tap...")
                                    isLast && isReplay -> tr("Закрыть сцену ▼", "Close scene ▼")
                                    isLast && scene.trigger == com.example.model.StoryTrigger.AFTER_VICTORY ->
                                        tr("Продолжить ▼", "Continue ▼")
                                    isLast -> tr("В бой! ⚔️", "To battle! ⚔️")
                                    else -> tr("Далее ▼", "Continue ▼")
                                },
                                fontSize = promptFontSize,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isTypingComplete) {
                                    if (isBossTurn) Color(0xFFFF9E9E) else GameGoldLight
                                } else {
                                    Color(0xFFB5A7CE)
                                }
                            )
                        }
                    }
                }

                // Speaker Name Badge (aligned Left or Right depending on speaker side; no role/status subtitle)
                if (currentLine != null) {
                    val speakerTitle = if (GameLocaleState.isEnglish) currentLine.speakerNameEn else currentLine.speakerNameRu
                    val badgeAlignment = when (currentLine.side) {
                        SpeakerSide.RIGHT -> Alignment.TopEnd
                        SpeakerSide.CENTER -> Alignment.TopCenter
                        SpeakerSide.LEFT -> Alignment.TopStart
                    }
                    Surface(
                        modifier = Modifier
                            .align(badgeAlignment)
                            .offset(
                                x = when (currentLine.side) {
                                    SpeakerSide.LEFT -> 14.dp
                                    SpeakerSide.RIGHT -> (-14).dp
                                    SpeakerSide.CENTER -> 0.dp
                                },
                                y = (-12).dp
                            )
                            .testTag("story_speaker_badge"),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isBossTurn) Color(0xFF7A1422) else badgeColor,
                        border = BorderStroke(1.5.dp, dialogBorderColor),
                        shadowElevation = 0.dp
                    ) {
                        Text(
                            text = speakerTitle,
                            color = if (isBossTurn) Color(0xFFFFD6D6) else Color(0xFFFFE599),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = badgeFontSize,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StorySpeakerPortraitSlot(
    line: StoryLine?,
    isActive: Boolean,
    isBoss: Boolean = false,
    size: androidx.compose.ui.unit.Dp
) {
    if (line == null) {
        Spacer(modifier = Modifier.size(size))
        return
    }
    val alpha by animateFloatAsState(
        targetValue = if (isActive) 1f else 0.42f,
        animationSpec = tween(220),
        label = "portraitAlpha"
    )
    val scale by animateFloatAsState(
        targetValue = if (isActive) 1.07f else 0.90f,
        animationSpec = tween(220),
        label = "portraitScale"
    )
    val liftY by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (isActive) (-6).dp else 2.dp,
        animationSpec = tween(220),
        label = "portraitLift"
    )

    Box(
        modifier = Modifier
            .size(size)
            .offset(y = liftY)
            .scale(scale)
            .alpha(alpha),
        contentAlignment = Alignment.BottomCenter
    ) {
        if (isActive) {
            val auraColor = if (isBoss) Color(0x66FF3B4D) else Color(0x55FFD54F)
            Box(
                modifier = Modifier
                    .fillMaxSize(0.92f)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(auraColor, Color.Transparent)
                        )
                    )
            )
        }
        AnimatedContent(
            targetState = line.speakerId to line.expressionLevel,
            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(180)) },
            label = "speakerSwap"
        ) { (speakerId, expLevel) ->
            val portraitRes = resolveStorySpeakerDrawableRes(speakerId, expLevel)
            Image(
                painter = painterResource(id = portraitRes),
                contentDescription = if (GameLocaleState.isEnglish) line.speakerNameEn else line.speakerNameRu,
                contentScale = ContentScale.Fit,
                alignment = Alignment.BottomCenter,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

private fun resolveStorySpeakerDrawableRes(speakerId: String, expressionLevel: Int): Int {
    val face = resolveHeroFaceDrawableRes(speakerId, 0, expressionLevel)
    return if (face != 0) face else resolveHeroImageForLevel(speakerId, expressionLevel, R.drawable.app_logo)
}

private fun resolveSpeakerBadgeColor(speakerId: String): Color {
    return when (speakerId.trim().lowercase()) {
        "olga" -> Color(0xFF1E3F66)
        "brunhilde" -> Color(0xFF2B5230)
        "berta" -> Color(0xFF7D2E18)
        "witch" -> Color(0xFF43225C)
        "iva" -> Color(0xFF255940)
        "alisa" -> Color(0xFF7A2229)
        "baker" -> Color(0xFF753B16)
        "vlasta" -> Color(0xFF6B142E)
        "mi_and_na" -> Color(0xFF4B286E)
        "leya" -> Color(0xFF2F5E2C)
        "isolda" -> Color(0xFF1D4B6E)
        "evanda" -> Color(0xFF66511A)
        "demoness" -> Color(0xFF5A1024)
        "elios" -> Color(0xFF1D4E6E)
        "vasilisa" -> Color(0xFF3A1D52)
        "kadru" -> Color(0xFF4F1D3A)
        else -> Color(0xFF341F58)
    }
}
