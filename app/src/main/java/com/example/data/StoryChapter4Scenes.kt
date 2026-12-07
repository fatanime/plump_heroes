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
        titleEn = "4-1 Northern Woods — Unrest in the Grove",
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
                textEn = "Leya, listen! We're marching to seal the Hellish Rift and save your ancient trees too!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Ярость леса сейчас слишком велика. Придётся остановить её отряд и доказать свои намерения!",
                textEn = "The forest's fury runs too high right now. We must hold back her pack and prove our resolve!"
            )
        )
    ),
    StoryScene(
        id = "stage_401_post",
        chapterId = 4,
        stageId = 401,
        stageNumber = 1,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-1 В лесах Северного Царства — Союзница леса",
        titleEn = "4-1 Northern Woods — Ally of the Forest",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "leya",
                speakerNameRu = "Лея",
                speakerNameEn = "Leya",
                side = SpeakerSide.RIGHT,
                textRu = "Ваши клинки не злые... Корни чувствуют в вас три амулета стихий. Идите к Болотному морю — тропы снова открыты.",
                textEn = "Your blades carry no malice... The roots sense three elemental amulets within your pack. Head to the Swamp Sea — the trails lie open."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Спасибо, Лея! Наш путь снова проходит мимо родной хижины Морганы.",
                textEn = "Thank you, Leya! Our route swings right back past Morgana's old cottage."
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
                textRu = "Смотрите на воду Болотного Моря! Разлом у Патрея уже совсем близко, и демоны снова сплели наших двойников прямо у меня под порогом.",
                textEn = "Look at the Swamp Sea waters! Patreya's rift is pulsing close now, and demons wove fresh doppelgangers right on my doorstep."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.RIGHT,
                textRu = "Ну уж нет! Мы уже давно не те новички с первого боя — сейчас эти тени разлетятся в искры!",
                textEn = "Oh no you don't! We aren't the rookies from our first skirmish anymore — those shadows will scatter in sparks!"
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
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Последний, четвёртый амулет — Амулет Запада — сокрыт в Западных чертогах за древним перевалом.",
                textEn = "The fourth and final relic — the Amulet of the West — lies hidden inside the Western Halls beyond the ancient ridge."
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                textRu = "Тогда не медлим ни минуты. Оттуда дорога ведёт прямо к Храмам Света и Огня.",
                textEn = "Then waste not a heartbeat. From there, the path climbs straight toward the Temples of Light and Fire."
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
                textRu = "Вот и Западные чертоги — земля ветров, откуда я родом! Сторожевые духи испытывают всякого, кто тянется к четвёртому амулету.",
                textEn = "Here stand the Western Halls — the wind-swept lands I hail from! Guardian spirits test anyone reaching for the fourth amulet."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Вместе со мной и щитами отряда {player} мы пройдём любое испытание! В атаку!",
                textEn = "With my hammer and {player}'s squad beside us, no trial can break our line! Charge!"
            )
        )
    ),
    StoryScene(
        id = "stage_403_post",
        chapterId = 4,
        stageId = 403,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-3 Западные чертоги — Все четыре печати",
        titleEn = "4-3 Western Halls — All Four Seals",
        backgroundRes = R.drawable.bg_leya_2,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Есть! Амулет Запада у нас! Все четыре амулета сторон света наконец собраны вместе, {player}!",
                textEn = "Got it! The Amulet of the West is ours! All four amulets of the cardinal directions are finally united, {player}!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Теперь наш путь — в Храм Света. Нам понадобится благословение служительницы Эванды, прежде чем спускаться к вулкану.",
                textEn = "Now we march to the Temple of Light. We'll need Nun Evanda's blessing before descending to the volcano."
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
        titleEn = "4-4 Temple of Light — Trial of Light",
        backgroundRes = R.drawable.bg_evanda,
        lines = listOf(
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Стой, отряд {player}. Вы несёте четыре великих амулета к самому Адскому Разлому. Докажите под сводами Храма Света, что ваши сердца не дрогнут перед тьмой!",
                textEn = "Halt, {player}'s squad. You carry four great amulets toward the Hellish Rift itself. Prove beneath the Temple of Light that your hearts won't falter!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Мы прошли полмира ради спасения Аврезии, Эванда. Принимаем твое испытание со всей честью!",
                textEn = "We crossed half the realm to save Avresia, Evanda. We accept your trial with full honor!"
            )
        )
    ),
    StoryScene(
        id = "stage_404_post",
        chapterId = 4,
        stageId = 404,
        stageNumber = 4,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "4-4 Храм Света — Благословение Эванды",
        titleEn = "4-4 Temple of Light — Evanda's Blessing",
        backgroundRes = R.drawable.bg_evanda,
        lines = listOf(
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Свет отозвался на вашу стойкость. Я благословляю ваш поход — впереди Храм Огня и подножье Патрея, где уже пирует демоница Лилит.",
                textEn = "The Light answered your resolve. Take my blessing — ahead stand the Temple of Fire and Mount Patreya's base, where demoness Lilith awaits."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Храм Огня... Мой родной дом! Скорее туда, девочки — пора вернуть ему покой!",
                textEn = "The Temple of Fire... My home! Hurry, everyone — it's time to reclaim it!"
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
                textRu = "Смотрите — лава обошла алтарь стороной, но авангард бездны занял внутренний двор! Отсюда всё и началось...",
                textEn = "Look — the lava spared the altar, yet the abyssal vanguard seized the courtyard! This is where it all began..."
            ),
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.RIGHT,
                textRu = "Священный свет и пламя очистят эти ступени. Пробиваем последний заслон перед кратером Патрея!",
                textEn = "Sacred light and flame shall cleanse these steps. Break through the final guard before Patreya's crater!"
            ),
            StoryLine(
                speakerId = "kadru",
                speakerNameRu = "Кадру",
                speakerNameEn = "Kadru",
                side = SpeakerSide.LEFT,
                textRu = "Хех... Лилит внизу уже чувствует, как мы подбираемся к её трону.",
                textEn = "Heh... Down below, Lilith can already feel us creeping toward her throne.",
                conditionHeroIdInDeck = "kadru"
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
                textRu = "Храм Огня освобождён! Вот и спуск к самому подножью Патрея — небо там багровое от пламени разлома.",
                textEn = "The Temple of Fire is free! Ahead lies the descent to Patreya's foot — the sky burns crimson with riftfire."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Четыре амулета готовы. Всё, через что мы прошли, вело к этому последнему бою. Вперёд, {player}!",
                textEn = "All four amulets are ready. Everything we've endured led to this final battle. Forward, {player}!"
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
        titleEn = "4-6 Foot of Patreya — Mistress of the Rift",
        backgroundRes = R.drawable.bg_lilith,
        lines = listOf(
            StoryLine(
                speakerId = "demoness",
                speakerNameRu = "Лилит",
                speakerNameEn = "Lilith",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Ах, вот и мои милые гостьи! Я-то думала, развлечение среди смертных окажется скучным, а вы собрали все четыре амулета?",
                textEn = "Ah, look who finally arrived! I feared mortal entertainment would grow dull, yet you actually gathered all four amulets?"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Твои игры с двойниками и ложью кончаются здесь, Лилит! Сейчас четыре печати закроют Адский Разлом навсегда!",
                textEn = "Your games of doppelgangers and deceit end here, Lilith! Tonight, the four seals shut the Hellish Rift forever!"
            ),
            StoryLine(
                speakerId = "demoness",
                speakerNameRu = "Лилит",
                speakerNameEn = "Lilith",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Ха-ха! Попробуйте сначала устоять против жара самой бездны, {player}! Потанцуем у подножья Патрея!",
                textEn = "Ha-ha! First see if you can survive the heat of the abyss itself, {player}! Let us dance at the foot of Patreya!"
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
        titleEn = "4-6 Foot of Patreya — Peace of Avresia",
        backgroundRes = R.drawable.bg_lilith,
        lines = listOf(
            StoryLine(
                speakerId = "demoness",
                speakerNameRu = "Лилит",
                speakerNameEn = "Lilith",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Ох... Какой ослепительный удар! Ладно-ладно, забирайте свою победу — но знайте, с такой компанией, {player}, я даже не прочь сражаться на вашей стороне!",
                textEn = "Ooh... What a dazzling strike! Alright, alright, claim your victory — though with company like yours, {player}, I wouldn't mind fighting on your side!"
            ),
            StoryLine(
                speakerId = "evanda",
                speakerNameRu = "Эванда",
                speakerNameEn = "Evanda",
                side = SpeakerSide.LEFT,
                textRu = "Амулеты Юга, Востока, Севера и Запада вспыхнули разом — зловещий разлом сомкнулся, и дым над Патреем рассеивается!",
                textEn = "The amulets of South, East, North, and West blazed as one — the sinister rift has sealed shut, and the smoke above Patreya is clearing!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Мы сделали это! От хижины Морганы до самого вулкана — и все вернулись целыми, да ещё и подружились по дороге!",
                textEn = "We did it! From Morgana's cottage all the way to the volcano — everyone made it through and became allies along the way!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Мир возвращается в королевства Аврезии, командир {player}. Спасибо, что вели наш отряд до самой победы!",
                textEn = "Peace returns to the realms of Avresia, Commander {player}. Thank you for leading our squad all the way to victory!"
            )
        )
    )
)
