package com.example.model

enum class StoryTrigger {
    BEFORE_BATTLE,
    AFTER_VICTORY
}

enum class SpeakerSide {
    LEFT,
    RIGHT,
    CENTER
}

data class StoryLine(
    val speakerId: String,
    val speakerNameRu: String,
    val speakerNameEn: String,
    val speakerRoleRu: String = "",
    val speakerRoleEn: String = "",
    val side: SpeakerSide = SpeakerSide.LEFT,
    val textRu: String,
    val textEn: String,
    val expressionLevel: Int = 1,
    val conditionHeroIdInDeck: String? = null,
    val isBossSpeaker: Boolean = false
)

data class StoryScene(
    val id: String,
    val chapterId: Int,
    val stageId: Int,
    val stageNumber: Int,
    val trigger: StoryTrigger,
    val titleRu: String,
    val titleEn: String,
    val backgroundRes: Int,
    val lines: List<StoryLine>
)

data class ActiveStoryPresentation(
    val scene: StoryScene,
    val pendingStageToStart: CampaignStage? = null,
    val isReplay: Boolean = false
)
