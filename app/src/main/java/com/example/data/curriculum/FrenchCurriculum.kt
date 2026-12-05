package com.example.data.curriculum

import androidx.compose.ui.graphics.Color
import com.example.data.model.BadgeInfo
import com.example.data.model.LessonUnit
import com.example.data.model.UserProgress
import com.example.data.model.VocabWord

object FrenchCurriculum {

    val units: List<LessonUnit> = listOf(
        LessonUnit(
            id = "greetings",
            titleAr = "التحيات والتعارف",
            titleFr = "Les Salutations",
            subtitleAr = "ابدأ محادثاتك الأولى بثقة ولباقة",
            emojiIcon = "👋",
            accentColor = Color(0xFF1940A5),
            words = listOf(
                VocabWord(
                    id = "w_bonjour",
                    unitId = "greetings",
                    french = "Bonjour !",
                    arabicMeaning = "صباح الخير / مرحباً",
                    arabicPhonetic = "بونجور",
                    latinPhonetic = "bohn-zhoor",
                    exampleFr = "Bonjour, comment allez-vous ?",
                    exampleAr = "مرحباً، كيف حالك؟",
                    tipAr = "تُستخدم طوال النهار وحتى غروب الشمس للتحية المهذبة."
                ),
                VocabWord(
                    id = "w_bonsoir",
                    unitId = "greetings",
                    french = "Bonsoir !",
                    arabicMeaning = "مساء الخير",
                    arabicPhonetic = "بونسوار",
                    latinPhonetic = "bohn-swar",
                    exampleFr = "Bonsoir tout le monde !",
                    exampleAr = "مساء الخير جميعاً!",
                    tipAr = "تُستخدم بعد الساعة السادسة مساءً بدلاً من Bonjour."
                ),
                VocabWord(
                    id = "w_salut",
                    unitId = "greetings",
                    french = "Salut !",
                    arabicMeaning = "أهلاً (للاصدقاء)",
                    arabicPhonetic = "سالو",
                    latinPhonetic = "sah-loo",
                    exampleFr = "Salut mon ami !",
                    exampleAr = "أهلاً يا صديقي!",
                    tipAr = "تحية ودية غير رسمية، وتصلح أيضاً للوداع بين الأصدقاء."
                ),
                VocabWord(
                    id = "w_cava",
                    unitId = "greetings",
                    french = "Ça va ?",
                    arabicMeaning = "كيف الحال؟",
                    arabicPhonetic = "سا فا؟",
                    latinPhonetic = "sah vah?",
                    exampleFr = "Ça va bien, merci !",
                    exampleAr = "أنا بخير، شكراً!",
                    tipAr = "للسؤال والإجابة معاً: اسأل بنبرة مرتفعة وأجب بنبرة هادئة: Ça va."
                ),
                VocabWord(
                    id = "w_jemappelle",
                    unitId = "greetings",
                    french = "Je m'appelle...",
                    arabicMeaning = "اسمي هو...",
                    arabicPhonetic = "جو مابيل...",
                    latinPhonetic = "zhuh mah-pel",
                    exampleFr = "Je m'appelle Amira.",
                    exampleAr = "اسمي أميرة.",
                    tipAr = "أهم عبارة لتقديم نفسك في أي موقف أو تعارف جديد."
                ),
                VocabWord(
                    id = "w_enchante",
                    unitId = "greetings",
                    french = "Enchanté !",
                    arabicMeaning = "تشرفت بمعرفتك",
                    arabicPhonetic = "أونشانتيه",
                    latinPhonetic = "ohn-shahn-tay",
                    exampleFr = "Enchanté de vous rencontrer.",
                    exampleAr = "تشرفت بلقائك.",
                    tipAr = "تُضاف حرف e في النهاية عند الكتابة إذا كانت المتحدثة أنثى: Enchantée."
                ),
                VocabWord(
                    id = "w_merci",
                    unitId = "greetings",
                    french = "Merci beaucoup",
                    arabicMeaning = "شكراً جزيلاً",
                    arabicPhonetic = "ميرسي بوكو",
                    latinPhonetic = "mehr-see boh-koo",
                    exampleFr = "Merci beaucoup pour votre aide.",
                    exampleAr = "شكراً جزيلاً على مساعدتك.",
                    tipAr = "حرف p في نهاية beaucoup صامت ولا يُنطق."
                ),
                VocabWord(
                    id = "w_svp",
                    unitId = "greetings",
                    french = "S'il vous plaît",
                    arabicMeaning = "من فضلك",
                    arabicPhonetic = "سيل فو بليه",
                    latinPhonetic = "seel voo pleh",
                    exampleFr = "Une table pour deux, s'il vous plaît.",
                    exampleAr = "طاولة لشخصين، من فضلك.",
                    tipAr = "مع الأصدقاء المقربين يمكن قول: S'il te plaît."
                ),
                VocabWord(
                    id = "w_aurevoir",
                    unitId = "greetings",
                    french = "Au revoir",
                    arabicMeaning = "إلى اللقاء",
                    arabicPhonetic = "أو روفوار",
                    latinPhonetic = "oh ruh-vwar",
                    exampleFr = "Au revoir et bonne journée !",
                    exampleAr = "إلى اللقاء ويوم سعيد!",
                    tipAr = "حرفا au معاً يُنطقان مثل صوت (أو) الطويل."
                ),
                VocabWord(
                    id = "w_pardon",
                    unitId = "greetings",
                    french = "Excusez-moi",
                    arabicMeaning = "عذراً / لو سمحت",
                    arabicPhonetic = "إكسكوزيه موا",
                    latinPhonetic = "ek-skew-zay mwah",
                    exampleFr = "Excusez-moi, où est le métro ?",
                    exampleAr = "لو سمحت، أين محطة المترو؟",
                    tipAr = "ممتازة للفت انتباه شخص في الشارع أو الاعتذار بلباقة."
                )
            )
        ),
        LessonUnit(
            id = "numbers_colors",
            titleAr = "الأرقام والألوان",
            titleFr = "Nombres & Couleurs",
            subtitleAr = "عدّ الأشياء وصف الألوان من حولك",
            emojiIcon = "🎨",
            accentColor = Color(0xFFE04F5F),
            words = listOf(
                VocabWord(
                    id = "w_un",
                    unitId = "numbers_colors",
                    french = "Un",
                    arabicMeaning = "واحد (1)",
                    arabicPhonetic = "آن",
                    latinPhonetic = "uhn",
                    exampleFr = "Un billet de train.",
                    exampleAr = "تذكرة قطار واحدة.",
                    tipAr = "يُستخدم أيضاً كأداة نكرة للمذكر، مثل un livre (كتاب)."
                ),
                VocabWord(
                    id = "w_deux",
                    unitId = "numbers_colors",
                    french = "Deux",
                    arabicMeaning = "اثنان (2)",
                    arabicPhonetic = "دو",
                    latinPhonetic = "duh",
                    exampleFr = "Deux croissants chauds.",
                    exampleAr = "قطعتا كرواسون ساخنتان.",
                    tipAr = "حرف x في النهاية صامت إلا عند وصله بكلمة تبدأ بحرف متحرك."
                ),
                VocabWord(
                    id = "w_trois",
                    unitId = "numbers_colors",
                    french = "Trois",
                    arabicMeaning = "ثلاثة (3)",
                    arabicPhonetic = "تروا",
                    latinPhonetic = "trwah",
                    exampleFr = "Il est trois heures.",
                    exampleAr = "الساعة الثالثة.",
                    tipAr = "حرف s في النهاية صامت."
                ),
                VocabWord(
                    id = "w_quatre",
                    unitId = "numbers_colors",
                    french = "Quatre",
                    arabicMeaning = "أربعة (4)",
                    arabicPhonetic = "كاتر",
                    latinPhonetic = "kat-ruh",
                    exampleFr = "Nous sommes quatre.",
                    exampleAr = "نحن أربعة أشخاص.",
                    tipAr = "المقطع qu يُنطق دائماً كحرف (ك) بدون نطق الواو."
                ),
                VocabWord(
                    id = "w_cinq",
                    unitId = "numbers_colors",
                    french = "Cinq",
                    arabicMeaning = "خمسة (5)",
                    arabicPhonetic = "سانك",
                    latinPhonetic = "sank",
                    exampleFr = "Dans cinq minutes.",
                    exampleAr = "خلال خمس دقائق.",
                    tipAr = "حرف c قبل i يُنطق (س)، بينما q في النهاية تُنطق (ك)."
                ),
                VocabWord(
                    id = "w_rouge",
                    unitId = "numbers_colors",
                    french = "Rouge",
                    arabicMeaning = "أحمر",
                    arabicPhonetic = "روج",
                    latinPhonetic = "roozh",
                    exampleFr = "Une pomme rouge.",
                    exampleAr = "تفاحة حمراء.",
                    tipAr = "شكل كلمة rouge لا يتغير بين المذكر والمؤنث."
                ),
                VocabWord(
                    id = "w_bleu",
                    unitId = "numbers_colors",
                    french = "Bleu",
                    arabicMeaning = "أزرق",
                    arabicPhonetic = "بلو",
                    latinPhonetic = "bluh",
                    exampleFr = "Le ciel est bleu.",
                    exampleAr = "السماء زرقاء.",
                    tipAr = "الصفة في الفرنسية تأتي غالباً بعد الاسم الموصوف."
                ),
                VocabWord(
                    id = "w_vert",
                    unitId = "numbers_colors",
                    french = "Vert",
                    arabicMeaning = "أخضر",
                    arabicPhonetic = "فير",
                    latinPhonetic = "vehr",
                    exampleFr = "Un thé vert, merci.",
                    exampleAr = "شاي أخضر، شكراً.",
                    tipAr = "في المؤنث تصبح verte ويُنطق حرف t في النهاية."
                ),
                VocabWord(
                    id = "w_jaune",
                    unitId = "numbers_colors",
                    french = "Jaune",
                    arabicMeaning = "أصفر",
                    arabicPhonetic = "جون",
                    latinPhonetic = "zhohn",
                    exampleFr = "Un taxi jaune.",
                    exampleAr = "سيارة أجرة صفراء.",
                    tipAr = "المقطع au يُنطق دائماً مثل (أو)."
                ),
                VocabWord(
                    id = "w_blanc",
                    unitId = "numbers_colors",
                    french = "Blanc",
                    arabicMeaning = "أبيض",
                    arabicPhonetic = "بلان",
                    latinPhonetic = "blahn",
                    exampleFr = "Un nuage blanc.",
                    exampleAr = "سحابة بيضاء.",
                    tipAr = "حرف c في نهاية blanc صامت، والمؤنث منه هو blanche."
                )
            )
        ),
        LessonUnit(
            id = "cafe",
            titleAr = "في المقهى والمطعم",
            titleFr = "Au Café",
            subtitleAr = "اطلب قهوتك وكرواسونك كالباريسيين",
            emojiIcon = "🥐",
            accentColor = Color(0xFFD97706),
            words = listOf(
                VocabWord(
                    id = "w_cafe",
                    unitId = "cafe",
                    french = "Un café, s'il vous plaît",
                    arabicMeaning = "قهوة، من فضلك",
                    arabicPhonetic = "آن كافيه، سيل فو بليه",
                    latinPhonetic = "uhn kah-fay, seel voo pleh",
                    exampleFr = "Je voudrais un café au lait.",
                    exampleAr = "أود قهوة بالحليب.",
                    tipAr = "في فرنسا، كلمة un café تعني غالباً إسبريسو مركز."
                ),
                VocabWord(
                    id = "w_croissant",
                    unitId = "cafe",
                    french = "Un croissant",
                    arabicMeaning = "كرواسون",
                    arabicPhonetic = "آن كرواسون",
                    latinPhonetic = "uhn krwah-sahn",
                    exampleFr = "Un croissant tout chaud !",
                    exampleAr = "كرواسون طازج وساخن!",
                    tipAr = "المخبز الفرنسي التقليدي يُسمى La boulangerie."
                ),
                VocabWord(
                    id = "w_eau",
                    unitId = "cafe",
                    french = "De l'eau",
                    arabicMeaning = "ماء",
                    arabicPhonetic = "دو لو",
                    latinPhonetic = "duh loh",
                    exampleFr = "Une carafe d'eau, s'il vous plaît.",
                    exampleAr = "إبريق ماء، من فضلك.",
                    tipAr = "الأحرف الثلاثة eau تُنطق ببساطة كصوت واحد: (أو)!"
                ),
                VocabWord(
                    id = "w_menu",
                    unitId = "cafe",
                    french = "La carte, s'il vous plaît",
                    arabicMeaning = "قائمة الطعام من فضلك",
                    arabicPhonetic = "لا كارت، سيل فو بليه",
                    latinPhonetic = "lah kart, seel voo pleh",
                    exampleFr = "Puis-je voir la carte ?",
                    exampleAr = "هل يمكنني رؤية القائمة؟",
                    tipAr = "كلمة La carte تعني القائمة الكاملة، بينما Le menu يعني وجبة محددة."
                ),
                VocabWord(
                    id = "w_delicieux",
                    unitId = "cafe",
                    french = "C'est délicieux !",
                    arabicMeaning = "إنه لذيذ جداً!",
                    arabicPhonetic = "سيه ديليسيو",
                    latinPhonetic = "seh day-lee-syuh",
                    exampleFr = "Ce gâteau est délicieux.",
                    exampleAr = "هذه الكعكة لذيذة.",
                    tipAr = "عبارة رائعة لمجاملة الشيف أو النادل بعد الأكل."
                ),
                VocabWord(
                    id = "w_addition",
                    unitId = "cafe",
                    french = "L'addition, s'il vous plaît",
                    arabicMeaning = "الحساب (الفاتورة) من فضلك",
                    arabicPhonetic = "لاديسيون، سيل فو بليه",
                    latinPhonetic = "lah-dee-syohn, seel voo pleh",
                    exampleFr = "Nous voudrions l'addition.",
                    exampleAr = "نريد الفاتورة.",
                    tipAr = "الخدمة غالباً مشمولة في الفاتورة في المطاعم الفرنسية."
                ),
                VocabWord(
                    id = "w_faim",
                    unitId = "cafe",
                    french = "J'ai faim",
                    arabicMeaning = "أنا جائع",
                    arabicPhonetic = "جيه فان",
                    latinPhonetic = "zhay fan",
                    exampleFr = "J'ai faim, allons dîner !",
                    exampleAr = "أنا جائع، هيا نتعشّ!",
                    tipAr = "في الفرنسية نستخدم فعل الملكية (لديّ جوع) وليس (أنا أكون جائعاً)."
                ),
                VocabWord(
                    id = "w_soif",
                    unitId = "cafe",
                    french = "J'ai soif",
                    arabicMeaning = "أنا عطشان",
                    arabicPhonetic = "جيه سواف",
                    latinPhonetic = "zhay swaf",
                    exampleFr = "J'ai très soif aujourd'hui.",
                    exampleAr = "أنا عطشان جداً اليوم.",
                    tipAr = "بنفس القاعدة: J'ai soif تعني حرفياً (لديّ عطش)."
                ),
                VocabWord(
                    id = "w_the",
                    unitId = "cafe",
                    french = "Un thé à la menthe",
                    arabicMeaning = "شاي بالنعناع",
                    arabicPhonetic = "آن تيه آ لا مونت",
                    latinPhonetic = "uhn tay ah lah mahnt",
                    exampleFr = "J'adore le thé à la menthe.",
                    exampleAr = "أحب الشاي بالنعناع.",
                    tipAr = "حرف h في thé صامت تماماً."
                ),
                VocabWord(
                    id = "w_bonappetit",
                    unitId = "cafe",
                    french = "Bon appétit !",
                    arabicMeaning = "بالهناء والشفاء!",
                    arabicPhonetic = "بون آبيتيه",
                    latinPhonetic = "bohn ah-pay-tee",
                    exampleFr = "Bon appétit à tous !",
                    exampleAr = "شهية طيبة للجميع!",
                    tipAr = "الفرنسيون يقولونها دائماً قبل البدء بتناول الطعام."
                )
            )
        ),
        LessonUnit(
            id = "travel",
            titleAr = "السفر والمواصلات",
            titleFr = "En Voyage",
            subtitleAr = "تنقّل في المدينة والمطار بكل سهولة",
            emojiIcon = "🚆",
            accentColor = Color(0xFF0D9488),
            words = listOf(
                VocabWord(
                    id = "w_gare",
                    unitId = "travel",
                    french = "Où est la gare ?",
                    arabicMeaning = "أين محطة القطار؟",
                    arabicPhonetic = "أو إيه لا غار؟",
                    latinPhonetic = "oo eh lah gar",
                    exampleFr = "Pardon, où est la gare centrale ?",
                    exampleAr = "عذراً، أين المحطة المركزية؟",
                    tipAr = "استبدل la gare بأي مكان تبحث عنه مثل l'hôtel أو la plage."
                ),
                VocabWord(
                    id = "w_gauche",
                    unitId = "travel",
                    french = "À gauche",
                    arabicMeaning = "إلى اليسار",
                    arabicPhonetic = "آ غوش",
                    latinPhonetic = "ah gohsh",
                    exampleFr = "Tournez à gauche au feu.",
                    exampleAr = "انعطف يساراً عند الإشارة.",
                    tipAr = "المقطع ch يُنطق دائماً مثل حرف (ش) باللغة العربية."
                ),
                VocabWord(
                    id = "w_droite",
                    unitId = "travel",
                    french = "À droite",
                    arabicMeaning = "إلى اليمين",
                    arabicPhonetic = "آ دروات",
                    latinPhonetic = "ah drwaht",
                    exampleFr = "La boulangerie est à droite.",
                    exampleAr = "المخبز على اليمين.",
                    tipAr = "المقطع oi يُنطق مثل (وا)."
                ),
                VocabWord(
                    id = "w_toutdroit",
                    unitId = "travel",
                    french = "Tout droit",
                    arabicMeaning = "مباشرة للأمام",
                    arabicPhonetic = "تو دروا",
                    latinPhonetic = "too drwah",
                    exampleFr = "Continuez tout droit pendant 200 mètres.",
                    exampleAr = "استمر للأمام مباشرة لمسافة 200 متر.",
                    tipAr = "كلا الحرفين t في آخر tout و droit صامتان!"
                ),
                VocabWord(
                    id = "w_billet",
                    unitId = "travel",
                    french = "Un billet",
                    arabicMeaning = "تذكرة سفر",
                    arabicPhonetic = "آن بييه",
                    latinPhonetic = "uhn bee-yeh",
                    exampleFr = "Un billet aller-retour pour Paris.",
                    exampleAr = "تذكرة ذهاب وعودة إلى باريس.",
                    tipAr = "المقطع ill يُنطق هنا مثل حرف (ي) ناعمة."
                ),
                VocabWord(
                    id = "w_aeroport",
                    unitId = "travel",
                    french = "L'aéroport",
                    arabicMeaning = "المطار",
                    arabicPhonetic = "لايروبور",
                    latinPhonetic = "lay-roh-por",
                    exampleFr = "Je vais à l'aéroport en taxi.",
                    exampleAr = "أنا ذاهب إلى المطار بسيارة أجرة.",
                    tipAr = "تُدمج أداة التعريف le مع الكلمة التي تبدأ بحرف متحرك لتصبح l'."
                ),
                VocabWord(
                    id = "w_hotel",
                    unitId = "travel",
                    french = "L'hôtel",
                    arabicMeaning = "الفندق",
                    arabicPhonetic = "لوتيل",
                    latinPhonetic = "loh-tel",
                    exampleFr = "J'ai une réservation à l'hôtel.",
                    exampleAr = "لدي حجز في الفندق.",
                    tipAr = "حرف h في بداية hôtel صامت، لذلك نستخدم l'."
                ),
                VocabWord(
                    id = "w_aide",
                    unitId = "travel",
                    french = "Pouvez-vous m'aider ?",
                    arabicMeaning = "هل يمكنك مساعدتي؟",
                    arabicPhonetic = "بوفيه فو ميديه؟",
                    latinPhonetic = "poo-vay voo may-day",
                    exampleFr = "Excusez-moi, pouvez-vous m'aider ?",
                    exampleAr = "عذراً، هل يمكنك مساعدتي؟",
                    tipAr = "سؤال مهذب ومفتاح لحل أي موقف أثناء السفر."
                ),
                VocabWord(
                    id = "w_combien",
                    unitId = "travel",
                    french = "C'est combien ?",
                    arabicMeaning = "كم السعر؟",
                    arabicPhonetic = "سيه كومبيان؟",
                    latinPhonetic = "seh kohm-byan",
                    exampleFr = "C'est combien pour cette valise ?",
                    exampleAr = "كم سعر هذه الحقيبة؟",
                    tipAr = "السؤال الأكثر استخداماً في الأسواق والمتاجر."
                ),
                VocabWord(
                    id = "w_passeport",
                    unitId = "travel",
                    french = "Le passeport",
                    arabicMeaning = "جواز السفر",
                    arabicPhonetic = "لو باسبور",
                    latinPhonetic = "luh pahs-por",
                    exampleFr = "Voici mon passeport.",
                    exampleAr = "تفضل جواز سفري.",
                    tipAr = "حرف t في نهاية passeport لا يُنطق."
                )
            )
        ),
        LessonUnit(
            id = "family",
            titleAr = "العائلة والأصدقاء",
            titleFr = "La Famille",
            subtitleAr = "تحدّث عن أحبائك ومن تحبهم",
            emojiIcon = "🏡",
            accentColor = Color(0xFF7C3AED),
            words = listOf(
                VocabWord(
                    id = "w_mere",
                    unitId = "family",
                    french = "La mère",
                    arabicMeaning = "الأم",
                    arabicPhonetic = "لا مير",
                    latinPhonetic = "lah mehr",
                    exampleFr = "Ma mère cuisine très bien.",
                    exampleAr = "أمي تطبخ بشكل رائع.",
                    tipAr = "للنداء الحنون يُستخدم لفظ Maman (مامان)."
                ),
                VocabWord(
                    id = "w_pere",
                    unitId = "family",
                    french = "Le père",
                    arabicMeaning = "الأب",
                    arabicPhonetic = "لو بير",
                    latinPhonetic = "luh pehr",
                    exampleFr = "Mon père travaille à Lyon.",
                    exampleAr = "أبي يعمل في ليون.",
                    tipAr = "للنداء الودي يُستخدم لفظ Papa (بابا)."
                ),
                VocabWord(
                    id = "w_frere",
                    unitId = "family",
                    french = "Le frère",
                    arabicMeaning = "الأخ",
                    arabicPhonetic = "لو فرير",
                    latinPhonetic = "luh frehr",
                    exampleFr = "J'ai un grand frère.",
                    exampleAr = "لدي أخ أكبر.",
                    tipAr = "حرف è بعلامة المدّ المائلة يُنطق مفتوحاً بوضوح."
                ),
                VocabWord(
                    id = "w_soeur",
                    unitId = "family",
                    french = "La sœur",
                    arabicMeaning = "الأخت",
                    arabicPhonetic = "لا سور",
                    latinPhonetic = "lah suhr",
                    exampleFr = "Ma sœur aime la musique.",
                    exampleAr = "أختي تحب الموسيقى.",
                    tipAr = "الحرف المدمج œ يُنطق قريباً من صوت (أو) الخفيف."
                ),
                VocabWord(
                    id = "w_ami",
                    unitId = "family",
                    french = "Mon ami",
                    arabicMeaning = "صديقي",
                    arabicPhonetic = "مون نامي",
                    latinPhonetic = "mohn nah-mee",
                    exampleFr = "C'est mon meilleur ami.",
                    exampleAr = "إنه أفضل أصدقائي.",
                    tipAr = "للصديقة نضيف e فتصبح mon amie (بإبقاء mon لأن الكلمة تبدأ بحرف متحرك)."
                ),
                VocabWord(
                    id = "w_maison",
                    unitId = "family",
                    french = "La maison",
                    arabicMeaning = "المنزل",
                    arabicPhonetic = "لا ميزون",
                    latinPhonetic = "lah meh-zohn",
                    exampleFr = "Bienvenue à la maison !",
                    exampleAr = "أهلاً بك في المنزل!",
                    tipAr = "حرف s بين حرفين متحركين يُنطق مثل حرف (ز)."
                ),
                VocabWord(
                    id = "w_ensemble",
                    unitId = "family",
                    french = "Ensemble",
                    arabicMeaning = "معاً / سوياً",
                    arabicPhonetic = "أونسومبل",
                    latinPhonetic = "ohn-sahm-bluh",
                    exampleFr = "Nous voyageons ensemble.",
                    exampleAr = "نحن نسافر معاً.",
                    tipAr = "كلمة جميلة للتعبير عن المشاركة والاجتماع."
                ),
                VocabWord(
                    id = "w_jetaime",
                    unitId = "family",
                    french = "Je t'aime",
                    arabicMeaning = "أحبك",
                    arabicPhonetic = "جو تيم",
                    latinPhonetic = "zhuh tem",
                    exampleFr = "Je t'aime de tout mon cœur.",
                    exampleAr = "أحبك من كل قلبي.",
                    tipAr = "أشهر عبارة فرنسية على الإطلاق!"
                )
            )
        ),
        LessonUnit(
            id = "time_weather",
            titleAr = "الوقت والطقس",
            titleFr = "Temps & Météo",
            subtitleAr = "اسأل عن الساعة وصف حالة الجو",
            emojiIcon = "☀️",
            accentColor = Color(0xFF0284C7),
            words = listOf(
                VocabWord(
                    id = "w_aujourdhui",
                    unitId = "time_weather",
                    french = "Aujourd'hui",
                    arabicMeaning = "اليوم",
                    arabicPhonetic = "أوجوردوي",
                    latinPhonetic = "oh-zhoor-dwee",
                    exampleFr = "Aujourd'hui, je commence le français.",
                    exampleAr = "اليوم، أبدأ تعلّم الفرنسية.",
                    tipAr = "لا تنسَ الفاصلة العليا بين d و hui."
                ),
                VocabWord(
                    id = "w_demain",
                    unitId = "time_weather",
                    french = "Demain",
                    arabicMeaning = "غداً",
                    arabicPhonetic = "دومان",
                    latinPhonetic = "duh-man",
                    exampleFr = "À demain !",
                    exampleAr = "أراك غداً!",
                    tipAr = "تُستخدم À demain بكثرة للوداع في العمل أو الدراسة."
                ),
                VocabWord(
                    id = "w_beau",
                    unitId = "time_weather",
                    french = "Il fait beau",
                    arabicMeaning = "الطقس جميل",
                    arabicPhonetic = "إيل فيه بو",
                    latinPhonetic = "eel feh boh",
                    exampleFr = "Il fait beau ce matin.",
                    exampleAr = "الطقس جميل هذا الصباح.",
                    tipAr = "لوصف الطقس نستخدم التعبير الثابت Il fait..."
                ),
                VocabWord(
                    id = "w_pleut",
                    unitId = "time_weather",
                    french = "Il pleut",
                    arabicMeaning = "إنها تمطر",
                    arabicPhonetic = "إيل بلو",
                    latinPhonetic = "eel pluh",
                    exampleFr = "Prends un parapluie, il pleut.",
                    exampleAr = "خذ مظلة، إنها تمطر.",
                    tipAr = "حرف t في النهاية صامت."
                ),
                VocabWord(
                    id = "w_matin",
                    unitId = "time_weather",
                    french = "Le matin",
                    arabicMeaning = "الصباح",
                    arabicPhonetic = "لو ماتان",
                    latinPhonetic = "luh mah-tan",
                    exampleFr = "Je bois du café le matin.",
                    exampleAr = "أشرب القهوة في الصباح.",
                    tipAr = "نفس نهاية كلمة demain، المقطع in يُنطق أنفياً."
                ),
                VocabWord(
                    id = "w_nuit",
                    unitId = "time_weather",
                    french = "Bonne nuit",
                    arabicMeaning = "تصبح على خير",
                    arabicPhonetic = "بون نوي",
                    latinPhonetic = "bohn nwee",
                    exampleFr = "Bonne nuit et fais de beaux rêves.",
                    exampleAr = "تصبح على خير وأحلاماً سعيدة.",
                    tipAr = "تُقال فقط قبل النوم، أما تحية المساء فهي Bonsoir."
                ),
                VocabWord(
                    id = "w_heure",
                    unitId = "time_weather",
                    french = "Quelle heure est-il ?",
                    arabicMeaning = "كم الساعة الآن؟",
                    arabicPhonetic = "كيل أور إيه تيل؟",
                    latinPhonetic = "kel uhr eh-teel",
                    exampleFr = "Pardon, quelle heure est-il ?",
                    exampleAr = "عذراً، كم الساعة؟",
                    tipAr = "يُنطق حرف t بين est و il لوصل النطق بسلاسة."
                ),
                VocabWord(
                    id = "w_maintenant",
                    unitId = "time_weather",
                    french = "Maintenant",
                    arabicMeaning = "الآن",
                    arabicPhonetic = "مانتونان",
                    latinPhonetic = "man-tuh-nahn",
                    exampleFr = "On commence maintenant !",
                    exampleAr = "لنبدأ الآن!",
                    tipAr = "تساعدك كثيراً في تحديد المواعيد والأوقات."
                )
            )
        )
    )

    val allWords: List<VocabWord> = units.flatMap { it.words } +
        FrenchRotatingPools.extraUnitCycles.values.flatten().flatten()

    fun getUnitsForCycle(cycleIndex: Long = RotationScheduler.currentCycleIndex()): List<LessonUnit> {
        return units.map { baseUnit ->
            val extra = FrenchRotatingPools.extraUnitCycles[baseUnit.id].orEmpty()
            val pools = listOf(baseUnit.words) + extra
            val idx = ((cycleIndex % pools.size) + pools.size).toInt() % pools.size
            baseUnit.copy(words = pools[idx])
        }
    }

    fun getActiveWords(cycleIndex: Long = RotationScheduler.currentCycleIndex()): List<VocabWord> =
        getUnitsForCycle(cycleIndex).flatMap { it.words }

    fun getUnitById(
        unitId: String,
        cycleIndex: Long = RotationScheduler.currentCycleIndex()
    ): LessonUnit {
        val activeUnits = getUnitsForCycle(cycleIndex)
        return activeUnits.firstOrNull { it.id == unitId } ?: activeUnits.first()
    }

    fun getWordOfCycle(cycleIndex: Long = RotationScheduler.currentCycleIndex()): VocabWord {
        if (allWords.isEmpty()) error("Curriculum empty")
        val index = ((cycleIndex % allWords.size) + allWords.size).toInt() % allWords.size
        return allWords[index]
    }

    fun getWordOfTheDay(dayIndex: Int): VocabWord {
        if (allWords.isEmpty()) error("Curriculum empty")
        val index = ((dayIndex % allWords.size) + allWords.size) % allWords.size
        return allWords[index]
    }

    fun getLearnerLevelTitle(xp: Long): Pair<String, String> = when {
        xp < 50 -> "مبتدئ متحمّس" to "Débutant"
        xp < 150 -> "مستكشف الكلمات" to "Explorateur"
        xp < 350 -> "متحدث واثق" to "Converseur"
        xp < 700 -> "صديق باريس" to "Ami de Paris"
        else -> "سفير الفرنسية" to "Maître Français"
    }

    fun buildBadges(progress: UserProgress): List<BadgeInfo> = listOf(
        BadgeInfo(
            id = "first_word",
            titleAr = "الخطوة الأولى",
            descriptionAr = "أكمل حفظ أول كلمة فرنسية",
            iconEmoji = "🌱",
            unlocked = progress.masteredWords.isNotEmpty() || progress.xp > 0
        ),
        BadgeInfo(
            id = "ten_words",
            titleAr = "جامع المفردات",
            descriptionAr = "أتقن 10 كلمات فرنسية",
            iconEmoji = "📚",
            unlocked = progress.masteredWords.size >= 10
        ),
        BadgeInfo(
            id = "quiz_champ",
            titleAr = "بطل التحديات",
            descriptionAr = "أنهِ 3 اختبارات أو ألعاب بنجاح",
            iconEmoji = "🏆",
            unlocked = progress.quizzesCompleted >= 3
        ),
        BadgeInfo(
            id = "streak_3",
            titleAr = "شعلة الاستمرار",
            descriptionAr = "حافظ على سلسلة تعلّم لمدة 3 أيام",
            iconEmoji = "🔥",
            unlocked = progress.streakDays >= 3
        ),
        BadgeInfo(
            id = "xp_200",
            titleAr = "نجم باريس",
            descriptionAr = "اجمع 200 نقطة خبرة XP",
            iconEmoji = "⭐",
            unlocked = progress.xp >= 200
        ),
        BadgeInfo(
            id = "unit_master",
            titleAr = "منجز الدروس",
            descriptionAr = "أكمل وحدتين تعليميتين بالكامل",
            iconEmoji = "🎓",
            unlocked = progress.completedLessons.size >= 2
        )
    )
}
