package com.example.data

import com.example.R
import com.example.i18n.GameLocaleState
import com.example.i18n.localizedName
import com.example.model.BattleCard
import com.example.model.CampaignChapter
import com.example.model.HeroCard
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger

object StoryRepository {

    private val chapter1Scenes: List<StoryScene> = listOf(
        // ==================== 1-1 ДОМИК МОРГАНЫ ====================
        StoryScene(
            id = "stage_101_pre",
            chapterId = 1,
            stageId = 101,
            stageNumber = 1,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-1 Домик Морганы — Сбор у Болотного моря",
            titleEn = "1-1 Morgana's Cottage — Gathering by the Swamp Sea",
            backgroundRes = R.drawable.bg_morgana,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Мы у хижины Морганы, {player}. Царь Владимир не поверил вестям из Храма Огня, но отряд уже в сборе. Дисциплина превыше всего — держите строй!",
                    textEn = "We've reached Morgana's cottage, {player}. Tsar Vladimir refused to believe the warning from the Temple of Fire, yet our squad stands ready. Discipline above all — hold formation!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.RIGHT,
                    textRu = "Тише, железная леди. Приглядитесь к силуэтам у изгороди! Демоны разлома уже лепят двойников из наших отражений.",
                    textEn = "Quiet, iron lady. Look closely at the silhouettes by the fence! Rift demons are already shaping doppelgangers from our own likeness."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.LEFT,
                    textRu = "Ух ты, мои двойники? Спорим, настоящий огонёк Храма Огня они не скопируют! Пора устроить тёплый приём!",
                    textEn = "Ooh, copies of us? Bet they can't match real Temple of Fire sparks! Let's give them a warm welcome!"
                ),
                StoryLine(
                    speakerId = "elios",
                    speakerNameRu = "Эллиос",
                    speakerNameEn = "Elios",
                    speakerRoleRu = "Маг-альбинос",
                    speakerRoleEn = "Albino Mage",
                    side = SpeakerSide.LEFT,
                    textRu = "Морозная гладь чует подмену безошибочно. Эти тени хрупки — разобьём их в первом же натиске.",
                    textEn = "Frost senses the mimicry effortlessly. These shadows are brittle — we shall shatter them in the opening clash.",
                    conditionHeroIdInDeck = "elios"
                )
            )
        ),
        StoryScene(
            id = "stage_101_post",
            chapterId = 1,
            stageId = 101,
            stageNumber = 1,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-1 Домик Морганы — Путь за первым амулетом",
            titleEn = "1-1 Morgana's Cottage — Path to the First Amulet",
            backgroundRes = R.drawable.bg_morgana,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Фух, рассыпались в дым! Значит, слухи не врали — твари и вправду прикрываются знакомыми лицами.",
                    textEn = "Whew, vanished into smoke! So the rumors were true — those fiends really wear familiar faces."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.RIGHT,
                    textRu = "И это лишь разведчики. Чтобы запечатать Адский Разлом, нужны четыре древних амулета сторон света.",
                    textEn = "And those were mere scouts. To seal the Hellish Rift, we need the four ancient amulets of the cardinal directions."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.RIGHT,
                    textRu = "Первый — Амулет Юга — покоится в сокровищнице короля Людвига в Рэдволе. Дорога туда лежит через лес на юг, {player}.",
                    textEn = "The first — the Amulet of the South — rests in King Ludwig's treasury in Redwall. Our road leads south through the woods, {player}."
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Тогда не теряем ни часа. Брунгильда, веди тропами Безымянного леса. Выступаем!",
                    textEn = "Then we lose not an hour. Brunhilde, guide us along the Nameless Forest trails. Move out!"
                )
            )
        ),

        // ==================== 1-2 ЛАГЕРЬ БАНДИТОВ ====================
        StoryScene(
            id = "stage_102_pre",
            chapterId = 1,
            stageId = 102,
            stageNumber = 2,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-2 Лагерь бандитов — Засада на тракте",
            titleEn = "1-2 Bandit Camp — Ambush on the Road",
            backgroundRes = R.drawable.bg_brunhilde,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Пригнитесь! Костры дымят прямо поперёк южного тракта. Это стоянка лесных налётчиц.",
                    textEn = "Keep low! Campfires are smoking right across the southern road. That's a forest raiders' camp."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Ой, да какие они грозные? Стоят как заворожённые! Может, им просто не хватает хорошего метеоритного дождика?",
                    textEn = "Oh, how scary can they be? They're standing around in a trance! Maybe they just need a proper meteor shower?"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Нет, взгляни на их глаза — лагерь окутан тёмной дымкой. Пробиваем заслон с флангов, {player}, прикрою первую линию щитом!",
                    textEn = "No, look at their eyes — a dark haze hangs over the camp. Break through on the flanks, {player}, I'll shield the front line!"
                )
            )
        ),
        StoryScene(
            id = "stage_102_post",
            chapterId = 1,
            stageId = 102,
            stageNumber = 2,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-2 Лагерь бандитов — Найденные карты",
            titleEn = "1-2 Bandit Camp — Stolen Maps",
            backgroundRes = R.drawable.bg_brunhilde,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Смотрите, в шатре валялись потрёпанные карты Южного королевства. Кто-то подкупил или одурманил банду, чтобы перекрыть переправу.",
                    textEn = "Look here — tattered maps of the Southern Kingdom inside their tent. Someone bribed or bewitched them to seal off this crossing."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.RIGHT,
                    textRu = "И следы ведут глубже в чащу. Лес шепчет недоброе — впереди его берегиня, и вряд ли она встретит нас с чаем.",
                    textEn = "And the trail leads deeper into the thicket. The forest whispers uneasily — its guardian lies ahead, and she won't greet us with tea."
                ),
                StoryLine(
                    speakerId = "vasilisa",
                    speakerNameRu = "Василиса",
                    speakerNameEn = "Vasilisa",
                    speakerRoleRu = "Царица Ночи",
                    speakerRoleEn = "Queen of the Night",
                    side = SpeakerSide.RIGHT,
                    textRu = "Ночные тени уже донесли мне запах чужой магии в кронах. Будьте начеку, {player}.",
                    textEn = "Night shadows already carry the scent of restless magic in the canopy. Stay sharp, {player}.",
                    conditionHeroIdInDeck = "vasilisa"
                )
            )
        ),

        // ==================== 1-3 ЧАЩА БЕЗЫМЯННОГО ЛЕСА ====================
        StoryScene(
            id = "stage_103_pre",
            chapterId = 1,
            stageId = 103,
            stageNumber = 3,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-3 Чаща Безымянного леса — Лесная целительница",
            titleEn = "1-3 Nameless Forest Thicket — The Forest Healer",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Постойте! Это же Безымянный лес, мой родной край... А среди ветвей — Ива! Эй, Ива, это мы!",
                    textEn = "Wait! This is the Nameless Forest, my home... And there among the branches — it's Iva! Hey, Iva, it's us!"
                ),
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    speakerRoleRu = "Лесная целительница",
                    speakerRoleEn = "Forest Healer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Не подходите! Лес задыхается от копоти и лжи! Демоны уже приходили в обличье путников — я никому не дам тронуть рощу!",
                    textEn = "Stay back! The woods are choking on soot and deceit! Demons have already walked here wearing travelers' faces — I'll let no one harm the grove!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Словами сквозь морок не пробиться. Придётся остановить её бережно, но решительно!",
                    textEn = "Words won't pierce the haze. We must stop her carefully, yet decisively!"
                )
            )
        ),
        StoryScene(
            id = "stage_103_post",
            chapterId = 1,
            stageId = 103,
            stageNumber = 3,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-3 Чаща Безымянного леса — Вести о Рэдволе",
            titleEn = "1-3 Nameless Forest Thicket — News of Redwall",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    speakerRoleRu = "Лесная целительница",
                    speakerRoleEn = "Forest Healer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Ах... туман отступил. Брунгильда! Простите меня, девочки... Я и впрямь думала, что это новая уловка разлома.",
                    textEn = "Ah... the mist has lifted. Brunhilde! Forgive me, everyone... I truly thought you were another illusion from the rift."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.LEFT,
                    textRu = "Не переживай! Я даже специально била вполсилы, чтобы не подпалить твои любимые папоротники!",
                    textEn = "Don't worry! I even held back my sparks so I wouldn't scorch your favorite ferns!"
                ),
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    speakerRoleRu = "Лесная целительница",
                    speakerRoleEn = "Forest Healer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Позвольте мне перевязать ваши ссадины. И знайте: на границе Юга неспокойно — стража Рэдвола закрыла тракт и готовится к обороне. Я догоню вас, как только успокою лес!",
                    textEn = "Let me tend to your wounds. And beware: the southern border is tense — Redwall's guard sealed the road and braced for siege. I'll catch up as soon as the grove is safe!"
                )
            )
        ),

        // ==================== 1-4 НА ГРАНИЦЕ ЮЖНОГО КОРОЛЕВСТВА ====================
        StoryScene(
            id = "stage_104_pre",
            chapterId = 1,
            stageId = 104,
            stageNumber = 4,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-4 На границе Южного королевства — Закрытый кордон",
            titleEn = "1-4 Southern Kingdom Border — Sealed Outpost",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Впереди пограничный пост. Мы идём с миром и несем весть о разломе у вулкана Патрея — пропустите отряд {player}!",
                    textEn = "Border outpost ahead! We come in peace bearing urgent word of the rift at Mount Patreya — let {player}'s squad pass!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Ой-ой, похоже, у них строгий приказ вообще никого не пускать с севера! Смотрите, как блестят копья на заставе!",
                    textEn = "Uh-oh, looks like they have strict orders to turn back everyone from the north! Look at all those raised spears at the outpost!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.LEFT,
                    textRu = "Когда люди напуганы оборотнями, дипломатия бессильна. Снесём заслон аккуратно, но быстро.",
                    textEn = "When mortals fear shapeshifters, diplomacy fails. Let's sweep this blockade aside — swiftly and cleanly."
                )
            )
        ),
        StoryScene(
            id = "stage_104_post",
            chapterId = 1,
            stageId = 104,
            stageNumber = 4,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-4 На границе Южного королевства — Впереди Рэдвол",
            titleEn = "1-4 Southern Kingdom Border — Redwall on the Horizon",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Кордон прорван! За холмом уже виднеются красные башни Рэдвола — впечатляющая крепость.",
                    textEn = "Blockade broken! Over the ridge, Redwall's crimson towers are already rising — what a fortress."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.RIGHT,
                    textRu = "Стены высокие, зато и сокровищница короля Людвига наверняка блестит так, что видно издалека! Идём скорее!",
                    textEn = "Tall walls mean King Ludwig's treasury probably gleams from miles away! Let's hurry!"
                )
            )
        ),

        // ==================== 1-5 У СТЕН РЭДВОЛА ====================
        StoryScene(
            id = "stage_105_pre",
            chapterId = 1,
            stageId = 105,
            stageNumber = 5,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-5 У стен Рэдвола — Авангард короля",
            titleEn = "1-5 At Redwall's Gates — Royal Vanguard",
            backgroundRes = R.drawable.bg_alisa,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Ворота Рэдвола закрыты, а на площади выстроен городской гарнизон. Приготовьтесь к плотному бою!",
                    textEn = "Redwall's gates are barred and the city garrison stands lined across the square. Brace for a tough clash!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.RIGHT,
                    textRu = "Чувствуете, как звенит воздух? Кто-то уже шепнул местным, будто северянки идут грабить южную казну.",
                    textEn = "Feel that hum in the air? Someone already whispered to the locals that northerners marched here to plunder their vault."
                ),
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    speakerRoleRu = "Охотница Запада",
                    speakerRoleEn = "Huntress of the West",
                    side = SpeakerSide.LEFT,
                    textRu = "Ну, после прорыва поговорим по душам. Вперёд, {player}, покажем южанкам северный напор!",
                    textEn = "Well, we'll talk things over once we break through. Forward, {player}, let's show the southerners some grit!"
                )
            )
        ),
        StoryScene(
            id = "stage_105_post",
            chapterId = 1,
            stageId = 105,
            stageNumber = 5,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-5 У стен Рэдвола — Путь к сокровищнице",
            titleEn = "1-5 At Redwall's Gates — Path to the Vault",
            backgroundRes = R.drawable.bg_alisa,
            lines = listOf(
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.LEFT,
                    textRu = "Ура, ворота распахнулись! Слышите этот тяжёлый звон стали внутри дворца?",
                    textEn = "Hurrah, the gates swung wide! Hear that heavy ring of steel inside the palace?"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.RIGHT,
                    textRu = "Это не обычная стража. Порог сокровищницы охраняет лучшая валькирия короля Людвига — сама Алиса. Соберитесь с силами!",
                    textEn = "That is no ordinary guard. King Ludwig's finest Valkyrie — Alice herself — stands before the treasury threshold. Steel yourselves!"
                )
            )
        ),

        // ==================== 1-6 У СОКРОВИЩНИЦЫ ЛЮДВИГА (БОСС) ====================
        StoryScene(
            id = "stage_106_pre",
            chapterId = 1,
            stageId = 106,
            stageNumber = 6,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-6 У сокровищницы Людвига — Валькирия Юга",
            titleEn = "1-6 Ludwig's Treasury — Valkyrie of the South",
            backgroundRes = R.drawable.bg_alisa_2,
            lines = listOf(
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    speakerRoleRu = "Воительница Юга",
                    speakerRoleEn = "Warrior of the South",
                    side = SpeakerSide.RIGHT,
                    isBossSpeaker = true,
                    textRu = "Ни шагу дальше! Вы пробили ворота Рэдвола и явились за Амулетом Юга. Пока я дышу, ни одна лазутчица не коснётся святыни Людвига!",
                    textEn = "Not one step further! You breached Redwall's gates and came for the Amulet of the South. While I draw breath, no intruder touches Ludwig's relic!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Алиса, опомнись! У вулкана Патрея открылся разлом, демоны сеют распри между королевствами. Амулет нужен, чтобы спасти всю Аврезию!",
                    textEn = "Alice, listen! A rift tore open at Mount Patreya, and demons sow strife between our kingdoms. We need the amulet to save all of Avresia!"
                ),
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    speakerRoleRu = "Воительница Юга",
                    speakerRoleEn = "Warrior of the South",
                    side = SpeakerSide.RIGHT,
                    isBossSpeaker = true,
                    textRu = "Хватит речей! Голоса шептали мне, что самозванки прикроются сказками о демонах. Докажите свою честь в бою!",
                    textEn = "Enough talk! Whispers warned me impostors would hide behind tales of demons. Prove your honor in battle!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    speakerRoleRu = "Болотная Ведьма",
                    speakerRoleEn = "Swamp Witch",
                    side = SpeakerSide.LEFT,
                    textRu = "На ней печать иллюзии — пока не собьём пыл в честной схватке, она нас не услышит. Все к бою, {player}!",
                    textEn = "She's clouded by a whisper-hex — until we best her in an honest fight, she won't hear us. Ready weapons, {player}!"
                ),
                StoryLine(
                    speakerId = "kadru",
                    speakerNameRu = "Кадру",
                    speakerNameEn = "Kadru",
                    speakerRoleRu = "Королева Ядов",
                    speakerRoleEn = "Queen of Venoms",
                    side = SpeakerSide.LEFT,
                    textRu = "Какая упрямая валькирия... Что ж, Тартар любит тех, кто ломается с таким звоном.",
                    textEn = "What a stubborn Valkyrie... Good. Tartarus loves breaking proud shields.",
                    conditionHeroIdInDeck = "kadru"
                )
            )
        ),
        StoryScene(
            id = "stage_106_post",
            chapterId = 1,
            stageId = 106,
            stageNumber = 6,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-6 У сокровищницы Людвига — Амулет Юга",
            titleEn = "1-6 Ludwig's Treasury — Amulet of the South",
            backgroundRes = R.drawable.bg_alisa_2,
            lines = listOf(
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    speakerRoleRu = "Воительница Юга",
                    speakerRoleEn = "Warrior of the South",
                    side = SpeakerSide.RIGHT,
                    expressionLevel = 8,
                    textRu = "Фух... Вы дрались честно и не тронули ни единой лишней монеты в казне. Пелена спала с глаз... Простите, что усомнилась в вас.",
                    textEn = "Huff... You fought with honor and didn't touch a single coin in the vault. The veil has lifted from my eyes... Forgive me for doubting you."
                ),
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    speakerRoleRu = "Воительница Юга",
                    speakerRoleEn = "Warrior of the South",
                    side = SpeakerSide.RIGHT,
                    expressionLevel = 8,
                    textRu = "Вот — Амулет Юга. Король Людвиг доверил его мне для защиты королевства, и сейчас его место — у вас, {player}. А скоро и мой молот будет к вашим услугам!",
                    textEn = "Here — the Amulet of the South. King Ludwig entrusted it to me to guard the realm, and right now it belongs with you, {player}. Soon my hammer will stand beside you too!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    speakerRoleRu = "Озорная Пиромантка",
                    speakerRoleEn = "Mischievous Pyromancer",
                    side = SpeakerSide.LEFT,
                    textRu = "Ура! Первый из четырёх амулетов наш! Куда теперь? Говорят, в Восточном королевстве в Розвиле есть потрясающая пекарня... и какая-то грозная королева Власта!",
                    textEn = "Yay! The first of the four amulets is ours! Where next? They say Roseville in the Eastern Kingdom has an amazing bakery... and a rather fierce Queen Vlasta!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    speakerRoleRu = "Рыцарь Севера",
                    speakerRoleEn = "Knight of the North",
                    side = SpeakerSide.LEFT,
                    textRu = "Верно. Наш следующий шаг — Восток и Амулет Востока. Отправляемся, отряд!",
                    textEn = "Right. Our next objective is the East and the Amulet of the East. Forward, squad!"
                )
            )
        )
    )

    private val allScenes: List<StoryScene> by lazy {
        chapter1Scenes + chapter2StoryScenes + chapter3StoryScenes + chapter4StoryScenes
    }

    fun getAllStoryScenes(): List<StoryScene> = allScenes

    fun getScenesForChapter(chapterId: Int): List<StoryScene> =
        allScenes.filter { it.chapterId == chapterId }

    fun getSceneForStage(stageId: Int, trigger: StoryTrigger): StoryScene? =
        allScenes.firstOrNull { it.stageId == stageId && it.trigger == trigger }

    fun filterLinesForSquad(
        lines: List<StoryLine>,
        activeDeckHeroIds: List<String?>,
        allHeroes: List<HeroCard>,
        playerName: String
    ): List<StoryLine> {
        val unlockedInDeck = activeDeckHeroIds.filterNotNull().filter { heroId ->
            allHeroes.any { it.id == heroId && it.isUnlocked }
        }.toSet()
        return lines
            .filter { line -> line.conditionHeroIdInDeck == null || line.conditionHeroIdInDeck in unlockedInDeck }
            .map { line ->
                line.copy(
                    textRu = line.textRu.replace("{player}", playerName),
                    textEn = line.textEn.replace("{player}", playerName)
                )
            }
    }

    fun isSceneUnlockedInArchive(
        scene: StoryScene,
        viewedIds: Set<String>,
        chapters: List<CampaignChapter>
    ): Boolean {
        if (scene.id in viewedIds) return true
        val stage = chapters
            .firstOrNull { it.id == scene.chapterId }
            ?.stages
            ?.firstOrNull { it.id == scene.stageId }
        return stage != null && stage.stars > 0
    }

    fun getBossMidBattleLine(campaignStageId: Int?, bossCard: BattleCard): String {
        val isEn = GameLocaleState.isEnglish
        return when (campaignStageId) {
            106 -> if (isEn) {
                "Strong... Yet Redwall's shield won't fall! Could it be you truly aren't here to plunder?.."
            } else {
                "Сильны... Но щит Рэдвола не падёт! Неужели вы и правда пришли не грабить?.."
            }
            206 -> if (isEn) {
                "How dare you bruise my crimson roses?! Guards — off with their heads!"
            } else {
                "Как вы смеете мять мои алые розы?! Стража — голову с плеч!"
            }
            306 -> if (isEn) {
                "My frozen throne does not crack so easily... Taste the true blizzard of Gleden!"
            } else {
                "Ледяной трон не дрогнет от таких ударов... Почувствуйте настоящую стужу Глэдена!"
            }
            406 -> if (isEn) {
                "Impressive, mortals! Let's see how long you last once the Rift burns at full fury!"
            } else {
                "Впечатляет, смертные! Посмотрим, надолго ли вас хватит, когда Разлом вспыхнет в полную мощь!"
            }
            else -> if (isEn) {
                "Not bad, ${bossCard.localizedName()} won't surrender without a fierce final stand!"
            } else {
                "Неплохо! Но так просто этот рубеж я не отдам!"
            }
        }
    }
}
