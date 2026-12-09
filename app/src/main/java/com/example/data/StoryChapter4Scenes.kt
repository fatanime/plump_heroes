package com.example.data

import com.example.R
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger

internal val chapter4StoryScenes: List<StoryScene> = listOf(
    // ==================== 4-1 В ЛЕСАХ СЕВЕРНОГО ЦАРСТВА ====================
    StoryScene(
        id = "stage_401_pre",
        chapterId = 4,
        stageId = 401,
        stageNumber = 1,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-1 В лесах Северного Царства — Тревога чащи",
        titleEn = "4-1 Northern Kingdom Woods — Unrest in the Grove",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "leya",
                speakerNameRu = "Лея",
                speakerNameEn = "Leya",
                side = SpeakerSide.RIGHT,
                textRu = "Земля гудит, деревья стонут от жара Патрея! Чужаки топчут корни моего леса — я не пущу никого без боя!",
                textEn = "The earth rumbles and the trees groan from Patreya's heat! Strangers trample my forest's roots — none pass without a fight!"
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.LEFT,
                textRu = "Лея, послушай! Мы идём запечатать Адский Разлом, чтобы спасти и твои деревья тоже!",
                textEn = "Leya, listen! We're marching to seal the Hellish Rift and save your trees too!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Видимо, придётся доказать, что мы не зло. К оружию!",
                textEn = "Looks like we must prove we aren't evil. To arms!"
            )
        )
    ),
    StoryScene(
        id = "stage_401_post",
        chapterId = 4,
        stageId = 401,
        stageNumber = 1,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-1 В лесах Северного Царства — Союзница из леса",
        titleEn = "4-1 Northern Kingdom Woods — Ally from the Woods",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "leya",
                speakerNameRu = "Лея",
                speakerNameEn = "Leya",
                side = SpeakerSide.RIGHT,
                textRu = "Корни сказали мне, что у вас три амулета стихий. Идите через Болотное море — там безопаснее.",
                textEn = "The roots told me you carry three elemental amulets. Travel by way of the Swamp Sea — it's safer there."
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Снова в родные болота!",
                textEn = "Back to my home swamps once again!"
            )
        )
    ),

    // ==================== 4-2 У БОЛОТНОГО МОРЯ ====================
    StoryScene(
        id = "stage_402_pre",
        chapterId = 4,
        stageId = 402,
        stageNumber = 2,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-2 У Болотного Моря — Зеркала бездны",
        titleEn = "4-2 By the Swamp Sea — Mirrors of the Abyss",
        backgroundRes = R.drawable.bg_davina,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Как будто и не уходила. Только вот демонов тут много, и они сильнее обычного!",
                textEn = "Feels like I never left. Only now the swamp is swarming with demons — and they're stronger than usual!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.RIGHT,
                textRu = "Но и мы не пугливые девчонки. Покажем им, где раки зимуют!",
                textEn = "We aren't scared little girls anymore either! Let's show them what we're made of!"
            )
        )
    ),
    StoryScene(
        id = "stage_402_post",
        chapterId = 4,
        stageId = 402,
        stageNumber = 2,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-2 У Болотного Моря — В Западные чертоги",
        titleEn = "4-2 By the Swamp Sea — Toward the Western Halls",
        backgroundRes = R.drawable.bg_davina,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Последний, четвёртый амулет — Амулет Запада — он в Храме Света. Под надёжной охраной. Надеюсь.",
                textEn = "The fourth and final relic — the Amulet of the West — rests in the Temple of Light. Under solid guard... I hope."
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                textRu = "Тогда не медлим ни минуты. Оттуда дорога ведёт прямо к Храмам Света и Огня.",
                textEn = "Then waste not a minute. From there, the road climbs straight to the Temples of Light and Fire."
            )
        )
    ),

    // ==================== 4-3 ЗАПАДНЫЕ ЧЕРТОГИ ====================
    StoryScene(
        id = "stage_403_pre",
        chapterId = 4,
        stageId = 403,
        stageNumber = 3,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-3 Западные чертоги — Последний амулет",
        titleEn = "4-3 Western Halls — The Final Amulet",
        backgroundRes = R.drawable.bg_leya_2,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Ах, Западные чертоги! Земля охотников и воришек всех мастей, откуда я родом!",
                textEn = "Ah, the Western Halls! Land of hunters and scoundrels of every stripe — where I hail from!"
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Жаль, что демоны нас и тут застали. К бою!",
                textEn = "Shame the demons caught up with us here too. To battle!"
            )
        )
    ),
    StoryScene(
        id = "stage_403_post",
        chapterId = 4,
        stageId = 403,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-3 Западные чертоги — Дорога на Храм Света",
        titleEn = "4-3 Western Halls — Road to the Temple of Light",
        backgroundRes = R.drawable.bg_leya_2,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Мне кажется, или демоны стали сильнее?",
                textEn = "Is it just me, or are the demons growing stronger?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Видимо, они даром времени не теряют. Или же тут собрались самые крупные силы зла.",
                textEn = "Clearly they haven't been wasting time — or else evil gathered its strongest forces here."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Если так, то кто их предводитель?",
                textEn = "If so, who leads them?"
            )
        )
    ),

    // ==================== 4-4 ХРАМ СВЕТА ====================
    StoryScene(
        id = "stage_404_pre",
        chapterId = 4,
        stageId = 404,
        stageNumber = 4,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-4 Храм Света — Испытание веры",
        titleEn = "4-4 Temple of Light — Trial of Faith",
        backgroundRes = R.drawable.bg_evanda,
        lines = listOf(
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Кто вы такие? Почему вы несёте три великих амулета?",
                textEn = "Who are you? Why do you bear three great amulets?"
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.LEFT,
                textRu = "Мы хотим запечатать разлом.",
                textEn = "We mean to seal the rift."
            ),
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Докажите под сводами Храма Света, что ваши сердца не дрогнули перед тьмой!",
                textEn = "Prove beneath the vaults of the Temple of Light that your hearts have not faltered before darkness!"
            )
        )
    ),
    StoryScene(
        id = "stage_404_post",
        chapterId = 4,
        stageId = 404,
        stageNumber = 4,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-4 Храм Света — Все четыре печати",
        titleEn = "4-4 Temple of Light — All Four Seals",
        backgroundRes = R.drawable.bg_evanda,
        lines = listOf(
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Я благословляю ваш поход и вручаю вам амулет — впереди Храм Огня и подножье Патрея, где уже пирует демоница Лилит.",
                textEn = "I bless your quest and entrust the fourth amulet to you — ahead lie the Temple of Fire and Mount Patreya's base, where demoness Lilith feasts."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Храм Огня... Мой родной дом! Скорее туда, девочки!",
                textEn = "The Temple of Fire... My home! Hurry there, girls!"
            )
        )
    ),

    // ==================== 4-5 ХРАМ ОГНЯ ====================
    StoryScene(
        id = "stage_405_pre",
        chapterId = 4,
        stageId = 405,
        stageNumber = 5,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-5 Храм Огня — Пепел святыни",
        titleEn = "4-5 Temple of Fire — Ashes of the Shrine",
        backgroundRes = R.drawable.bg_berta,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Смотрите — лава обошла алтарь стороной, но храм полностью под контролем демонов!",
                textEn = "Look — the lava spared the altar, yet the temple is completely overrun by demons!"
            ),
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Священный свет и пламя очистят храм. Освободим же это место и двинемся к Патрею!",
                textEn = "Sacred light and flame shall purify the temple. Let's free this sanctuary and march on Patreya!"
            ),
            StoryLine(
                speakerId = "vasilisa",
                speakerNameRu = "Василиса",
                speakerNameEn = "Vasilisa",
                side = SpeakerSide.LEFT,
                textRu = "Я снесу голову из винтовки тому или той, кто в ответе за это.",
                textEn = "I'll blow the head right off whoever's responsible for this with my rifle.",
                conditionHeroIdInDeck = "vasilisa"
            )
        )
    ),
    StoryScene(
        id = "stage_405_post",
        chapterId = 4,
        stageId = 405,
        stageNumber = 5,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-5 Храм Огня — На пороге Разлома",
        titleEn = "4-5 Temple of Fire — Threshold of the Rift",
        backgroundRes = R.drawable.bg_berta,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Храм Огня освобождён! Вот и спуск к самому подножью Патрея.",
                textEn = "The Temple of Fire is liberated! Ahead lies the descent straight to the foot of Mount Patreya."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.LEFT,
                textRu = "Какое же здесь тяжёлое небо!",
                textEn = "What an oppressive sky hangs over this place!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Четыре амулета готовы. Чего же мы ждём?",
                textEn = "All four amulets are ready. What are we waiting for?"
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                textRu = "Я вижу вдалеке демона, которая отличается от остальных. Неужели их предводительница?",
                textEn = "I spot a demoness in the distance unlike all the rest. Could she be their leader?"
            )
        )
    ),

    // ==================== 4-6 У ПОДНОЖЬЯ ПАТРЕЯ (ФИНАЛЬНЫЙ БОСС) ====================
    StoryScene(
        id = "stage_406_pre",
        chapterId = 4,
        stageId = 406,
        stageNumber = 6,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "4-6 У подножья Патрея — Повелительница Разлома",
        titleEn = "4-6 Foot of Mount Patreya — Mistress of the Rift",
        backgroundRes = R.drawable.bg_lilith,
        lines = listOf(
            StoryLine(
                speakerId = "demoness",
                speakerNameRu = "Лилит",
                speakerNameEn = "Lilith",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Ах, вот и мои милые гостьи! О, вы так радушно собрали все четыре амулета? Отдайте их мне!",
                textEn = "Ah, here come my lovely guests! Oh, how thoughtful of you to gather all four amulets! Hand them over to me!"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Твои игры с двойниками и ложью кончаются здесь, Лилит! Сейчас эти четыре печати закроют Адский Разлом навсегда!",
                textEn = "Your games of doppelgangers and lies end right here, Lilith! Now these four seals shut the Hellish Rift forever!"
            ),
            StoryLine(
                speakerId = "demoness",
                speakerNameRu = "Лилит",
                speakerNameEn = "Lilith",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Ха-ха! Попробуйте сначала устоять против жара Преисподней!",
                textEn = "Ha-ha! First try surviving the scorching heat of the Abyss itself!"
            )
        )
    ),
    StoryScene(
        id = "stage_406_post",
        chapterId = 4,
        stageId = 406,
        stageNumber = 6,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-6 У подножья Патрея — Покой Аврезии",
        titleEn = "4-6 Foot of Mount Patreya — Peace of Avresia",
        backgroundRes = R.drawable.bg_lilith,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Смотрите, разлом затягивается!",
                textEn = "Look — the rift is closing!"
            ),
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Вулкан затухает. Чудеса!",
                textEn = "The volcano is quieting down. Truly miraculous!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Мы сделали это! Спасибо вам!",
                textEn = "We did it! Thank you all!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Мир возвращается в королевства Аврезии. Спасибо вам, девочки!",
                textEn = "Peace returns to the kingdoms of Avresia. Thank you, girls!"
            )
        )
    )
)
