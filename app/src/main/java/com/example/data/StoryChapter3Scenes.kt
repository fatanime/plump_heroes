package com.example.data

import com.example.R
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger

internal val chapter3StoryScenes: List<StoryScene> = listOf(
    // ==================== 3-1 ВОСТОЧНАЯ ПУСТЫНЯ ====================
    StoryScene(
        id = "stage_301_pre",
        chapterId = 3,
        stageId = 301,
        stageNumber = 1,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-1 Восточная пустыня — Жаркий переход",
        titleEn = "3-1 Eastern Desert — Scorching Crossing",
        backgroundRes = R.drawable.bg_vasilisa_2,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Ох, в полдень даже для меня тут жарко! Надеюсь, мы никого не встретим.",
                textEn = "Whew, at noon it's even hot for me out here! Let's hope we don't run into anyone."
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                textRu = "Я вижу на горизонте людей, похожих на нас.",
                textEn = "I spot figures on the horizon who look just like us."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Это и есть демоны. Приготовьтесь!",
                textEn = "Those are the demons. Ready yourselves!"
            )
        )
    ),
    StoryScene(
        id = "stage_301_post",
        chapterId = 3,
        stageId = 301,
        stageNumber = 1,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-1 Восточная пустыня — Прохлада Севера",
        titleEn = "3-1 Eastern Desert — Chill of the North",
        backgroundRes = R.drawable.bg_vasilisa_2,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Чувствуете прохладу? Мы почти у рубежей Северного царства.",
                textEn = "Feel that cool breeze? We've nearly reached the borders of the Northern Realm."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.RIGHT,
                textRu = "Только в этих лесах живёт дикарка Лея — говорят, она слышит каждое дерево и не любит незваных гостей.",
                textEn = "Just beware — the wildling Leya lives in these woods. They say she hears every tree and dislikes uninvited guests."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Дикарка? Давайте с ней познакомимся!",
                textEn = "A wildling? Let's go meet her!"
            )
        )
    ),

    // ==================== 3-2 НА ГРАНИЦЕ СЕВЕРНОГО ЦАРСТВА ====================
    StoryScene(
        id = "stage_302_pre",
        chapterId = 3,
        stageId = 302,
        stageNumber = 2,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-2 На границе Северного царства — Живые корни",
        titleEn = "3-2 Northern Realm Border — Living Roots",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.LEFT,
                textRu = "Ой! Корни здесь словно живые. Вы не замечаете?",
                textEn = "Oh! The roots here move like they're alive. Don't you notice?"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "А я думала, мне одной показалось.",
                textEn = "And here I thought I was the only one seeing things."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Демоны в нашем обличье у нас за спиной. Засада!",
                textEn = "Demons wearing our faces right behind us. Ambush!"
            )
        )
    ),
    StoryScene(
        id = "stage_302_post",
        chapterId = 3,
        stageId = 302,
        stageNumber = 2,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-2 На границе Северного царства — Путь на Туверск",
        titleEn = "3-2 Northern Realm Border — Road to Tuversk",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Как же хорошо вернуться в родной край. Правда, царь Владимир точно не будет рад увидеть меня.",
                textEn = "How good it feels to be back in my homeland. Though Tsar Vladimir certainly won't be glad to see me."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Понимаю, подруга. Но мы постараемся не попадаться ему на глаза.",
                textEn = "I understand, friend. We'll do our best to stay out of his sight."
            )
        )
    ),

    // ==================== 3-3 У СТЕН ТУВЕРСКА ====================
    StoryScene(
        id = "stage_303_pre",
        chapterId = 3,
        stageId = 303,
        stageNumber = 3,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-3 У стен Туверска — Холодный приём",
        titleEn = "3-3 At Tuversk's Walls — Cold Reception",
        backgroundRes = R.drawable.bg_olga,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Гарнизон Туверска поднял ворота!",
                textEn = "Tuversk's garrison raised the gates!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "И почему так стало холодно?",
                textEn = "And why did it suddenly get so freezing cold?"
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.RIGHT,
                textRu = "Неудивительно. Я вижу наледь на стенах башен. Откуда здесь лёд посреди лета?",
                textEn = "No wonder — I see rime ice coating the tower walls. Where did ice come from in the middle of summer?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Ветра дуют с севера. Туда нам и нужно.",
                textEn = "The winds blow from the north. And that's right where we need to go."
            )
        )
    ),
    StoryScene(
        id = "stage_303_post",
        chapterId = 3,
        stageId = 303,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-3 У стен Туверска — В столице царства",
        titleEn = "3-3 At Tuversk's Walls — In the Royal Capital",
        backgroundRes = R.drawable.bg_olga,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Ах! Дом родной! Демоны сюда, надеюсь, не добрались.",
                textEn = "Ah! Home sweet home! Let's hope the demons haven't reached here."
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                textRu = "Я слышала взрывы во дворце.",
                textEn = "I heard explosions coming from the palace."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Взрывы?!",
                textEn = "Explosions?!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Это же наверняка проделки сестёр-шутих Ми и На! Из-за их длинных языков царь мне и не поверил.",
                textEn = "That must be those jester sisters Mi and Na! It's because of their loose tongues the tsar refused to believe me."
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Пора им устроить весёлый приём!",
                textEn = "Time we gave them a lively welcome of our own!"
            )
        )
    ),

    // ==================== 3-4 В СТОЛИЦЕ ЦАРСТВА ====================
    StoryScene(
        id = "stage_304_pre",
        chapterId = 3,
        stageId = 304,
        stageNumber = 4,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-4 В Столице царства — Шутовское сражение",
        titleEn = "3-4 In the Royal Capital — Jesters' Skirmish",
        backgroundRes = R.drawable.bg_mi_and_na,
        lines = listOf(
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.RIGHT,
                textRu = "Ми, смотри, вернулась блудная подруга. Видимо, за родными стенами всё совсем грустно!",
                textEn = "Mi, look — our prodigal friend came back! Guess things outside the homeland went poorly!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Я пришла разобраться с вами, проказницы. Научим болтушек уму-разуму!",
                textEn = "I came to settle scores with you troublemakers. Let's teach these chatterboxes some sense!"
            )
        )
    ),
    StoryScene(
        id = "stage_304_post",
        chapterId = 3,
        stageId = 304,
        stageNumber = 4,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-4 В Столице царства — Дорога на Север",
        titleEn = "3-4 In the Royal Capital — Road North",
        backgroundRes = R.drawable.bg_mi_and_na,
        lines = listOf(
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.RIGHT,
                textRu = "Прости нас, Ольга, чем можем вам помочь?",
                textEn = "Forgive us, Olga — how can we help you?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Скажите, у кого Амулет Севера?",
                textEn = "Tell us, who holds the Amulet of the North?"
            ),
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.RIGHT,
                textRu = "Он у Изольды, ищите её в Гледене.",
                textEn = "Isolda has it — look for her in Gleden."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.LEFT,
                textRu = "Изольда?",
                textEn = "Isolda?"
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                textRu = "Узурпаторша Севера! Давно я хотела с ней встретиться.",
                textEn = "The usurper of the North! I've long wanted to meet her."
            )
        )
    ),

    // ==================== 3-5 НА ПУТИ К ГЛЕДЕНУ ====================
    StoryScene(
        id = "stage_305_pre",
        chapterId = 3,
        stageId = 305,
        stageNumber = 5,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-5 На пути к Гледену — Снежная буря",
        titleEn = "3-5 Road to Gleden — Snowstorm",
        backgroundRes = R.drawable.bg_isolda,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Метель бьёт прямо в лицо! Ледяные вихри не дают разглядеть даже собственный нос!",
                textEn = "The blizzard whips straight into our faces! Icy gales won't even let us see our own noses!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.RIGHT,
                textRu = "Держитесь ближе к моему огню! Нам нужно скорее добраться до неё!",
                textEn = "Stay close to my flames! We need to reach her fast!"
            )
        )
    ),
    StoryScene(
        id = "stage_305_post",
        chapterId = 3,
        stageId = 305,
        stageNumber = 5,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-5 На пути к Гледену — Ледяные врата",
        titleEn = "3-5 Road to Gleden — Frozen Gates",
        backgroundRes = R.drawable.bg_isolda,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "За перевалом уже сверкают ледяные башни Гледена. Воздух звенит от магии холода.",
                textEn = "Beyond the pass, the icy towers of Gleden already gleam. The air chimes with frost magic."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Тогда вперёд!",
                textEn = "Then forward!"
            )
        )
    ),

    // ==================== 3-6 В ЛОГОВЕ ИЗОЛЬДЫ (БОСС) ====================
    StoryScene(
        id = "stage_306_pre",
        chapterId = 3,
        stageId = 306,
        stageNumber = 6,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "3-6 В логове Изольды — Королева холода",
        titleEn = "3-6 Isolda's Lair — Queen of Frost",
        backgroundRes = R.drawable.bg_isolda_2,
        lines = listOf(
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Смелые путницы... Пройти сквозь мои метели ради амулета? Кто вам сказал, что я отдам его просто так?",
                textEn = "Bold travelers... Braving my blizzards for an amulet? Who told you I would hand it over so easily?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Если разлом увеличится, то твой край растает от жара из Преисподней. Отдай Амулет Севера, Изольда, и мы уйдём с миром!",
                textEn = "If the rift widens, your frozen land will melt in hellfire from below. Yield the Amulet of the North, Isolda, and we'll depart in peace!"
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Сила доказывается не речами. Попробуйте отобрать его у меня силой!",
                textEn = "Strength is proven by might, not speeches. Try taking it from me by force!"
            )
        )
    ),
    StoryScene(
        id = "stage_306_post",
        chapterId = 3,
        stageId = 306,
        stageNumber = 6,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-6 В логове Изольды — Амулет Севера",
        titleEn = "3-6 Isolda's Lair — Amulet of the North",
        backgroundRes = R.drawable.bg_isolda_2,
        lines = listOf(
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Вы победили... Амулет ваш...",
                textEn = "You prevailed... The amulet is yours..."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Остался последний — Амулет Запада. Я знаю, где он хранится! Нам нужно скорее отправляться в путь!",
                textEn = "Only one remains — the Amulet of the West. I know where it's kept! We must set out right away!"
            ),
            StoryLine(
                speakerId = "vasilisa",
                speakerNameRu = "Василиса",
                speakerNameEn = "Vasilisa",
                side = SpeakerSide.LEFT,
                textRu = "Загоним демонов обратно в Ад!",
                textEn = "Let's drive those demons straight back to Hell!",
                conditionHeroIdInDeck = "vasilisa"
            )
        )
    )
)
