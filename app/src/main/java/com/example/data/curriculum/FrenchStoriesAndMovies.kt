package com.example.data.curriculum

import com.example.data.model.ContentDifficulty
import com.example.data.model.DailyChallengeSpec
import com.example.data.model.FrenchMovie
import com.example.data.model.FrenchStory
import com.example.data.model.StoryParagraph

object FrenchContentLibrary {

    val dailyChallenges: List<DailyChallengeSpec> = listOf(
        DailyChallengeSpec(
            id = "daily_words_5",
            titleAr = "مراجعة 5 كلمات",
            subtitleAr = "احفظ أو راجع 5 كلمات في البطاقات الذكية اليوم",
            emoji = "🃏",
            targetCount = 5L,
            bonusXp = 25L
        ),
        DailyChallengeSpec(
            id = "daily_lesson_1",
            titleAr = "إكمال درس أو قصة",
            subtitleAr = "أنهِ مراجعة وحدة قصيرة أو اقرأ قصة فرنسية واحدة",
            emoji = "📖",
            targetCount = 1L,
            bonusXp = 30L
        ),
        DailyChallengeSpec(
            id = "daily_game_1",
            titleAr = "تحدي اللعبة المؤقتة",
            subtitleAr = "العب جولة في لعبة المفردات المؤقتة أو الاختبار السريع",
            emoji = "⏱️",
            targetCount = 1L,
            bonusXp = 25L
        )
    )

    val visualVocabCycles: List<List<Triple<String, String, String>>> = listOf(
        // Cycle 0
        listOf(
            Triple("Un café", "قهوة", "☕"),
            Triple("Un croissant", "كرواسون", "🥐"),
            Triple("De l'eau", "ماء", "💧"),
            Triple("La gare", "محطة القطار", "🚆"),
            Triple("L'aéroport", "المطار", "✈️"),
            Triple("L'hôtel", "الفندق", "🏨"),
            Triple("La maison", "المنزل", "🏡"),
            Triple("Le passeport", "جواز السفر", "🛂"),
            Triple("Rouge", "أحمر", "🍎"),
            Triple("Bleu", "أزرق", "🌊"),
            Triple("Vert", "أخضر", "🌿"),
            Triple("Jaune", "أصفر", "🌻"),
            Triple("Il fait beau", "الطقس جميل", "☀️"),
            Triple("Il pleut", "إنها تمطر", "🌧️"),
            Triple("Bonne nuit", "تصبح على خير", "🌙"),
            Triple("Un billet", "تذكرة سفر", "🎫")
        ),
        // Cycle 1
        listOf(
            Triple("Du pain frais", "خبز طازج", "🥖"),
            Triple("Le fromage", "الجبن", "🧀"),
            Triple("Une glace", "آيس كريم", "🍨"),
            Triple("Un gâteau", "كعكة", "🍰"),
            Triple("Le métro", "قطار المترو", "🚇"),
            Triple("Un taxi", "سيارة أجرة", "🚕"),
            Triple("Ma valise", "حقيبة السفر", "🧳"),
            Triple("La carte", "الخريطة", "🗺️"),
            Triple("Orange", "برتقالي", "🍊"),
            Triple("Rose", "وردي", "🌸"),
            Triple("Le jardin", "الحديقة", "🌳"),
            Triple("Le sourire", "الابتسامة", "😊"),
            Triple("Il fait froid", "الجو بارد", "❄️"),
            Triple("Il y a du soleil", "الجو مشمس", "🌞"),
            Triple("Joyeux anniversaire", "عيد ميلاد سعيد", "🎂"),
            Triple("Un livre", "كتاب", "📖")
        ),
        // Cycle 2
        listOf(
            Triple("Une pomme", "تفاحة", "🍏"),
            Triple("Une soupe", "حساء", "🍲"),
            Triple("Une salade", "سلطة", "🥗"),
            Triple("Une bouteille", "زجاجة ماء", "🧴"),
            Triple("L'avion", "الطائرة", "🛫"),
            Triple("À vélo", "بالدراجة", "🚲"),
            Triple("La clé", "المفتاح", "🔑"),
            Triple("La pharmacie", "الصيدلية", "🏥"),
            Triple("Le chat", "القط", "🐈"),
            Triple("Un cadeau", "هدية", "🎁"),
            Triple("Sous les étoiles", "تحت النجوم", "✨"),
            Triple("Il neige", "إنها تثلج", "☃️"),
            Triple("Il y a du vent", "الجو عاصف", "💨"),
            Triple("L'automne", "فصل الخريف", "🍂"),
            Triple("Félicitations !", "تهانينا!", "🎉"),
            Triple("La musique", "الموسيقى", "🎵")
        )
    )

    val visualVocabCards: List<Triple<String, String, String>> = visualVocabCycles.flatten()

    fun getVisualVocabCards(cycleIndex: Long = RotationScheduler.currentCycleIndex()): List<Triple<String, String, String>> {
        val idx = ((cycleIndex % visualVocabCycles.size) + visualVocabCycles.size).toInt() % visualVocabCycles.size
        return visualVocabCycles[idx]
    }

    // Real French stories ordered strictly: EASY -> MEDIUM -> HARD
    val stories: List<FrenchStory> = listOf(
        FrenchStory(
            id = "story_boulangerie",
            titleFr = "Un matin à la boulangerie",
            titleAr = "صباح في المخبز الباريسي",
            authorOrSource = "قصة واقعية من الحياة اليومية في باريس",
            difficulty = ContentDifficulty.EASY,
            readTimeMinutes = 2,
            coverEmoji = "🥖",
            summaryAr = "تذهب لينا إلى المخبز الفرنسي صباحاً لشراء الخبز الطازج والكرواسون، وتتعلم أدب الحوار اليومي في باريس.",
            keyVocabulary = listOf(
                "la boulangerie" to "المخبز",
                "une baguette" to "خبز فرنسي طويل",
                "tout chaud" to "ساخن وطازج",
                "bonne journée" to "يوم سعيد"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "Il est huit heures du matin à Paris. Le soleil brille dans le ciel bleu.",
                    arabic = "الساعة الثامنة صباحاً في باريس. الشمس تشرق في السماء الزرقاء."
                ),
                StoryParagraph(
                    french = "Lina entre dans une petite boulangerie au coin de la rue. Ça sent bon le pain chaud !",
                    arabic = "تدخل لينا إلى مخبز صغير عند زاوية الشارع. الرائحة زكية تفوح بالخبز الساخن!"
                ),
                StoryParagraph(
                    french = "« Bonjour madame ! Je voudrais une baguette et deux croissants, s'il vous plaît. »",
                    arabic = "«صباح الخير سيدتي! أريد خبزة باغيت وقطعتي كرواسون، من فضلك.»"
                ),
                StoryParagraph(
                    french = "La boulangère sourit : « Voilà, ils sont tout chauds ! Ça fait trois euros cinquante. Merci et bonne journée ! »",
                    arabic = "تبتسم الخبازة: «تفضلي، إنها طازجة وساخنة! الحساب ثلاثة يورو وخمسون سنتاً. شكراً ويوم سعيد!»"
                )
            )
        ),
        FrenchStory(
            id = "story_corbeau_renard",
            titleFr = "Le Corbeau et le Renard",
            titleAr = "الغراب والثعلب",
            authorOrSource = "جان دو لا فونتين (Jean de La Fontaine - 1668)",
            difficulty = ContentDifficulty.EASY,
            readTimeMinutes = 2,
            coverEmoji = "🦊",
            summaryAr = "واحدة من أشهر حكايات الأدب الفرنسي الكلاسيكي بنسخة واضحة ومبسطة عن الغرور والذكاء.",
            keyVocabulary = listOf(
                "un corbeau" to "غراب",
                "un fromage" to "قطعة جبن",
                "le renard" to "الثعلب",
                "chanter" to "يُغنّي"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "Maître Corbeau est assis sur un grand arbre. Dans son bec, il tient un délicieux fromage.",
                    arabic = "السيد غراب جالس على شجرة كبيرة. وفي منقاره، يمسك بقطعة جبن لذيذة."
                ),
                StoryParagraph(
                    french = "Maître Renard passe sous l'arbre. Il sent le fromage et veut le manger.",
                    arabic = "يمر السيد ثعلب تحت الشجرة. يشم رائحة الجبن ويريد أن يأكله."
                ),
                StoryParagraph(
                    french = "Le renard dit doucement : « Bonjour, Monsieur le Corbeau ! Comme vous êtes beau ! Si votre voix est aussi belle que vos plumes, vous êtes le roi de la forêt ! »",
                    arabic = "يقول الثعلب بلطف: «مرحباً يا سيد غراب! كم أنت جميل! إذا كان صوتك بجمال ريشك، فأنت ملك الغابة!»"
                ),
                StoryParagraph(
                    french = "Le corbeau est très fier. Il ouvre son grand bec pour chanter... et le fromage tombe par terre ! Le renard l'attrape et dit : « Apprenez que tout flatteur vit aux dépens de celui qui l'écoute. »",
                    arabic = "يشعر الغراب بفخر شديد. يفتح منقاره الكبير ليغني... فتسقط قطعة الجبن على الأرض! يلتقطها الثعلب ويقول: «تعلّم أن كل متملّق يعيش على حساب من يستمع إليه.»"
                )
            )
        ),
        FrenchStory(
            id = "story_petit_prince",
            titleFr = "Le Petit Prince — Le Renard et le Secret",
            titleAr = "الأمير الصغير — سرّ الثعلب",
            authorOrSource = "أنطوان دو سانت إكزوبيري (Antoine de Saint-Exupéry - 1943)",
            difficulty = ContentDifficulty.MEDIUM,
            readTimeMinutes = 3,
            coverEmoji = "🌹",
            summaryAr = "مقطع حقيقي خالد من رواية «الأمير الصغير» الأكثر ترجمة وقراءة في تاريخ الأدب الفرنسي.",
            keyVocabulary = listOf(
                "apprivoiser" to "يروّض / يبني صداقة",
                "le cœur" to "القلب",
                "l'essentiel" to "الجوهر / الأساس",
                "responsable" to "مسؤول"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "« Adieu, dit le renard. Voici mon secret. Il est très simple : on ne voit bien qu'avec le cœur. L'essentiel est invisible pour les yeux. »",
                    arabic = "«وداعاً، قال الثعلب. ها هو سرّي. إنه بسيط جداً: لا نرى جيداً إلا بالقلب. الجوهر خفيّ عن العيون.»"
                ),
                StoryParagraph(
                    french = "« L'essentiel est invisible pour les yeux », répéta le petit prince, afin de se souvenir.",
                    arabic = "ردّد الأمير الصغير: «الجوهر خفيّ عن العيون»، لكي يتذكّر."
                ),
                StoryParagraph(
                    french = "« C'est le temps que tu as perdu pour ta rose qui fait ta rose si importante. Les hommes ont oublié cette vérité, dit le renard. Mais tu ne dois pas l'oublier. Tu deviens responsable pour toujours de ce que tu as apprivoisé. »",
                    arabic = "«إن الوقت الذي بذلته من أجل وردتك هو ما يجعلها بهذه الأهمية. لقد نسي الناس هذه الحقيقة، قال الثعلب. لكن عليك ألا تنساها: فأنت تصبح مسؤولاً إلى الأبد عمّا تروّضه وتصادقه.»"
                )
            )
        ),
        FrenchStory(
            id = "story_chaperon_rouge",
            titleFr = "Le Petit Chaperon Rouge",
            titleAr = "ذات الرداء الأحمر",
            authorOrSource = "شارل بيرو (Charles Perrault - 1697)",
            difficulty = ContentDifficulty.MEDIUM,
            readTimeMinutes = 3,
            coverEmoji = "🧺",
            summaryAr = "الحكاية الفرنسية الأصلية كما دوّنها الكاتب الفرنسي شارل بيرو في القرن السابع عشر.",
            keyVocabulary = listOf(
                "un chaperon" to "قبعة / رداء للرأس",
                "la forêt" to "الغابة",
                "la grand-mère" to "الجدة",
                "une galette" to "فطيرة"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "Il était une fois une petite fille de village, la plus jolie qu'on eût su voir. Sa mère en était folle, et sa grand-mère plus folle encore. Cette bonne femme lui fit faire un petit chaperon rouge qui lui seyait si bien que partout on l'appelait le Petit Chaperon Rouge.",
                    arabic = "كان يا ما كان فتاة صغيرة في القرية، أجمل من وقعت عليه العين. كانت أمها تحبها حباً جماً، وجدتها أكثر حباً. صنعت لها الجدة رداءً أحمر صغيراً لاق بها كثيراً حتى صار الجميع يناديها «ذات الرداء الأحمر»."
                ),
                StoryParagraph(
                    french = "Un jour, sa mère lui dit : « Va voir comment se porte ta grand-mère, car on m'a dit qu'elle était malade ; porte-lui une galette et ce petit pot de beurre. »",
                    arabic = "ذات يوم قالت لها أمها: «اذهبي واطمئنّي على صحة جدتك، فقد قيل لي إنها مريضة؛ واحملي لها هذه الفطيرة وإناء الزبدة الصغير.»"
                ),
                StoryParagraph(
                    french = "En traversant le bois, elle rencontra compère le Loup, qui eut bien envie de la manger ; mais il n'osa pas, à cause de quelques bûcherons qui étaient dans la forêt.",
                    arabic = "وأثناء عبورها الغابة، التقت بالذئب الذي رغب بشدة في التهامها؛ لكنه لم يجرؤ بسبب وجود بعض الحطّابين في الغابة."
                )
            )
        ),
        FrenchStory(
            id = "story_la_parure",
            titleFr = "La Parure (extrait authentique)",
            titleAr = "العِقد — غي دو موباسان",
            authorOrSource = "غي دو موباسان (Guy de Maupassant - 1884)",
            difficulty = ContentDifficulty.HARD,
            readTimeMinutes = 4,
            coverEmoji = "💎",
            summaryAr = "مقتطف أصلي من رائعة القصة القصيرة الفرنسية «العِقد» بأسلوب أدبي متقن للمستوى المتقدم.",
            keyVocabulary = listOf(
                "la parure" to "العِقد / طقم الحُلي",
                "le bal" to "الحفل الراقص",
                "emprunter" to "يستعير",
                "bouleversée" to "مضطربة بشدة"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "C'était une de ces jolies et charmantes filles, nées, comme par une erreur du destin, dans une famille d'employés. Elle n'avait pas de dot, pas d'espérances, aucun moyen d'être connue, comprise, aimée.",
                    arabic = "كانت واحدة من أولئك الفتيات الجميلات الساحرات اللواتي وُلدن، وكأنه خطأ من القدر، في عائلة من صغار الموظفين. لم يكن لديها مهر، ولا آمال، ولا أي وسيلة لتُعرف أو تُفهم أو تُحب."
                ),
                StoryParagraph(
                    french = "Le jour de la fête approchait, et Mme Loisel semblait triste, inquiète, anxieuse. Sa toilette cependant était prête. Son mari lui dit un soir : « Qu'as-tu ? Voici trois jours que tu es toute drôle. »",
                    arabic = "اقترب يوم الحفل، وبدت السيدة لوازيل حزينة وقلقة ومتوترة، رغم أن ثوبها كان جاهزاً. قال لها زوجها ذات مساء: «ما بكِ؟ منذ ثلاثة أيام وأنتِ تبدين غريبة الأطوار.»"
                ),
                StoryParagraph(
                    french = "Elle répondit : « Cela m'ennuie de n'avoir pas un bijou, pas une pierre, rien à mettre sur moi. J'aurai l'air misère comme tout. » Il s'écria : « Que tu es bête ! Va trouver ton amie Mme Forestier et demande-lui de te prêter des bijoux. »",
                    arabic = "أجابت: «يزعجني ألا أملك جوهرة واحدة، ولا حجراً كريماً أرتديه. سأبدو فقيرة تماماً.» فصاح قائلاً: «ما أبسطكِ! اذهبي إلى صديقتك السيدة فورستييه واطلبي منها أن تعيركِ بعض الحلي.»"
                )
            )
        ),
        FrenchStory(
            id = "story_les_miserables",
            titleFr = "Les Misérables — Les Chandeliers",
            titleAr = "البؤساء — الشمعدانان الفضيان",
            authorOrSource = "فيكتور هوجو (Victor Hugo - 1862)",
            difficulty = ContentDifficulty.HARD,
            readTimeMinutes = 4,
            coverEmoji = "🕯️",
            summaryAr = "مشهد إنساني خالد من رواية «البؤساء» حين يغيّر الأسقف ميريل مصير جان فالجان بالرحمة.",
            keyVocabulary = listOf(
                "les chandeliers" to "الشمعدانان",
                "l'argenterie" to "الأواني الفضية",
                "la conscience" to "الضمير",
                "un homme de bien" to "رجل صالح"
            ),
            paragraphs = listOf(
                StoryParagraph(
                    french = "Jean Valjean était comme un homme qui va s'évanouir. L'évêque s'approcha de lui et lui dit à voix basse : « N'oubliez jamais que vous m'avez promis d'employer cet argent à devenir un honnête homme. »",
                    arabic = "كان جان فالجان كرجلٍ يوشك أن يُغشى عليه. اقترب منه الأسقف وقال له بصوت خافت: «لا تنسَ أبداً أنك وعدتني بأن تستخدم هذا المال لتصبح رجلاً شريفاً.»"
                ),
                StoryParagraph(
                    french = "Jean Valjean, qui n'avait aucun souvenir d'avoir rien promis, resta interdit. L'évêque continua avec solennité : « Jean Valjean, mon frère, vous n'appartenez plus au mal, mais au bien. »",
                    arabic = "بقي جان فالجان مذهولاً إذ لم يتذكر أنه وعد بشيء. وتابع الأسقف بوقار: «يا جان فالجان، يا أخي، لم تعد تنتمي إلى الشر بعد الآن، بل إلى الخير.»"
                ),
                StoryParagraph(
                    french = "« C'est votre âme que je vous achète ; je la retire aux pensées noires et à l'esprit de perdition, et je la donne à Dieu. »",
                    arabic = "«إنها روحك التي أشتريها لك؛ أنتزعها من الأفكار السوداء ومن روح الضياع، وأهبها لله.»"
                )
            )
        )
    )

    // Real acclaimed French cinema ordered strictly: EASY -> MEDIUM -> HARD
    val movies: List<FrenchMovie> = listOf(
        FrenchMovie(
            id = "movie_ballon_rouge",
            titleFr = "Le Ballon Rouge",
            titleAr = "البالون الأحمر",
            year = 1956,
            director = "Albert Lamorisse",
            genreAr = "دراما عائلية شاعرية",
            difficulty = ContentDifficulty.EASY,
            posterEmoji = "🎈",
            synopsisAr = "صبي باريسي صغير يعثر على بالون أحمر يبدو وكأنه يمتلك إرادة خاصة ويتبعه في أزقة باريس الساحرة.",
            whyThisLevelAr = "حواراته قصيرة وبسيطة جداً (34 دقيقة)، ما يجعله مثالياً للبدء بسماع الفرنسية دون إرهاق.",
            usefulQuotes = listOf(
                "Viens ici, ballon !" to "تعال إلى هنا أيها البالون!",
                "Il est à moi." to "إنه ملكي.",
                "Regarde là-haut !" to "انظر إلى الأعلى!"
            )
        ),
        FrenchMovie(
            id = "movie_kirikou",
            titleFr = "Kirikou et la Sorcière",
            titleAr = "كيريكو والساحرة",
            year = 1998,
            director = "Michel Ocelot",
            genreAr = "رسوم متحركة ومغامرة",
            difficulty = ContentDifficulty.EASY,
            posterEmoji = "🌍",
            synopsisAr = "طفل شجاع وذكي يُدعى كيريكو يحاول إنقاذ قريته من الساحرة كارابا عبر الحوار والذكاء لا القوة.",
            whyThisLevelAr = "مخارج الحروف فيه واضحة للغاية والجمل قصيرة ومباشرة للمبتدئين.",
            usefulQuotes = listOf(
                "Kirikou n'est pas grand, mais il est vaillant." to "كيريكو ليس كبيراً، لكنه شجاع.",
                "Pourquoi est-elle si méchante ?" to "لماذا هي شريرة جداً؟",
                "Je veux savoir !" to "أريد أن أعرف!"
            )
        ),
        FrenchMovie(
            id = "movie_ernest_celestine",
            titleFr = "Ernest et Célestine",
            titleAr = "إرنست وسيلستين",
            year = 2012,
            director = "Stéphane Aubier & Vincent Patar",
            genreAr = "رسوم متحركة دافئة",
            difficulty = ContentDifficulty.EASY,
            posterEmoji = "🐻",
            synopsisAr = "صداقة غير متوقعة بين دب فنان وفأرة صغيرة موهوبة في عالم لا يثق فيه الدببة بالفئران.",
            whyThisLevelAr = "يستخدم مفردات يومية لطيفة وإيقاع كلام هادئ مناسب تماماً لمستوى A2.",
            usefulQuotes = listOf(
                "Tu es mon meilleur ami." to "أنت أفضل صديق لي.",
                "J'ai très faim !" to "أنا جائع جداً!",
                "N'aie pas peur." to "لا تخف."
            )
        ),
        FrenchMovie(
            id = "movie_amelie",
            titleFr = "Le Fabuleux Destin d'Amélie Poulain",
            titleAr = "أملي",
            year = 2001,
            director = "Jean-Pierre Jeunet",
            genreAr = "كوميديا رومانسية باريسية",
            difficulty = ContentDifficulty.MEDIUM,
            posterEmoji = "☕",
            synopsisAr = "نادلة خجولة في حي مونمارتر الباريسي تقرر تحسين حياة من حولها سراً بمواقف ذكية ومبهجة.",
            whyThisLevelAr = "غني بمفردات المقاهي والشارع الباريسي، والسرد الصوتي فيه واضح ومنظم.",
            usefulQuotes = listOf(
                "Sans vous, les émotions d'aujourd'hui ne seraient que la peau morte des émotions d'autrefois." to "من دونك، مشاعر اليوم لن تكون سوى قشرة باهتة لمشاعر الأمس.",
                "C'est le destin !" to "إنه القدر!",
                "Bonne chance !" to "حظاً سعيداً!"
            )
        ),
        FrenchMovie(
            id = "movie_choristes",
            titleFr = "Les Choristes",
            titleAr = "الجوقة",
            year = 2004,
            director = "Christophe Barratier",
            genreAr = "دراما موسيقية مؤثرة",
            difficulty = ContentDifficulty.MEDIUM,
            posterEmoji = "🎼",
            synopsisAr = "معلم موسيقى يصل إلى مدرسة داخلية صارمة في فرنسا عام 1949 ويغيّر حياة الطلاب عبر الغناء.",
            whyThisLevelAr = "لغة فرنسية نقية وواضحة تدور حول المدرسة والصداقة والفن، ممتازة لمستوى B1.",
            usefulQuotes = listOf(
                "Ne jamais dire jamais." to "لا تقل مستحيلاً أبداً.",
                "Tout le monde peut chanter." to "الجميع يستطيع الغناء.",
                "Regarde vers l'avenir." to "انظر نحو المستقبل."
            )
        ),
        FrenchMovie(
            id = "movie_intouchables",
            titleFr = "Intouchables",
            titleAr = "المنبوذون (أصدقاء لا يُمسّون)",
            year = 2011,
            director = "Olivier Nakache & Éric Toledano",
            genreAr = "كوميديا ودراما حقيقية",
            difficulty = ContentDifficulty.MEDIUM,
            posterEmoji = "🤝",
            synopsisAr = "قصة حقيقية عن الصداقة العميقة بين أرستقراطي باريسي ومساعده الشاب المليء بالحيوية والفكاهة.",
            whyThisLevelAr = "يعلمك الفرنسية المحكية المعاصرة والفروق بين الأسلوب الرسمي والودي.",
            usefulQuotes = listOf(
                "Pas de bras, pas de chocolat !" to "بلا ذراعين، لا شوكولاتة! (مثل فكاهي فرنسي)",
                "C'est ça la vraie vie." to "هذه هي الحياة الحقيقية.",
                "On fait une bonne équipe." to "نحن نشكّل فريقاً رائعاً."
            )
        ),
        FrenchMovie(
            id = "movie_400_coups",
            titleFr = "Les Quatre Cents Coups",
            titleAr = "الضربات الـ 400",
            year = 1959,
            director = "François Truffaut",
            genreAr = "كلاسيكية الموجة الجديدة",
            difficulty = ContentDifficulty.HARD,
            posterEmoji = "🎬",
            synopsisAr = "تحفة السينما الفرنسية التي تروي رحلة مراهق باريسي يبحث عن الحرية وسط أسرة ومجتمع لا يفهمه.",
            whyThisLevelAr = "حوارات طبيعية وسريعة من الشارع الباريسي في الخمسينيات وتعابير اصطلاحية أصيلة.",
            usefulQuotes = listOf(
                "Faire les quatre cents coups." to "يرتكب كل الحماقات والمغامرات.",
                "Je veux voir la mer." to "أريد أن أرى البحر.",
                "Ce n'est pas ma faute." to "هذا ليس خطئي."
            )
        ),
        FrenchMovie(
            id = "movie_la_haine",
            titleFr = "La Haine",
            titleAr = "الكراهية",
            year = 1995,
            director = "Mathieu Kassovitz",
            genreAr = "دراما اجتماعية",
            difficulty = ContentDifficulty.HARD,
            posterEmoji = "🏙️",
            synopsisAr = "24 ساعة في حياة ثلاثة أصدقاء في ضواحي باريس بأسلوب تصويري حاد وحوارات واقعية سريعة.",
            whyThisLevelAr = "يحتوي على لغة شبابية سريعة جداً ومفردات عامية (Argot / Verlan) لتحدي المتقدمين.",
            usefulQuotes = listOf(
                "Jusqu'ici tout va bien." to "حتى الآن كل شيء يسير على ما يرام.",
                "L'important ce n'est pas la chute, c'est l'atterrissage." to "المهم ليس السقوط، بل الهبوط.",
                "Calme-toi, tranquille." to "اهدأ، على مهلك."
            )
        ),
        FrenchMovie(
            id = "movie_anatomie",
            titleFr = "Anatomie d'une chute",
            titleAr = "تشريح سقطة",
            year = 2023,
            director = "Justine Triet",
            genreAr = "غموض ودراما قضائية",
            difficulty = ContentDifficulty.HARD,
            posterEmoji = "⚖️",
            synopsisAr = "كاتبة تُحاكم في جبال الألب الفرنسية وسط تحقيق معقد يكشف أسرار العلاقة واللغة والحقيقة.",
            whyThisLevelAr = "حوارات عميقة ومكثفة ومصطلحات نفسية وقانونية متقدمة لمستوى C1.",
            usefulQuotes = listOf(
                "La vérité est plus complexe." to "الحقيقة أكثر تعقيداً.",
                "Ce sont des faits, pas des suppositions." to "هذه وقائع، وليست افتراضات.",
                "Expliquez votre point de vue." to "اشرح وجهة نظرك."
            )
        )
    )

    fun getSpotlightQuote(cycleIndex: Long = RotationScheduler.currentCycleIndex()): Triple<String, String, String> {
        val allQuotes = movies.flatMap { movie ->
            movie.usefulQuotes.map { (fr, ar) ->
                Triple(fr, ar, "${movie.posterEmoji} ${movie.titleAr}")
            }
        }
        val idx = ((cycleIndex % allQuotes.size) + allQuotes.size).toInt() % allQuotes.size
        return allQuotes[idx]
    }
}
