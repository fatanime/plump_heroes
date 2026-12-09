package com.example.data

import com.example.R
import com.example.i18n.GameLocaleState
import com.example.i18n.localizedName
import com.example.model.BattleCard
import com.example.model.CampaignChapter
import com.example.model.HeroBattleQuote
import com.example.model.HeroCard
import com.example.model.QuoteContext
import com.example.model.SpeakerSide
import com.example.model.StoryLine
import com.example.model.StoryScene
import com.example.model.StoryTrigger
import com.example.model.resolveHeroFaceDrawableRes

object StoryRepository {

    private val chapter1Scenes: List<StoryScene> = listOf(
        // ==================== 1-1 ДОМИК МОРГАНЫ ====================
        StoryScene(
            id = "stage_101_pre",
            chapterId = 1,
            stageId = 101,
            stageNumber = 1,
            trigger = StoryTrigger.BEFORE_BATTLE,
            titleRu = "1-1 Домик Морганы — Сбор у ведьмочки",
            titleEn = "1-1 Morgana's Cottage — Gathering at the Witch's",
            backgroundRes = R.drawable.bg_morgana,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Как же хорошо, что ты теперь с нами, Моргана! Царь Севера мне не поверил, поэтому любая помощь будет не лишней!",
                    textEn = "How wonderful that you're with us now, Morgana! The Tsar of the North didn't believe me, so every bit of help matters!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Короли или цари, все думают только о себе! *Всматриваясь в окно* Я вижу, что снаружи нас уже ждут демонические копии.",
                    textEn = "Kings or tsars, they all care only for themselves! *Peering out the window* I can see demonic copies already waiting for us outside."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Да мы их одной левой победим, девочки! Спорим, настоящий огонёк Храма Огня они не скопируют! Пора устроить им тёплый приём!",
                    textEn = "We'll beat them single-handed, girls! Bet they can't copy real Temple of Fire sparks! Let's give them a warm welcome!"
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
            titleEn = "1-1 Morgana's Cottage — Quest for the First Amulet",
            backgroundRes = R.drawable.bg_morgana,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Ха, демоны бежали! Значит, ты была права, Моргана, твари и вправду прикрываются знакомыми лицами.",
                    textEn = "Ha, the demons fled! So you were right, Morgana — those fiends really wear familiar faces."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "И это лишь разведчики.",
                    textEn = "And those were merely scouts."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Я вычитала в своих свитках, что чтобы запечатать Адский Разлом, нужны четыре древних амулета сторон света. Но где они?",
                    textEn = "I read in my scrolls that sealing the Hellish Rift requires four ancient amulets of the cardinal directions. But where are they?"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Я знаю, где один из них.\nАмулет Юга спрятан в сокровищнице короля Людвига в Рэдволе. Но охраняет его очень сильная валькирия.",
                    textEn = "I know where one of them lies.\nThe Amulet of the South is hidden in King Ludwig's treasury in Redwall. Yet a mighty valkyrie guards it."
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Тогда нам надо поспешить! Брунгильда, веди нас через Безымянный лес!",
                    textEn = "Then we must hurry! Brunhilde, guide us through the Nameless Forest!"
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
            titleRu = "1-2 Лагерь бандитов — Засада",
            titleEn = "1-2 Bandit Camp — Ambush",
            backgroundRes = R.drawable.bg_brunhilde,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Кажется, мы у моего лагеря. Но что-то тут не так.",
                    textEn = "Looks like we've reached my camp. Something feels off here, though."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Это демоны! Я чувствую тёмную энергию от них.",
                    textEn = "Those are demons! I feel dark energy radiating off them."
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Видимо, придётся брать штурмом. Вперёд!",
                    textEn = "Seems we'll have to storm our way through. Forward!"
                )
            )
        ),
        StoryScene(
            id = "stage_102_post",
            chapterId = 1,
            stageId = 102,
            stageNumber = 2,
            trigger = StoryTrigger.AFTER_VICTORY,
            titleRu = "1-2 Лагерь бандитов — Найденная карта",
            titleEn = "1-2 Bandit Camp — The Found Map",
            backgroundRes = R.drawable.bg_brunhilde,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Смотрите, в шатре валялась карта Аврезии. Она нам очень поможет.",
                    textEn = "Look — a map of Avresia was lying inside the tent. It will help us greatly."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Зачем демонам карта? Чёрт! Они тоже охотятся за амулетами!",
                    textEn = "Why would demons need a map? Damn! They're hunting the amulets too!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Ой, девочки. Надо торопиться, пока эти твари не обогнали нас!",
                    textEn = "Oh no, girls! We have to hurry before those fiends beat us to them!"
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
            titleEn = "1-3 Nameless Forest Thicket — Forest Healer",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Ива? Это ты? Не бойся, мы не демоны.",
                    textEn = "Iva? Is that you? Don't be afraid, we aren't demons."
                ),
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    side = SpeakerSide.RIGHT,
                    textRu = "А что их бояться! Это от людей много проблем.",
                    textEn = "Why fear demons? It's humans who bring all the trouble!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Что она несёт? Бруни, она всегда была такой?",
                    textEn = "What is she talking about? Bruni, has she always been like this?"
                ),
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Ива — моя сестра. Она бежала из лагеря, не желая подлечивать моих друзей. Но такой я её вижу впервые.",
                    textEn = "Iva is my sister. She fled camp refusing to heal my companions, yet I've never seen her act like this before."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Видимо, придётся кулаками выбить всю дурь из её головы. Вперёд!",
                    textEn = "Looks like we'll have to knock that nonsense out of her head the hard way. Forward!"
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
                    side = SpeakerSide.RIGHT,
                    textRu = "Ах... Что это было, я словно вышла из тумана.",
                    textEn = "Ah... What happened? It feels like I just stepped out of a fog."
                ),
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Сестра, мы освободили тебя от чар демонов. Они уже повсюду.",
                    textEn = "Sister, we freed you from the demons' hex. Those fiends are everywhere now."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Не переживай! Я специально била вполсилы, чтобы не подпалить твои любимые папоротники!",
                    textEn = "Don't worry! I held back on purpose so I wouldn't singe your favorite ferns!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Присоединяйся к нам, мы остановим зло, вылезшее из-под земли близ Патрея!",
                    textEn = "Join us — together we'll stop the evil crawling out from beneath Mount Patreya!"
                ),
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    side = SpeakerSide.RIGHT,
                    textRu = "Мне надо уладить дела в лесу, и я присоединюсь к вам. А пока, давайте я обработаю ваши раны, девочки.",
                    textEn = "I need to settle things in the woods first, then I'll catch up. For now, let me tend your wounds, girls."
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
            titleRu = "1-4 На границе Южного королевства — Выход из леса",
            titleEn = "1-4 Southern Kingdom Border — Out of the Woods",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Когда уже лес закончится, Бруни? Я устала выливать воду из сапог!",
                    textEn = "When does this forest finally end, Bruni? I'm tired of pouring water out of my boots!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.RIGHT,
                    textRu = "Тебя бы в Храм Огня, там ты сразу поймёшь цену воде!",
                    textEn = "Try visiting the Temple of Fire — you'd learn the true value of water pretty fast!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Девочки, не ссорьтесь! *Разнимая Берту и Ольгу*. Демоны этого и хотят.",
                    textEn = "Girls, stop bickering! *Separating Berta and Olga* That's exactly what the demons want."
                ),
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Мы почти вышли. Будьте готовы, я слышала шорох в кустах.",
                    textEn = "We're nearly out. Stay sharp — I just heard rustling in the bushes."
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
            titleEn = "1-4 Southern Kingdom Border — Redwall Ahead",
            backgroundRes = R.drawable.bg_iva,
            lines = listOf(
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Демоны разбежались кто куда!",
                    textEn = "The demons scattered in every direction!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.RIGHT,
                    textRu = "Отлично, давайте уже выйдем из леса. Он и вправду кажется бесконечным.",
                    textEn = "Great, let's get out of these woods already. They really feel endless."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.LEFT,
                    textRu = "Надеюсь, Алиса не примет нас за демонов.",
                    textEn = "Let's just hope Alice doesn't mistake us for demons."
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
            titleRu = "1-5 У стен Рэдвола — Демоны у стен",
            titleEn = "1-5 At Redwall's Gates — Demons at the Walls",
            backgroundRes = R.drawable.bg_alisa,
            lines = listOf(
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Ворота Рэдвола закрыты, но кто-то нас поджидает снаружи.",
                    textEn = "Redwall's gates are shut, yet someone is waiting for us outside."
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Видимо, демоны уже шепнули местным, будто северянки идут грабить южную казну, а не они.",
                    textEn = "Seems the demons already whispered to the locals that northerners are coming to rob the southern treasury instead of them."
                ),
                StoryLine(
                    speakerId = "brunhilde",
                    speakerNameRu = "Брунгильда",
                    speakerNameEn = "Brunhilde",
                    side = SpeakerSide.LEFT,
                    textRu = "Злодейство! Мы должны забрать амулет первыми!",
                    textEn = "Pure villainy! We have to claim that amulet first!"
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
            titleEn = "1-5 At Redwall's Gates — Path to the Treasury",
            backgroundRes = R.drawable.bg_alisa,
            lines = listOf(
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Ура, путь в город открыт! И куда нам теперь, Моргана?",
                    textEn = "Hooray, the way into the city is open! Where do we go now, Morgana?"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.RIGHT,
                    textRu = "Прямиком во дворец. В его самое сердце.",
                    textEn = "Straight to the palace. Right into its very heart."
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
                    side = SpeakerSide.RIGHT,
                    isBossSpeaker = true,
                    textRu = "Ни шагу дальше, демоны! Южане так просто не сдаются!",
                    textEn = "Not one step further, demons! Southerners don't surrender that easily!"
                ),
                StoryLine(
                    speakerId = "witch",
                    speakerNameRu = "Моргана",
                    speakerNameEn = "Morgana",
                    side = SpeakerSide.LEFT,
                    textRu = "Алиса, опомнись! Мы пришли не грабить сокровищницу, а сберечь амулет от сил зла!",
                    textEn = "Alice, come to your senses! We didn't come to rob the treasury — we came to safeguard the amulet from evil!"
                ),
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    side = SpeakerSide.RIGHT,
                    isBossSpeaker = true,
                    textRu = "Хватит речей! Голоса шептали мне, что самозванки прикроются сказками о демонах. Докажите свою честь в бою!",
                    textEn = "Enough talk! Whispers warned me impostors would hide behind tales of demons. Prove your honor in battle!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Все слышали? Она сама напросилась на взбучку!",
                    textEn = "Everyone heard that? She practically asked for a thrashing!"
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
                    side = SpeakerSide.RIGHT,
                    expressionLevel = 8,
                    textRu = "Я вижу, что вы настоящие... Будто пелена с глаз сошла. Моргана, извини меня. Берите амулет, он ваш.",
                    textEn = "I see now that you're real... It's like a veil lifted from my eyes. Morgana, forgive me. Take the amulet — it's yours."
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Красивая подвеска. А сколько силы в ней!",
                    textEn = "What a beautiful pendant. And feel how much power is inside it!"
                ),
                StoryLine(
                    speakerId = "olga",
                    speakerNameRu = "Ольга",
                    speakerNameEn = "Olga",
                    side = SpeakerSide.LEFT,
                    textRu = "Алиса, присоединяйся к нам.",
                    textEn = "Alice, join our squad."
                ),
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    side = SpeakerSide.RIGHT,
                    expressionLevel = 8,
                    textRu = "У меня нет выбора. Король вряд ли помилует меня после того, как у него забрали амулет.",
                    textEn = "I don't have much choice. The king is unlikely to pardon me after losing the amulet from his treasury."
                ),
                StoryLine(
                    speakerId = "alisa",
                    speakerNameRu = "Алиса",
                    speakerNameEn = "Alice",
                    side = SpeakerSide.RIGHT,
                    expressionLevel = 8,
                    textRu = "На востоке у королевы Власты тоже есть амулет.",
                    textEn = "In the East, Queen Vlasta holds another amulet."
                ),
                StoryLine(
                    speakerId = "iva",
                    speakerNameRu = "Ива",
                    speakerNameEn = "Iva",
                    side = SpeakerSide.RIGHT,
                    textRu = "Ребята, я вижу, что вы справились без меня. Но я с вами!",
                    textEn = "Everyone, I see you managed without me — but I'm with you now!"
                ),
                StoryLine(
                    speakerId = "berta",
                    speakerNameRu = "Берта",
                    speakerNameEn = "Berta",
                    side = SpeakerSide.LEFT,
                    textRu = "Вместе будет веселее. Вперёд!",
                    textEn = "It'll be much more fun together. Onward!"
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

    fun getBossMidBattleExchange(campaignStageId: Int?, bossCard: BattleCard): List<HeroBattleQuote> {
        val isEn = GameLocaleState.isEnglish
        val bossFace = resolveHeroFaceDrawableRes(bossCard.portraitHeroId, bossCard.imageRes, bossCard.level)
        return when (campaignStageId) {
            106 -> listOf(
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) "No! I won't surrender that easily!" else "Нет! Я так просто не сдамся!",
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                ),
                HeroBattleQuote(
                    heroId = "witch",
                    heroName = if (isEn) "Morgana" else "Моргана",
                    heroLevel = 1,
                    imageRes = resolveHeroFaceDrawableRes("witch", R.drawable.hero_witch_face, 1),
                    text = if (isEn) "Alice, we are not your enemies!" else "Алиса, мы тебе не враги!",
                    context = QuoteContext.BATTLE_START,
                    isBossLine = false
                ),
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) "Not a chance. I always fight to the very end!" else "Ну уж нет. Я всегда иду до конца!",
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                )
            )
            206 -> listOf(
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) {
                        "How dare you trample my crimson roses?! Guards — off with their heads!"
                    } else {
                        "Как вы смеете мять мои алые розы?! Стража — голову с плеч!"
                    },
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                )
            )
            306 -> listOf(
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) {
                        "Feel the true chill of the North!"
                    } else {
                        "Почувствуйте настоящую стужу Севера!"
                    },
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                )
            )
            406 -> listOf(
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) {
                        "Impressive, mortals! Let's see how long you last!"
                    } else {
                        "Впечатляет, смертные! Посмотрим, надолго ли вас хватит!"
                    },
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                )
            )
            else -> listOf(
                HeroBattleQuote(
                    heroId = bossCard.portraitHeroId,
                    heroName = bossCard.localizedName(),
                    heroLevel = bossCard.level,
                    imageRes = bossFace,
                    text = if (isEn) {
                        "Not bad, ${bossCard.localizedName()} won't surrender without a fierce final stand!"
                    } else {
                        "Неплохо! Но так просто этот рубеж я не отдам!"
                    },
                    context = QuoteContext.BATTLE_START,
                    isBossLine = true
                )
            )
        }
    }

    fun getBossMidBattleLine(campaignStageId: Int?, bossCard: BattleCard): String {
        return getBossMidBattleExchange(campaignStageId, bossCard).firstOrNull()?.text ?: ""
    }
}
