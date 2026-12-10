package com.example.data

import com.example.R
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger

internal val chapter2StoryScenes: List<StoryScene> = listOf(
    // ==================== 2-1 В ЮЖНЫХ ЛЕСАХ ====================
    StoryScene(
        id = "stage_201_pre",
        chapterId = 2,
        stageId = 201,
        stageNumber = 1,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-1 В южных лесах — Дорога на Восток",
        titleEn = "2-1 In the Southern Woods — Road to the East",
        backgroundRes = R.drawable.bg_iva,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Я так надеялась, но мы что, опять идём в лес?",
                textEn = "I got my hopes up, yet are we seriously heading back into the woods?"
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Если мы пойдём напрямую, нас обнаружат солдаты короля, нужно сбить их со следа.",
                textEn = "If we take the direct road, the king's soldiers will spot us — we need to throw them off our trail."
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "В лесу ещё остались демоны, так что будем осторожны, девочки.",
                textEn = "There are still demons lurking in the woods, so let's stay careful, girls."
            )
        )
    ),
    StoryScene(
        id = "stage_201_post",
        chapterId = 2,
        stageId = 201,
        stageNumber = 1,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-1 В южных лесах — Дыхание пустыни",
        titleEn = "2-1 In the Southern Woods — Breath of the Desert",
        backgroundRes = R.drawable.bg_iva,
        lines = listOf(
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "Милый дом, прощай.",
                textEn = "Farewell, sweet home."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Сестра, мы ещё вернёмся в родные края. У нас важная миссия.",
                textEn = "Sister, we'll return home again. Right now we have an important mission."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Тёплый ветерок — это уже по мне! Главное, не заблудиться в барханах, пока ищем столицу королевы Власты.",
                textEn = "A warm breeze suits me just fine! Just let's not get lost in the dunes while looking for Queen Vlasta's capital."
            )
        )
    ),

    // ==================== 2-2 НА ГРАНИЦЕ С ВОСТОКОМ ====================
    StoryScene(
        id = "stage_202_pre",
        chapterId = 2,
        stageId = 202,
        stageNumber = 2,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-2 На границе с Востоком — Песчаный рубеж",
        titleEn = "2-2 At the Eastern Border — Sandy Frontier",
        backgroundRes = R.drawable.bg_vasilisa_2,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "Я скоро растаю от жары...",
                textEn = "I'm about to melt from this heat..."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Ты в одном платье, а я несу на себе тяжёлые латы.",
                textEn = "You're wearing a single dress while I'm hauling heavy steel armor."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Надеюсь, демоны не будут нас преследовать здесь.",
                textEn = "Let's hope the demons won't follow us out here."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Девочки, я вижу вдалеке девушку в шапке. И она целится прямо в нас!",
                textEn = "Girls, I spot a woman in a fur hat in the distance — and she's aiming straight at us!",
                conditionHeroIdInDeck = "vasilisa"
            )
        )
    ),
    StoryScene(
        id = "stage_202_post",
        chapterId = 2,
        stageId = 202,
        stageNumber = 2,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-2 На границе с Востоком — Дорога на Розвиль",
        titleEn = "2-2 At the Eastern Border — Road to Roseville",
        backgroundRes = R.drawable.bg_vasilisa_2,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Алиса, когда там уже Розвиль?",
                textEn = "Alice, how far is Roseville?"
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Скоро, но будьте начеку. Поговаривают, королева Власта совсем потеряла покой: ей всюду мерещатся заговоры, и в столице неспокойно.",
                textEn = "Soon, yet stay alert. Word has it Queen Vlasta has lost all peace of mind: she sees conspiracies everywhere, and the capital is on edge."
            )
        )
    ),

    // ==================== 2-3 НА ПОДСТУПАХ К РОЗВИЛЮ ====================
    StoryScene(
        id = "stage_203_pre",
        chapterId = 2,
        stageId = 203,
        stageNumber = 3,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-3 На подступах к Розвилю — Багровые стены",
        titleEn = "2-3 Approaches to Roseville — Crimson Walls",
        backgroundRes = R.drawable.bg_vlasta_2,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Ого, сколько алых роз растёт вдоль тропы! Красиво, конечно, но отчего стража смотрит на нас, как на врагов?",
                textEn = "Whoa, look at all those crimson roses growing along the path! Pretty, sure, yet why are the guards glaring at us like enemies?"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Я чувствую здесь злые чары. Смотрите, стражники идут на нас!",
                textEn = "I sense dark sorcery here. Watch out — the guards are marching straight at us!"
            )
        )
    ),
    StoryScene(
        id = "stage_203_post",
        chapterId = 2,
        stageId = 203,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-3 На подступах к Розвилю — Путь открыт",
        titleEn = "2-3 Approaches to Roseville — Path Open",
        backgroundRes = R.drawable.bg_vlasta_2,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Чувствуете?! Из-за городских ворот пахнет ванилью, карамелью... и, кажется, подгоревшим углём!",
                textEn = "Smell that?! Beyond the city gates, the breeze carries vanilla, caramel... and scorched charcoal!"
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "Похоже, в Розвиле кто-то устроил свой переполох.",
                textEn = "Sounds like someone in Roseville started trouble of their own."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Нам нужно держаться подальше от пекарен. В одной из них работает одна сумасшедшая пироженщица...",
                textEn = "We'd better steer clear of the bakeries. A completely unhinged pastry chef works in one of them..."
            )
        )
    ),

    // ==================== 2-4 В СТЕНАХ РОЗВИЛЯ ====================
    StoryScene(
        id = "stage_204_pre",
        chapterId = 2,
        stageId = 204,
        stageNumber = 4,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-4 В стенах Розвиля — Мятежные улицы",
        titleEn = "2-4 Within Roseville's Walls — Rebellious Streets",
        backgroundRes = R.drawable.bg_griselda_2,
        lines = listOf(
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.LEFT,
                textRu = "О нет! Стража приняла нас за демонов.",
                textEn = "Oh no! The city guard mistook us for demons."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Ещё бы! Жители Розвиля носят такие лохмотья, мы на их фоне выделяемся не в лучшую сторону!",
                textEn = "No wonder! Roseville's locals wear rags — we stick out sorely against them!"
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "Постараемся не нанести лишних ран, но попасть к Власте мы должны!",
                textEn = "Let's avoid needless wounds, yet we must break through to Vlasta!"
            )
        )
    ),
    StoryScene(
        id = "stage_204_post",
        chapterId = 2,
        stageId = 204,
        stageNumber = 4,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-4 В стенах Розвиля — Тайный ход через пекарню",
        titleEn = "2-4 Within Roseville's Walls — Bakery Passage",
        backgroundRes = R.drawable.bg_griselda_2,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Девочки, я разговорилась с местными ведьмочками. Одна из них проговорилась о старом служебном ходе прямо из пекарни Гризельды.",
                textEn = "Girls, I got talking with local witches. One let slip about an old service tunnel leading straight from Griselda's bakery."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.LEFT,
                textRu = "Беда! Гризельда — та самая изгнанная королевская кухарка! Вряд ли она пустит нас просто за спасибо!",
                textEn = "Trouble! Griselda is the exiled royal cook! Doubt she'll let us pass just for a thank-you!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Да что она сделает? Закидает нас пирогами?",
                textEn = "What could she possibly do? Pelt us with pies?"
            )
        )
    ),

    // ==================== 2-5 В ПЕКАРНЕ ГРИЗЕЛЬДЫ ====================
    StoryScene(
        id = "stage_205_pre",
        chapterId = 2,
        stageId = 205,
        stageNumber = 5,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-5 В пекарне Гризельды — Жар из печи",
        titleEn = "2-5 Griselda's Bakery — Heat from the Oven",
        backgroundRes = R.drawable.bg_griselda,
        lines = listOf(
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "А ну прочь из моей пекарни, гнусные демоны! Вас подослала ко мне Власта, не так ли?",
                textEn = "Out of my bakery at once, vile demons! Vlasta sent you after me, didn't she?"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Эй, мы не от Власты! Мы наоборот идём к ней, чтобы забрать амулет Востока. Помоги нам!",
                textEn = "Hey, we aren't with Vlasta! Quite the opposite — we're heading to claim the Amulet of the East from her. Help us!"
            ),
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "Наглые воришки. Может, и у меня вы тоже хотите что-то своровать?",
                textEn = "Brazen little thieves! Or are you hoping to steal something from me too?"
            )
        )
    ),
    StoryScene(
        id = "stage_205_post",
        chapterId = 2,
        stageId = 205,
        stageNumber = 5,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-5 В пекарне Гризельды — Ключ к замку",
        titleEn = "2-5 Griselda's Bakery — Key to the Castle",
        backgroundRes = R.drawable.bg_griselda,
        lines = listOf(
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "Ладно-ладно, силачки! Если вы и правда собрались проучить эту надменную Власту — вот та дверь, она ведёт во дворец.",
                textEn = "Alright, alright, tough girls! If you're truly going to teach arrogant Vlasta a lesson, there's the door leading straight into the palace."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Но если ты так хочешь проучить Власту, почему не сделаешь это сама?",
                textEn = "If you want Vlasta taught a lesson so badly, why don't you face her yourself?"
            ),
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "Это уже не ваше дело. Идите, пока я не передумала.",
                textEn = "That's none of your business. Go before I change my mind."
            ),
            StoryLine(
                speakerId = "vasilisa",
                speakerNameRu = "Василиса",
                speakerNameEn = "Vasilisa",
                side = SpeakerSide.LEFT,
                textRu = "Я отомщу ей за тебя, Гризи. И за всё, что она с тобой сделала.",
                textEn = "I'll avenge you, Grisi. For everything she did to you.",
                conditionHeroIdInDeck = "vasilisa"
            ),
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "Будь осторожна, Василиса. Она — само коварство.",
                textEn = "Be careful, Vasilisa. She is treachery itself.",
                conditionHeroIdInDeck = "vasilisa"
            )
        )
    ),

    // ==================== 2-6 В ЗАМКЕ КОРОЛЕВЫ ВЛАСТЫ (БОСС) ====================
    StoryScene(
        id = "stage_206_pre",
        chapterId = 2,
        stageId = 206,
        stageNumber = 6,
        trigger = StoryTrigger.BEFORE_BATTLE,
        titleRu = "2-6 В замке королевы Власты — Алые розы",
        titleEn = "2-6 Queen Vlasta's Castle — Crimson Roses",
        backgroundRes = R.drawable.bg_vlasta,
        lines = listOf(
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Какая дерзость — вломиться в тронный зал без приглашения! Я знаю, для чего вы тут! Амулет Востока, не так ли?",
                textEn = "Such insolence — storming my throne room uninvited! I know why you're here! The Amulet of the East, isn't it?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Власта, амулеты нужны, чтобы запечатать Адский Разлом. Без всех четырёх амулетов падут и твой замок, и наши земли!",
                textEn = "Vlasta, we need the amulets to seal the Hellish Rift. Without all four, both your castle and all our lands will fall!"
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Глупые басни! Если хотите забрать его, вам нужно одолеть всех нас. Молите о пощаде!",
                textEn = "Foolish fables! If you wish to take it, you must defeat every last one of us. Beg for mercy!"
            ),
            StoryLine(
                speakerId = "vasilisa",
                speakerNameRu = "Василиса",
                speakerNameEn = "Vasilisa",
                side = SpeakerSide.LEFT,
                textRu = "Власта, твоя злоба и подозрительность тебя и погубят.",
                textEn = "Vlasta, your malice and suspicion will be your undoing.",
                conditionHeroIdInDeck = "vasilisa"
            )
        )
    ),
    StoryScene(
        id = "stage_206_post",
        chapterId = 2,
        stageId = 206,
        stageNumber = 6,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-6 В замке королевы Власты — Амулет Востока",
        titleEn = "2-6 Queen Vlasta's Castle — Amulet of the East",
        backgroundRes = R.drawable.bg_vlasta,
        lines = listOf(
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Хм... Не думала, что кто-то сумеет победить меня в открытом бою. Пожалуй, в ваших словах есть истина.",
                textEn = "Hmph... I didn't expect anyone could defeat me in open combat. Perhaps there is truth in your words after all."
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Забирайте Амулет Востока. Но третий амулет достать будет сложнее: он спрятан на крайнем севере, я помогу вам его найти.",
                textEn = "Take the Amulet of the East. Yet the third amulet will be harder to claim — it's hidden in the far north, and I'll help you find it."
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "Спасибо, твоя помощь была бы очень кстати.",
                textEn = "Thank you — your help will be very welcome."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Два амулета из четырёх уже у нас. Направляемся на Север — к моим родным стенам Туверска.",
                textEn = "Two of the four amulets are ours. Now we march North — toward my homeland walls of Tuversk."
            )
        )
    )
)
