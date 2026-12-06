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
        titleEn = "2-1 Southern Woods — Road to the East",
        backgroundRes = R.drawable.bg_iva,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Амулет Юга надёжно убран, {player}. Но здешние тропы к Востоку притихли — даже птицы не поют.",
                textEn = "The Amulet of the South is safely stowed, {player}. Yet these trails heading east have gone eerily quiet — not even the birds sing."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Вперёд уже выдвинулись дозоры в облике моих южан! Не верьте ни единому слову — это очередные тени разлома.",
                textEn = "Scouts wearing my southerners' armor already moved ahead! Trust not a word — those are more shadows from the rift."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Значит, прорубаем дорогу боем. Щиты вперёд — к бою, {player}!",
                textEn = "Then we carve the path by force. Shields up — to arms, {player}!"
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
        titleEn = "2-1 Southern Woods — Breath of the Desert",
        backgroundRes = R.drawable.bg_iva,
        lines = listOf(
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "За деревьями уже чувствуется сухой горячий ветер. Впереди пески, ведущие в Восточное королевство.",
                textEn = "Beyond the treeline, a dry hot wind is already rising. Ahead lie the sands leading to the Eastern Kingdom."
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Тёплый ветерок — это по мне! Главное, не заблудиться в барханах, пока ищем столицу королевы Власты.",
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
        titleEn = "2-2 Eastern Border — Sandy Frontier",
        backgroundRes = R.drawable.bg_vasilisa,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.LEFT,
                textRu = "У пограничных столбов снова заслон. На Востоке боятся любого чужака — особенно после слухов о ведьмах с болот.",
                textEn = "Another blockade at the border stones. Folks in the East fear every stranger — especially after rumors about swamp witches."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Нас слишком торопит беда у Патрея, чтобы спорить на каждой заставе. Прорываем кордон, {player}!",
                textEn = "The crisis at Patreya leaves us no time to argue at every gate. Break through the outpost, {player}!"
            ),
            StoryLine(
                speakerId = "vasilisa",
                speakerNameRu = "Василиса",
                speakerNameEn = "Vasilisa",
                side = SpeakerSide.LEFT,
                textRu = "Я знаю каждую дюну этого рубежа. И знаю цену приказам Власты — держите головы ниже.",
                textEn = "I know every dune along this border. And I know the cost of Vlasta's orders — keep your heads down.",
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
        titleEn = "2-2 Eastern Border — Trail to Roseville",
        backgroundRes = R.drawable.bg_vasilisa,
        lines = listOf(
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Позади и эта застава! Вдалеке уже видны багровые сады и шпили Розвиля.",
                textEn = "Another checkpoint behind us! In the distance, the crimson gardens and spires of Roseville are coming into view."
            ),
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.RIGHT,
                textRu = "Поговаривают, королева Власта совсем потеряла покой: ей всюду мерещатся заговоры, и в городе неспокойно.",
                textEn = "Word has it Queen Vlasta has lost all peace of mind: she sees conspiracies everywhere, and the city is on edge."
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
        titleRu = "2-3 На подступах к Розвилю — Багровые знамёна",
        titleEn = "2-3 Approaches to Roseville — Crimson Banners",
        backgroundRes = R.drawable.bg_vasilisa,
        lines = listOf(
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Ого, сколько алых роз вдоль дороги! Красиво, конечно, но отчего стража смотрит так, будто готова казнить за лишний вдох?",
                textEn = "Whoa, look at all those crimson roses along the road! Pretty, sure, but why are the guards glaring like breathing is a capital crime?"
            ),
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Шёпот разлома раздувает чужую жестокость втрое. Усмирим передовой отряд и войдём в город!",
                textEn = "The rift's whispers fan mortal cruelty threefold. Let's quell this vanguard and push into the city!"
            )
        )
    ),
    StoryScene(
        id = "stage_203_post",
        chapterId = 2,
        stageId = 203,
        stageNumber = 3,
        trigger = StoryTrigger.AFTER_VICTORY,
        titleRu = "2-3 На подступах к Розвилю — Сладкий запах дыма",
        titleEn = "2-3 Approaches to Roseville — Sweet Scent of Smoke",
        backgroundRes = R.drawable.bg_vasilisa,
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
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.RIGHT,
                textRu = "Похоже, в Розвиле кто-то устроил свой переполох. Будем осторожны, {player}.",
                textEn = "Sounds like someone in Roseville is stirring up trouble of their own. Stay alert, {player}."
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
        titleEn = "2-4 Inside Roseville — Turbulent Streets",
        backgroundRes = R.drawable.bg_griselda_2,
        lines = listOf(
            StoryLine(
                speakerId = "alisa",
                speakerNameRu = "Алиса",
                speakerNameEn = "Alice",
                side = SpeakerSide.LEFT,
                textRu = "Квартал перекрыт! Городская стража мечется между дворцом и старинной пекарней — они принимают за бунтовщиц и нас.",
                textEn = "The quarter is barricaded! City guards are scrambling between the palace and an old bakery — and they're mistaking us for rebels too."
            ),
            StoryLine(
                speakerId = "iva",
                speakerNameRu = "Ива",
                speakerNameEn = "Iva",
                side = SpeakerSide.RIGHT,
                textRu = "Постараемся не нанести лишних ран, но проход к замку нам всё равно придётся расчистить!",
                textEn = "Let's avoid needless harm, yet we still must clear our path toward the castle!"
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
        titleEn = "2-4 Inside Roseville — Secret Passage",
        backgroundRes = R.drawable.bg_griselda_2,
        lines = listOf(
            StoryLine(
                speakerId = "witch",
                speakerNameRu = "Моргана",
                speakerNameEn = "Morgana",
                side = SpeakerSide.RIGHT,
                textRu = "Главная площадь перед замком запечатана, зато местные проговорились о старом служебном ходе прямо из пекарни Гризельды.",
                textEn = "The main castle plaza is sealed shut, but the locals slipped up about an old service tunnel leading straight from Griselda's bakery."
            ),
            StoryLine(
                speakerId = "brunhilde",
                speakerNameRu = "Брунгильда",
                speakerNameEn = "Brunhilde",
                side = SpeakerSide.LEFT,
                textRu = "Гризельда — та самая изгнанная королевская кухарка? Вряд ли она пустит нас просто за спасибо!",
                textEn = "Griselda — the exiled royal cook? Doubt she'll wave us through for free!"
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
        titleEn = "2-5 Griselda's Bakery — Heat of the Oven",
        backgroundRes = R.drawable.bg_griselda,
        lines = listOf(
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "А ну прочь из моей кухни! Королева Власта вышвырнула меня из дворца, а теперь ещё и всякие искательницы суются под скалку!",
                textEn = "Out of my kitchen at once! Queen Vlasta tossed me out of the palace, and now stray adventurers barge right under my rolling pin!"
            ),
            StoryLine(
                speakerId = "berta",
                speakerNameRu = "Берта",
                speakerNameEn = "Berta",
                side = SpeakerSide.LEFT,
                textRu = "Эй, мы не от Власты! Мы сами к ней — забрать Амулет Востока! Может, дашь хотя бы попробовать пирожок и пропустишь?",
                textEn = "Hey, we aren't with Vlasta! We're heading to her ourselves for the Amulet of the East! Could we maybe taste a tart and pass through?"
            ),
            StoryLine(
                speakerId = "baker",
                speakerNameRu = "Гризельда",
                speakerNameEn = "Griselda",
                side = SpeakerSide.RIGHT,
                textRu = "Пирожков захотели?! Сейчас я вам испеку такой огненный приём, что мало не покажется!",
                textEn = "Want tarts, do you?! I'll bake you a fiery welcome you won't soon forget!"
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
                textRu = "Ох, ладно-ладно, не разнесите мою печь! Если вы и правда собрались проучить эту надменную Власту — вот дверь в дворцовый ход.",
                textEn = "Alright, alright, spare my ovens! If you're truly going to teach arrogant Vlasta a lesson, there's the door to the palace passage."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Благодарим, Гризельда. Отряд, приготовьтесь — за этой дверью нас ждёт сама королева Востока.",
                textEn = "Thank you, Griselda. Squad, brace yourselves — beyond that door waits the Queen of the East herself."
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
                textRu = "Какая дерзость — вломиться в тронный зал без приглашения! Вы смеете требовать Амулет Востока у его законной королевы?",
                textEn = "Such insolence — storming my throne room uninvited! You dare demand the Amulet of the East from its rightful queen?"
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Власта, у вулкана Патрея ширится Адский Разлом. Без всех четырёх амулетов падут и твой замок, и наши земли!",
                textEn = "Vlasta, the Hellish Rift widens at Mount Patreya. Without all four amulets, your castle and every realm alike will fall!"
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                isBossSpeaker = true,
                textRu = "Глупые басни! Если хотите прикоснуться к королевской реликвии — сначала выдержите шипы моих алых роз. Стража, в бой!",
                textEn = "Foolish fables! If you wish to touch a royal relic, first survive the thorns of my crimson roses. Guards, strike!"
            ),
            StoryLine(
                speakerId = "mi_and_na",
                speakerNameRu = "Ми и На",
                speakerNameEn = "Mi & Na",
                side = SpeakerSide.LEFT,
                textRu = "Хи-хи, королева опять разбушевалась! Поможем отряду {player} устроить ей громкий сюрприз?",
                textEn = "Hee-hee, the queen is throwing a tantrum again! Ready to spring a loud surprise for {player}'s squad?",
                conditionHeroIdInDeck = "mi_and_na"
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
                textRu = "Хм... Не думала, что кто-то сумеет сломить мою стражу в открытом бою. Пожалуй, в ваших словах о разломе и правда есть смысл.",
                textEn = "Hmph... I didn't expect anyone to break my guard in open combat. Perhaps there is truth in your warning about the rift after all."
            ),
            StoryLine(
                speakerId = "vlasta",
                speakerNameRu = "Власта",
                speakerNameEn = "Vlasta",
                side = SpeakerSide.RIGHT,
                expressionLevel = 8,
                textRu = "Забирайте Амулет Востока, {player}. Но предупреждаю: за пустыней лежит Северное царство — там ледяная королева Изольда никого не пощадит.",
                textEn = "Take the Amulet of the East, {player}. Yet mark my words: beyond the desert lies the Northern Kingdom — Ice Queen Isolda spares no one."
            ),
            StoryLine(
                speakerId = "olga",
                speakerNameRu = "Ольга",
                speakerNameEn = "Olga",
                side = SpeakerSide.LEFT,
                textRu = "Два амулета из четырёх у нас. Направляемся на Север — к моим родным стенам Туверска и цитадели Изольды!",
                textEn = "Two of the four amulets are ours. Now we march North — toward my homeland of Tuversk and Isolda's citadel!"
            )
        )
    )
)
