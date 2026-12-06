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
        backgroundRes = R.drawable.bg_vasilisa,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Ох, даже для меня здесь жарковато! И почему посреди барханов на нас опять выходят вооружённые патрули?",
                textEn = "Phew, even I think it's blazing hot out here! And why are armed patrols ambushing us in the middle of the dunes?!"
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                textRu = "Мои прежние приказы о перехвате ещё не дошли до дальних постов. Разгоним этот заслон и пойдём к северной границе!",
                textEn = "My counter-orders haven't reached the outer desert posts yet. Scatter this patrol and push on toward the northern border!"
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
        backgroundRes = R.drawable.bg_vasilisa,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Пески сменяются хвойным редколесьем. Чувствуете прохладу? Мы почти у рубежей Северного царства.",
                textEn = "The sands are giving way to pine woods. Feel that cool breeze? We've nearly reached the borders of the Northern Kingdom."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.RIGHT,
                textRu = "Только в этих лесах живёт дикарка Лея — говорят, она слышит каждое дерево и не любит незваных гостей.",
                textEn = "Just keep in mind Leya, the wild forest guardian, roams these woods — they say she hears every tree and dislikes uninvited guests."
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
        titleEn = "3-2 Northern Kingdom Border — Living Roots",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.LEFT,
                textRu = "Осторожно под ноги! Корни деревьев сплелись в живую стену — кто-то намеренно перекрывает тропу.",
                textEn = "Watch your step! The tree roots are braiding into a living barrier — someone is deliberately sealing this trail."
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Северный лес встревожен, как и Безымянный перед ним. Пробьёмся через кордон стражи!",
                textEn = "The northern woods are spooked just like the Nameless Forest was. Break through the border guard!"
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
        titleEn = "3-2 Northern Kingdom Border — Road to Tuversk",
        backgroundRes = R.drawable.bg_leya,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Заслон снят. Впереди Туверск — город, где царь Владимир II отказался слушать наши предупреждения.",
                textEn = "The barrier is cleared. Ahead lies Tuversk — the city where Tsar Vladimir II refused to heed our warnings."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Приготовьтесь, Ольга: земляки могут встретить нас как мятежниц, раз мы ушли без приказа.",
                textEn = "Prepare yourself, Olga: your countrymen may greet us as mutineers since we marched out without royal decree."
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
        titleEn = "3-3 Walls of Tuversk — Cold Reception",
        backgroundRes = R.drawable.bg_olga,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Гарнизон Туверска перекрыл ворота! Значит, слухи и сюда добрались раньше нас. Отряд {player}, держим щиты!",
                textEn = "Tuversk's garrison has barred the gates! Rumors reached here before us after all. Squad {player}, raise shields!"
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.RIGHT,
                textRu = "Неудивительно — на стенах иней среди лета! Изольда явно подгоняет северную зиму прямо к столице.",
                textEn = "No wonder — frost clings to the battlements in the middle of summer! Isolda is clearly pushing northern winter straight toward the capital."
            )
        )
    ),
    StoryScene(
        id = "stage_303_post",
        chapterId = 3,
        stageId = 303,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-3 У стен Туверска — В глубь столицы",
        titleEn = "3-3 Walls of Tuversk — Into the Capital",
        backgroundRes = R.drawable.bg_olga,
        lines = listOf(
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Стены пройдены. Но в самой столице бушует переполох — с ярмарочной площади уже доносится звон колокольчиков и взрывы.",
                textEn = "We're past the outer walls. Yet chaos reigns inside the capital — bells and powder blasts are ringing from the market square."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.RIGHT,
                textRu = "Взрывы?! Это же наверняка проделки тех самых сестёр-шутих Ми и На! Догоним и поглядим!",
                textEn = "Explosions?! That has to be those jester sisters Mi and Na! Let's hurry up and see!"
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
        titleRu = "3-4 В Столице царства — Засада шутих",
        titleEn = "3-4 Kingdom Capital — Jesters' Ambush",
        backgroundRes = R.drawable.bg_mi_and_na,
        lines = listOf(
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.RIGHT,
                textRu = "Тра-та-та! Добро пожаловать в столицу, гости дорогие! С вас золотишко за проход — или пара пороховых сюрпризов в подарок!",
                textEn = "Ta-da! Welcome to the capital, dear travelers! Pay the toll in gold — or accept a pair of gunpowder surprises on the house!"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Вот уж кого не хватало посреди зимы! Утихомирим этих проказниц и пробьёмся к выходу на Гледен!",
                textEn = "Just what we needed in this sudden frost! Let's subdue these troublemakers and clear the road to Gleden!"
            )
        )
    ),
    StoryScene(
        id = "stage_304_post",
        chapterId = 3,
        stageId = 304,
        stageNumber = 4,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "3-4 В Столице царства — Дорога к ледникам",
        titleEn = "3-4 Kingdom Capital — Road to the Glaciers",
        backgroundRes = R.drawable.bg_mi_and_na,
        lines = listOf(
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.RIGHT,
                textRu = "Ой-ой, какие вы серьёзные! Ладно, мы уходим — а впереди уже владения Изольды. Удачи не замёрзнуть в сосульку!",
                textEn = "Whoa, you lot don't mess around! Fine, we're outta here — Isolda's domain lies straight ahead. Try not to freeze into icicles!"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Снега всё глубже. Готовьте пламя, Берта — впереди Гледен.",
                textEn = "The snow is getting deeper. Keep your flames ready, Berta — Gleden awaits ahead."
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
                textRu = "Метель бьёт прямо в лицо! Ледяные вихри не дают разглядеть даже соседнюю шеренгу.",
                textEn = "The blizzard whips straight into our faces! Swirling frost makes it hard to spot even the next rank."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.RIGHT,
                textRu = "Держитесь ближе к моему огоньку! Прорвём внешний заслон Изольды и дойдём до её дворца!",
                textEn = "Stay close to my flames! Let's smash Isolda's outer guard and reach her palace!"
            ),
            StoryLine(
                speakerId = "elios",
                speakerNameRu = "Эллиос",
                speakerNameEn = "Elios",
                side = SpeakerSide.LEFT,
                textRu = "Эта стужа мне знакома с детства... Моя мать Изольда никогда не отступает первой.",
                textEn = "I've known this frost since childhood... My mother Isolda never yields the first blow.",
                conditionHeroIdInDeck = "elios"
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
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.LEFT,
                textRu = "За перевалом уже сверкают ледяные башни Гледена. Воздух звенит от магии холода.",
                textEn = "Beyond the pass, the glacial spires of Gleden gleam in the dusk. The air hums with frost magic."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Амулет Севера в руках Изольды. Собираемся с силами — финальная схватка главы близко, {player}.",
                textEn = "The Amulet of the North rests in Isolda's hands. Gather your strength — this chapter's decisive duel is near, {player}."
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
                textRu = "Смелые путницы... Пройти сквозь мои метели ради сказок о Патрее? Амулет Севера хранит вечный покой моих земель.",
                textEn = "Bold travelers... Marching through my blizzards over tales of Mount Patreya? The Amulet of the North preserves my realm's eternal stillness."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Если разлом прорвётся, лёд не спасёт ни Гледен, ни Туверск! Отдай Амулет Севера, Изольда — мы уже собрали два других.",
                textEn = "If the rift breaks loose, ice won't save Gleden or Tuversk! Yield the Amulet of the North, Isolda — we already hold the first two."
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Сила доказывается не речами. Выдержите дыхание вечной зимы — и я сама решу, достойны ли вы третьего амулета!",
                textEn = "Strength is proven by steel and will, not speeches. Endure the breath of eternal winter — and I shall judge if you're worthy!"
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
                textRu = "Признаю... даже мой вечный лёд дрогнул перед вашим единством. Берите Амулет Севера, {player}.",
                textEn = "I concede... even my eternal ice cracked before your unity. Take the Amulet of the North, {player}."
            ),
            StoryLine(
                speakerId = "isolda",
                speakerNameRu = "Изольда",
                speakerNameEn = "Isolda",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Остался последний — Амулет Запада. И поторопитесь: дрожь от Патрея слышна даже сквозь наши ледники.",
                textEn = "Only one remains — the Amulet of the West. Make haste: tremors from Mount Patreya echo even beneath my glaciers."
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Обратный путь лежит мимо лесов к Западным чертогам, к Храмам Света и Огня... и к самому Адскому Разлому!",
                textEn = "Our road winds back past the woods toward the Western Halls, the Temples of Light and Fire... and the Hellish Rift itself!"
            )
        )
    )
)
