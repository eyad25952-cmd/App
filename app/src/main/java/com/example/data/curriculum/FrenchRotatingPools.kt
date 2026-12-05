package com.example.data.curriculum

import com.example.data.model.VocabWord

object FrenchRotatingPools {

    // Additional rotating 30-hour pools (Cycle 1 & Cycle 2) keyed by unitId -> list of cycles
    val extraUnitCycles: Map<String, List<List<VocabWord>>> = mapOf(
        "greetings" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_bienvenue",
                    unitId = "greetings",
                    french = "Bienvenue !",
                    arabicMeaning = "أهلاً وسهلاً بك",
                    arabicPhonetic = "بيانفونو",
                    latinPhonetic = "byan-vuh-noo",
                    exampleFr = "Bienvenue chez nous à Paris !",
                    exampleAr = "أهلاً وسهلاً بك عندنا في باريس!",
                    tipAr = "تُستخدم للترحيب بالضيوف في المنزل أو المتجر أو المدينة."
                ),
                VocabWord(
                    id = "w_c1_desole",
                    unitId = "greetings",
                    french = "Je suis désolé",
                    arabicMeaning = "أنا آسف",
                    arabicPhonetic = "جو سوي ديزوليه",
                    latinPhonetic = "zhuh swee day-zoh-lay",
                    exampleFr = "Je suis désolé pour le retard.",
                    exampleAr = "أنا آسف على التأخير.",
                    tipAr = "تُضاف حرف e في النهاية عند المؤنث: désolée."
                ),
                VocabWord(
                    id = "w_c1_derien",
                    unitId = "greetings",
                    french = "De rien",
                    arabicMeaning = "عفواً (لا شكر على واجب)",
                    arabicPhonetic = "دو ريان",
                    latinPhonetic = "duh ryan",
                    exampleFr = "Merci ! — De rien, avec plaisir.",
                    exampleAr = "شكراً! — عفواً، بكل سرور.",
                    tipAr = "في المواقف الرسمية يُفضل قول: Je vous en prie."
                ),
                VocabWord(
                    id = "w_c1_bonne_journee",
                    unitId = "greetings",
                    french = "Bonne journée !",
                    arabicMeaning = "طاب يومك!",
                    arabicPhonetic = "بون جورنيه",
                    latinPhonetic = "bohn zhoor-nay",
                    exampleFr = "Merci et passez une bonne journée !",
                    exampleAr = "شكراً وأتمنى لكم يوماً طيباً!",
                    tipAr = "تُقال عند المغادرة أثناء النهار."
                ),
                VocabWord(
                    id = "w_c1_comment_allez",
                    unitId = "greetings",
                    french = "Comment allez-vous ?",
                    arabicMeaning = "كيف حالكم؟ (باحترام)",
                    arabicPhonetic = "كومون تاليه فو؟",
                    latinPhonetic = "koh-mohn tah-lay voo",
                    exampleFr = "Bonjour monsieur, comment allez-vous ?",
                    exampleAr = "صباح الخير سيدي، كيف حالك؟",
                    tipAr = "يُربط حرف t في comment مع allez في النطق: تاليه."
                ),
                VocabWord(
                    id = "w_c1_tres_bien",
                    unitId = "greetings",
                    french = "Très bien, merci",
                    arabicMeaning = "بخير جداً، شكراً",
                    arabicPhonetic = "تريه بيان، ميرسي",
                    latinPhonetic = "treh byan, mehr-see",
                    exampleFr = "Je vais très bien, et vous ?",
                    exampleAr = "أنا بخير جداً، وأنت؟",
                    tipAr = "حرف s في très صامت إلا إذا جاء بعده حرف متحرك."
                ),
                VocabWord(
                    id = "w_c1_abientot",
                    unitId = "greetings",
                    french = "À bientôt !",
                    arabicMeaning = "أراك قريباً!",
                    arabicPhonetic = "آ بيانتو",
                    latinPhonetic = "ah byan-toh",
                    exampleFr = "On se voit la semaine prochaine, à bientôt !",
                    exampleAr = "نلتقي الأسبوع القادم، أراك قريباً!",
                    tipAr = "وداع لطيف عندما تتوقع رؤية الشخص قريباً."
                ),
                VocabWord(
                    id = "w_c1_parlez_arabe",
                    unitId = "greetings",
                    french = "Je parle un peu français",
                    arabicMeaning = "أتحدث القليل من الفرنسية",
                    arabicPhonetic = "جو بارل آن بو فرونسيه",
                    latinPhonetic = "zhuh parl uhn puh frahn-seh",
                    exampleFr = "Pardon, je parle un peu français.",
                    exampleAr = "عذراً، أتحدث القليل من الفرنسية.",
                    tipAr = "جملة مثالية في بداية أي حديث في فرنسا."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_ravie",
                    unitId = "greetings",
                    french = "Ravi de vous voir",
                    arabicMeaning = "سعيد برؤيتك",
                    arabicPhonetic = "رافي دو فو فوار",
                    latinPhonetic = "rah-vee duh voo vwar",
                    exampleFr = "Bonjour Karim, ravi de vous voir !",
                    exampleAr = "مرحباً كريم، سعيد برؤيتك!",
                    tipAr = "تعبير أنيق عند مقابلة صديق أو زميل لم تره منذ فترة."
                ),
                VocabWord(
                    id = "w_c2_felicitations",
                    unitId = "greetings",
                    french = "Félicitations !",
                    arabicMeaning = "مبارك / تهانينا!",
                    arabicPhonetic = "فيليسيتاسيون",
                    latinPhonetic = "fay-lee-see-tah-syohn",
                    exampleFr = "Félicitations pour votre réussite !",
                    exampleAr = "تهانينا على نجاحك!",
                    tipAr = "المقطع tion في الفرنسية يُنطق دائماً (سيون)."
                ),
                VocabWord(
                    id = "w_c2_bon_courage",
                    unitId = "greetings",
                    french = "Bon courage !",
                    arabicMeaning = "بالتوفيق / شدّ حيلك!",
                    arabicPhonetic = "بون كوراج",
                    latinPhonetic = "bohn koo-rahzh",
                    exampleFr = "Bon courage pour ton examen demain !",
                    exampleAr = "بالتوفيق في امتحانك غداً!",
                    tipAr = "يستخدمها الفرنسيون كثيراً لدعم شخص مقبل على عمل أو دراسة."
                ),
                VocabWord(
                    id = "w_c2_avec_plaisir",
                    unitId = "greetings",
                    french = "Avec plaisir",
                    arabicMeaning = "بكل سرور",
                    arabicPhonetic = "أفيك بليزير",
                    latinPhonetic = "ah-vek play-zeer",
                    exampleFr = "Tu veux un café ? — Oui, avec plaisir !",
                    exampleAr = "هل تريد قهوة؟ — نعم، بكل سرور!",
                    tipAr = "حرف s في plaisir يُنطق كحرف (ز)."
                ),
                VocabWord(
                    id = "w_c2_pas_de_probleme",
                    unitId = "greetings",
                    french = "Pas de problème",
                    arabicMeaning = "لا توجد مشكلة",
                    arabicPhonetic = "با دو بروبليم",
                    latinPhonetic = "pah duh proh-blem",
                    exampleFr = "Tu arrives tard ? Pas de problème !",
                    exampleAr = "ستصل متأخراً؟ لا مشكلة!",
                    tipAr = "الرد الأكثر شيوعاً للطمأنة في المحادثة اليومية."
                ),
                VocabWord(
                    id = "w_c2_a_tout_a_lheure",
                    unitId = "greetings",
                    french = "À tout à l'heure !",
                    arabicMeaning = "أراك بعد قليل!",
                    arabicPhonetic = "آ تو تا لور",
                    latinPhonetic = "ah too tah luhr",
                    exampleFr = "Je sors acheter du pain, à tout à l'heure !",
                    exampleAr = "سأخرج لشراء الخبز، أراك بعد قليل!",
                    tipAr = "تُقال إذا كنت ستلتقي بالشخص مجدداً في نفس اليوم."
                ),
                VocabWord(
                    id = "w_c2_bonne_soiree",
                    unitId = "greetings",
                    french = "Bonne soirée !",
                    arabicMeaning = "أمسية سعيدة!",
                    arabicPhonetic = "بون سواريه",
                    latinPhonetic = "bohn swa-ray",
                    exampleFr = "Au revoir et bonne soirée à tous !",
                    exampleAr = "إلى اللقاء وأمسية سعيدة للجميع!",
                    tipAr = "تُستخدم عند الوداع في المساء بدلاً من Bonne journée."
                ),
                VocabWord(
                    id = "w_c2_daccord",
                    unitId = "greetings",
                    french = "D'accord !",
                    arabicMeaning = "حسناً / موافق!",
                    arabicPhonetic = "داكور",
                    latinPhonetic = "dah-kor",
                    exampleFr = "On se retrouve à cinq heures ? — D'accord !",
                    exampleAr = "نلتقي الساعة الخامسة؟ — موافق!",
                    tipAr = "من أكثر الكلمات الفرنسية استخداماً للموافقة."
                )
            )
        ),
        "numbers_colors" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_six",
                    unitId = "numbers_colors",
                    french = "Six",
                    arabicMeaning = "ستة (6)",
                    arabicPhonetic = "سيس",
                    latinPhonetic = "sees",
                    exampleFr = "J'ai six livres français.",
                    exampleAr = "لدي ستة كتب فرنسية.",
                    tipAr = "تُنطق سيس عندما تأتي منفردة، وسِي أمام اسم يبدأ بحرف ساكن."
                ),
                VocabWord(
                    id = "w_c1_sept",
                    unitId = "numbers_colors",
                    french = "Sept",
                    arabicMeaning = "سبعة (7)",
                    arabicPhonetic = "سيت",
                    latinPhonetic = "set",
                    exampleFr = "Il y a sept jours dans la semaine.",
                    exampleAr = "يوجد سبعة أيام في الأسبوع.",
                    tipAr = "حرف p في كلمة sept صامت تماماً ولا يُنطق!"
                ),
                VocabWord(
                    id = "w_c1_huit",
                    unitId = "numbers_colors",
                    french = "Huit",
                    arabicMeaning = "ثمانية (8)",
                    arabicPhonetic = "ويت",
                    latinPhonetic = "weet",
                    exampleFr = "Le cours commence à huit heures.",
                    exampleAr = "يبدأ الدرس في الساعة الثامنة.",
                    tipAr = "حرف h في البداية صامت ويُنطق حرف t في النهاية."
                ),
                VocabWord(
                    id = "w_c1_neuf",
                    unitId = "numbers_colors",
                    french = "Neuf",
                    arabicMeaning = "تسعة (9)",
                    arabicPhonetic = "نوف",
                    latinPhonetic = "nuhf",
                    exampleFr = "Neuf étudiants sont présents.",
                    exampleAr = "تسعة طلاب حاضرون.",
                    tipAr = "المقطع eu يُنطق هنا بصوت قريب من (أو) القصيرة."
                ),
                VocabWord(
                    id = "w_c1_dix",
                    unitId = "numbers_colors",
                    french = "Dix",
                    arabicMeaning = "عشرة (10)",
                    arabicPhonetic = "ديس",
                    latinPhonetic = "dees",
                    exampleFr = "Dix minutes de marche.",
                    exampleAr = "عشر دقائق مشياً.",
                    tipAr = "تُنطق ديس عند العدّ، وديز أمام الكلمات التي تبدأ بحرف متحرك."
                ),
                VocabWord(
                    id = "w_c1_noir",
                    unitId = "numbers_colors",
                    french = "Noir",
                    arabicMeaning = "أسود",
                    arabicPhonetic = "نوار",
                    latinPhonetic = "nwar",
                    exampleFr = "Je prends un café noir.",
                    exampleAr = "أتناول قهوة سوداء.",
                    tipAr = "يُضاف e في النهاية عند وصف اسم مؤنث: une robe noire."
                ),
                VocabWord(
                    id = "w_c1_orange",
                    unitId = "numbers_colors",
                    french = "Orange",
                    arabicMeaning = "برتقالي",
                    arabicPhonetic = "أورانج",
                    latinPhonetic = "oh-rahnzh",
                    exampleFr = "Un jus d'orange frais.",
                    exampleAr = "عصير برتقال طازج.",
                    tipAr = "كلمة orange تُستخدم للون والفاكهة ولا تتغير في الجمع."
                ),
                VocabWord(
                    id = "w_c1_rose",
                    unitId = "numbers_colors",
                    french = "Rose",
                    arabicMeaning = "وردي",
                    arabicPhonetic = "روز",
                    latinPhonetic = "rohz",
                    exampleFr = "Une fleur rose dans le jardin.",
                    exampleAr = "زهرة وردية في الحديقة.",
                    tipAr = "نفس الكلمة تعني أيضاً زهرة الورد (la rose)."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_vingt",
                    unitId = "numbers_colors",
                    french = "Vingt",
                    arabicMeaning = "عشرون (20)",
                    arabicPhonetic = "فان",
                    latinPhonetic = "van",
                    exampleFr = "Le billet coûte vingt euros.",
                    exampleAr = "التذكرة تكلف عشرين يورو.",
                    tipAr = "الحرفان g و t في نهاية vingt صامتان."
                ),
                VocabWord(
                    id = "w_c2_cinquante",
                    unitId = "numbers_colors",
                    french = "Cinquante",
                    arabicMeaning = "خمسون (50)",
                    arabicPhonetic = "سانكونت",
                    latinPhonetic = "san-kahnt",
                    exampleFr = "Cinquante pages à lire.",
                    exampleAr = "خمسون صفحة للقراءة.",
                    tipAr = "تتبعها الأرقام من 51 إلى 59 بسهولة."
                ),
                VocabWord(
                    id = "w_c2_cent",
                    unitId = "numbers_colors",
                    french = "Cent",
                    arabicMeaning = "مئة (100)",
                    arabicPhonetic = "سون",
                    latinPhonetic = "sahn",
                    exampleFr = "Cent pour cent français !",
                    exampleAr = "فرنسي مئة بالمئة!",
                    tipAr = "حرف t في النهاية صامت تماماً."
                ),
                VocabWord(
                    id = "w_c2_gris",
                    unitId = "numbers_colors",
                    french = "Gris",
                    arabicMeaning = "رمادي",
                    arabicPhonetic = "غري",
                    latinPhonetic = "gree",
                    exampleFr = "Le ciel est gris aujourd'hui.",
                    exampleAr = "السماء رمادية اليوم.",
                    tipAr = "في المؤنث تصبح grise ويُنطق حرف s كصوت (ز)."
                ),
                VocabWord(
                    id = "w_c2_violet",
                    unitId = "numbers_colors",
                    french = "Violet",
                    arabicMeaning = "بنفسجي",
                    arabicPhonetic = "فيوليه",
                    latinPhonetic = "vyoh-leh",
                    exampleFr = "J'aime ce sac violet.",
                    exampleAr = "أحب هذه الحقيبة البنفسجية.",
                    tipAr = "المؤنث منه هو violette بتضعيف حرف t."
                ),
                VocabWord(
                    id = "w_c2_marron",
                    unitId = "numbers_colors",
                    french = "Marron",
                    arabicMeaning = "بني",
                    arabicPhonetic = "مارون",
                    latinPhonetic = "mah-rohn",
                    exampleFr = "Des yeux marron chaleureux.",
                    exampleAr = "عيون بنية دافئة.",
                    tipAr = "صفة marron لا تتغير أبداً في المؤنث ولا في الجمع!"
                ),
                VocabWord(
                    id = "w_c2_dore",
                    unitId = "numbers_colors",
                    french = "Doré",
                    arabicMeaning = "ذهبي",
                    arabicPhonetic = "دوريه",
                    latinPhonetic = "doh-ray",
                    exampleFr = "Un croissant bien doré.",
                    exampleAr = "كرواسون ذهبي اللون ومقرمش.",
                    tipAr = "مشتق من كلمة or التي تعني الذهب."
                ),
                VocabWord(
                    id = "w_c2_premier",
                    unitId = "numbers_colors",
                    french = "Le premier",
                    arabicMeaning = "الأول",
                    arabicPhonetic = "لو برومييه",
                    latinPhonetic = "luh pruh-myay",
                    exampleFr = "C'est mon premier jour à Paris.",
                    exampleAr = "هذا يومي الأول في باريس.",
                    tipAr = "المؤنث منها هو la première (الأولى)."
                )
            )
        ),
        "cafe" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_pain",
                    unitId = "cafe",
                    french = "Du pain frais",
                    arabicMeaning = "خبز طازج",
                    arabicPhonetic = "دو بان فريه",
                    latinPhonetic = "doo pan freh",
                    exampleFr = "J'achète du pain frais chaque matin.",
                    exampleAr = "أشتري خبزاً طازجاً كل صباح.",
                    tipAr = "أداة التجزئة du تعني (بعضاً من) وتُستخدم مع الطعام."
                ),
                VocabWord(
                    id = "w_c1_fromage",
                    unitId = "cafe",
                    french = "Le fromage",
                    arabicMeaning = "الجبن",
                    arabicPhonetic = "لو فروماج",
                    latinPhonetic = "luh froh-mahzh",
                    exampleFr = "La France est célèbre pour son fromage.",
                    exampleAr = "تشتهر فرنسا بأنواع الجبن لديها.",
                    tipAr = "توجد في فرنسا أكثر من 400 نوع تقليدي من الجبن!"
                ),
                VocabWord(
                    id = "w_c1_jus",
                    unitId = "cafe",
                    french = "Un jus de pomme",
                    arabicMeaning = "عصير تفاح",
                    arabicPhonetic = "آن جو دو بوم",
                    latinPhonetic = "uhn zhoo duh pom",
                    exampleFr = "Un verre de jus de pomme, s'il vous plaît.",
                    exampleAr = "كوب عصير تفاح، من فضلك.",
                    tipAr = "حرف s في كلمة jus صامت تماماً."
                ),
                VocabWord(
                    id = "w_c1_sucre",
                    unitId = "cafe",
                    french = "Sans sucre",
                    arabicMeaning = "بدون سكر",
                    arabicPhonetic = "سون سوكر",
                    latinPhonetic = "sahn sookr",
                    exampleFr = "Je bois mon thé sans sucre.",
                    exampleAr = "أشرب الشاي بدون سكر.",
                    tipAr = "عكسها: avec un peu de sucre (مع القليل من السكر)."
                ),
                VocabWord(
                    id = "w_c1_glace",
                    unitId = "cafe",
                    french = "Une glace à la vanille",
                    arabicMeaning = "آيس كريم بالفانيليا",
                    arabicPhonetic = "أون غلاس آ لا فاني",
                    latinPhonetic = "oon glahs ah lah vah-nee",
                    exampleFr = "Je voudrais une glace à la vanille.",
                    exampleAr = "أريد آيس كريم بالفانيليا.",
                    tipAr = "كلمة glace تعني أيضاً الثلج أو المرآة حسب السياق."
                ),
                VocabWord(
                    id = "w_c1_table",
                    unitId = "cafe",
                    french = "Une table en terrasse",
                    arabicMeaning = "طاولة في الجلسة الخارجية",
                    arabicPhonetic = "أون تابل أون تيراس",
                    latinPhonetic = "oon tahbl ahn teh-rahs",
                    exampleFr = "Avez-vous une table en terrasse ?",
                    exampleAr = "هل لديكم طاولة في الجلسة الخارجية؟",
                    tipAr = "الجلوس في الـ terrasse ثقافة باريسية أصيلة."
                ),
                VocabWord(
                    id = "w_c1_gateau",
                    unitId = "cafe",
                    french = "Un gâteau au chocolat",
                    arabicMeaning = "كعكة بالشوكولاتة",
                    arabicPhonetic = "آن غاتو أو شوكولا",
                    latinPhonetic = "uhn gah-toh oh shoh-koh-lah",
                    exampleFr = "Ce gâteau au chocolat est parfait !",
                    exampleAr = "كعكة الشوكولاتة هذه مثالية!",
                    tipAr = "حرف t في نهاية chocolat صامت."
                ),
                VocabWord(
                    id = "w_c1_serveur",
                    unitId = "cafe",
                    french = "S'il vous plaît, monsieur",
                    arabicMeaning = "من فضلك يا سيدي (للنادل)",
                    arabicPhonetic = "سيل فو بليه، موسيو",
                    latinPhonetic = "seel voo pleh, muh-syuh",
                    exampleFr = "S'il vous plaît, monsieur, un verre d'eau.",
                    exampleAr = "من فضلك يا سيدي، كوب ماء.",
                    tipAr = "النداء اللطيف في فرنسا هو monsieur أو madame."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_petit_dejeuner",
                    unitId = "cafe",
                    french = "Le petit-déjeuner",
                    arabicMeaning = "وجبة الإفطار",
                    arabicPhonetic = "لو بوتي ديجونيه",
                    latinPhonetic = "luh puh-tee day-zhuh-nay",
                    exampleFr = "Le petit-déjeuner est servi à 8 heures.",
                    exampleAr = "يُقدّم الإفطار الساعة الثامنة.",
                    tipAr = "الغداء هو le déjeuner والعشاء هو le dîner."
                ),
                VocabWord(
                    id = "w_c2_soupe",
                    unitId = "cafe",
                    french = "Une soupe chaude",
                    arabicMeaning = "حساء ساخن",
                    arabicPhonetic = "أون سوب شود",
                    latinPhonetic = "oon soop shohd",
                    exampleFr = "Une soupe à l'oignon bien chaude.",
                    exampleAr = "حساء بصل فرنسي ساخن.",
                    tipAr = "حساء البصل الفرنسي من أشهر الأطباق التقليدية."
                ),
                VocabWord(
                    id = "w_c2_salade",
                    unitId = "cafe",
                    french = "Une salade verte",
                    arabicMeaning = "سلطة خضراء",
                    arabicPhonetic = "أون سالاد فيرت",
                    latinPhonetic = "oon sah-lahd vehrt",
                    exampleFr = "Je vais prendre une salade verte.",
                    exampleAr = "سأطلب سلطة خضراء.",
                    tipAr = "فعل prendre يعني هنا (أطلب أو أتناول)."
                ),
                VocabWord(
                    id = "w_c2_crepe",
                    unitId = "cafe",
                    french = "Une crêpe sucrée",
                    arabicMeaning = "فطيرة كريب حلوة",
                    arabicPhonetic = "أون كريب سوكريه",
                    latinPhonetic = "oon krep soo-kray",
                    exampleFr = "J'adore les crêpes de Bretagne !",
                    exampleAr = "أحب فطائر الكريب من منطقة بريتاني!",
                    tipAr = "الكريب المالح يُسمى غالباً une galette."
                ),
                VocabWord(
                    id = "w_c2_bouteille",
                    unitId = "cafe",
                    french = "Une bouteille d'eau",
                    arabicMeaning = "زجاجة ماء",
                    arabicPhonetic = "أون بوتيي دو",
                    latinPhonetic = "oon boo-tey doh",
                    exampleFr = "Une grande bouteille d'eau minérale.",
                    exampleAr = "زجاجة كبيرة من الماء المعدني.",
                    tipAr = "ماء فوار يُسمى eau gazeuse."
                ),
                VocabWord(
                    id = "w_c2_emporter",
                    unitId = "cafe",
                    french = "À emporter",
                    arabicMeaning = "للأخذ معي (سفري)",
                    arabicPhonetic = "آ أومبورتيه",
                    latinPhonetic = "ah ahm-por-tay",
                    exampleFr = "Un café à emporter, s'il vous plaît.",
                    exampleAr = "قهوة سفري، من فضلك.",
                    tipAr = "عكسها للأكل داخل المكان: Sur place."
                ),
                VocabWord(
                    id = "w_c2_plat_du_jour",
                    unitId = "cafe",
                    french = "Le plat du jour",
                    arabicMeaning = "طبق اليوم",
                    arabicPhonetic = "لو بلا دو جور",
                    latinPhonetic = "luh plah doo zhoor",
                    exampleFr = "Quel est le plat du jour aujourd'hui ?",
                    exampleAr = "ما هو طبق اليوم؟",
                    tipAr = "يكون غالباً أطزج وأفضل خيار سعراً وجودة في المطاعم."
                ),
                VocabWord(
                    id = "w_c2_bon_appetit_suite",
                    unitId = "cafe",
                    french = "C'est très bon !",
                    arabicMeaning = "هذا طيب جداً!",
                    arabicPhonetic = "سيه تريه بون",
                    latinPhonetic = "seh treh bohn",
                    exampleFr = "Merci, c'est vraiment très bon !",
                    exampleAr = "شكراً، هذا حقاً طيب جداً!",
                    tipAr = "جملة بسيطة وسريعة للإشادة بالطعام."
                )
            )
        ),
        "travel" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_metro",
                    unitId = "travel",
                    french = "Le métro",
                    arabicMeaning = "قطار الأنفاق (المترو)",
                    arabicPhonetic = "لو ميترو",
                    latinPhonetic = "luh may-troh",
                    exampleFr = "Je prends le métro ligne quatre.",
                    exampleAr = "أركب المترو الخط رقم أربعة.",
                    tipAr = "مترو باريس يربط جميع الأحياء بسهولة فائقة."
                ),
                VocabWord(
                    id = "w_c1_valise",
                    unitId = "travel",
                    french = "Ma valise",
                    arabicMeaning = "حقيبة سفري",
                    arabicPhonetic = "ما فاليز",
                    latinPhonetic = "mah vah-leez",
                    exampleFr = "Ma valise est prête pour le voyage.",
                    exampleAr = "حقيبتي جاهزة للسفر.",
                    tipAr = "الأمتعة عموماً تُسمى les bagages."
                ),
                VocabWord(
                    id = "w_c1_carte",
                    unitId = "travel",
                    french = "La carte de la ville",
                    arabicMeaning = "خريطة المدينة",
                    arabicPhonetic = "لا كارت دو لا فيل",
                    latinPhonetic = "lah kart duh lah veel",
                    exampleFr = "Pouvez-vous me montrer sur la carte ?",
                    exampleAr = "هل يمكنك أن تريني على الخريطة؟",
                    tipAr = "تُستخدم carte للخريطة وبطاقة البنك وقائمة المطعم."
                ),
                VocabWord(
                    id = "w_c1_taxi",
                    unitId = "travel",
                    french = "Un taxi",
                    arabicMeaning = "سيارة أجرة (تاكسي)",
                    arabicPhonetic = "آن تاكسي",
                    latinPhonetic = "uhn tahk-see",
                    exampleFr = "Où puis-je trouver un taxi ?",
                    exampleAr = "أين يمكنني أن أجد سيارة أجرة؟",
                    tipAr = "كلمة عالمية واضحة وسهلة النطق."
                ),
                VocabWord(
                    id = "w_c1_loin",
                    unitId = "travel",
                    french = "Est-ce que c'est loin ?",
                    arabicMeaning = "هل المكان بعيد؟",
                    arabicPhonetic = "إيس كو سيه لوان؟",
                    latinPhonetic = "ehs-kuh seh lwan",
                    exampleFr = "Le musée du Louvre, est-ce que c'est loin ?",
                    exampleAr = "متحف اللوفر، هل هو بعيد؟",
                    tipAr = "عكس كلمة loin (بعيد) هو près أو tout près (قريب جداً)."
                ),
                VocabWord(
                    id = "w_c1_bus",
                    unitId = "travel",
                    french = "L'arrêt de bus",
                    arabicMeaning = "موقف الحافلة",
                    arabicPhonetic = "لاريه دو بوس",
                    latinPhonetic = "lah-reh duh boos",
                    exampleFr = "L'arrêt de bus est juste en face.",
                    exampleAr = "موقف الحافلة موجود في الجهة المقابلة تماماً.",
                    tipAr = "حرف t في نهاية arrêt صامت."
                ),
                VocabWord(
                    id = "w_c1_entree",
                    unitId = "travel",
                    french = "L'entrée et la sortie",
                    arabicMeaning = "المدخل والمخرج",
                    arabicPhonetic = "لونتريه إيه لا سورتي",
                    latinPhonetic = "lahn-tray ay lah sor-tee",
                    exampleFr = "Suivez le panneau « Sortie ».",
                    exampleAr = "اتبع لافتة «المخرج».",
                    tipAr = "ستشاهد كلمة Sortie بكثرة في المحطات والمباني."
                ),
                VocabWord(
                    id = "w_c1_bon_voyage",
                    unitId = "travel",
                    french = "Bon voyage !",
                    arabicMeaning = "رحلة سعيدة!",
                    arabicPhonetic = "بون فواياج",
                    latinPhonetic = "bohn vwah-yahzh",
                    exampleFr = "Passez de bonnes vacances et bon voyage !",
                    exampleAr = "أتمنى لك عطلة رائعة ورحلة سعيدة!",
                    tipAr = "أجمل عبارة لتوديع المسافر."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_avion",
                    unitId = "travel",
                    french = "L'avion",
                    arabicMeaning = "الطائرة",
                    arabicPhonetic = "لافيون",
                    latinPhonetic = "lah-vyohn",
                    exampleFr = "L'avion décolle à dix heures.",
                    exampleAr = "تقلع الطائرة الساعة العاشرة.",
                    tipAr = "السفر جواً يُعبر عنه بـ en avion."
                ),
                VocabWord(
                    id = "w_c2_train",
                    unitId = "travel",
                    french = "Le train à grande vitesse",
                    arabicMeaning = "القطار السريع (TGV)",
                    arabicPhonetic = "لو تران آ غروند فيتيس",
                    latinPhonetic = "luh tran ah grahnd vee-tes",
                    exampleFr = "Le train arrive sur le quai numéro trois.",
                    exampleAr = "يصل القطار على الرصيف رقم ثلاثة.",
                    tipAr = "كلمة quai تعني رصيف القطار في المحطة."
                ),
                VocabWord(
                    id = "w_c2_velo",
                    unitId = "travel",
                    french = "À vélo",
                    arabicMeaning = "بالدراجة الهوائية",
                    arabicPhonetic = "آ فيلو",
                    latinPhonetic = "ah vay-loh",
                    exampleFr = "J'aime visiter la ville à vélo.",
                    exampleAr = "أحب زيارة المدينة بالدراجة.",
                    tipAr = "مع وسائل النقل التي نركب فوقها مثل الدراجة نستخدم à."
                ),
                VocabWord(
                    id = "w_c2_a_pied",
                    unitId = "travel",
                    french = "À pied",
                    arabicMeaning = "سيراً على الأقدام",
                    arabicPhonetic = "آ بييه",
                    latinPhonetic = "ah pyay",
                    exampleFr = "Ce quartier est très agréable à pied.",
                    exampleAr = "هذا الحي ممتع جداً للمشي على الأقدام.",
                    tipAr = "حرف d في نهاية pied صامت لا يُنطق."
                ),
                VocabWord(
                    id = "w_c2_pont",
                    unitId = "travel",
                    french = "Traverser le pont",
                    arabicMeaning = "عبور الجسر",
                    arabicPhonetic = "ترافيرسيه لو بون",
                    latinPhonetic = "trah-vehr-say luh pohn",
                    exampleFr = "Traversez le pont sur la Seine.",
                    exampleAr = "اعبر الجسر فوق نهر السين.",
                    tipAr = "تضم باريس أكثر من 35 جسراً تاريخياً فوق نهر السين."
                ),
                VocabWord(
                    id = "w_c2_cle",
                    unitId = "travel",
                    french = "La clé de la chambre",
                    arabicMeaning = "مفتاح الغرفة",
                    arabicPhonetic = "لا كليه دو لا شومبر",
                    latinPhonetic = "lah klay duh lah shahmbr",
                    exampleFr = "Voici la clé de votre chambre.",
                    exampleAr = "تفضل مفتاح غرفتك.",
                    tipAr = "تُكتب أحياناً clef ولكن نطقها دائماً (كليه)."
                ),
                VocabWord(
                    id = "w_c2_pharmacie",
                    unitId = "travel",
                    french = "La pharmacie",
                    arabicMeaning = "الصيدلية",
                    arabicPhonetic = "لا فارماسي",
                    latinPhonetic = "lah far-mah-see",
                    exampleFr = "Y a-t-il une pharmacie ouverte ici ?",
                    exampleAr = "هل توجد صيدلية مفتوحة هنا؟",
                    tipAr = "تتميز الصيدليات في فرنسا بعلامة الصليب الأخضر المضيء."
                ),
                VocabWord(
                    id = "w_c2_place",
                    unitId = "travel",
                    french = "La grande place",
                    arabicMeaning = "الساحة الكبيرة",
                    arabicPhonetic = "لا غروند بلاس",
                    latinPhonetic = "lah grahnd plahs",
                    exampleFr = "Nous nous retrouvons sur la grande place.",
                    exampleAr = "سنلتقي في الساحة الكبيرة.",
                    tipAr = "كلمة place تعني أيضاً مقعداً في القطار أو المسرح."
                )
            )
        ),
        "family" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_grand_pere",
                    unitId = "family",
                    french = "Le grand-père",
                    arabicMeaning = "الجد",
                    arabicPhonetic = "لو غران بير",
                    latinPhonetic = "luh grahn pehr",
                    exampleFr = "Mon grand-père raconte de belles histoires.",
                    exampleAr = "جدي يروي قصصاً جميلة.",
                    tipAr = "والجدة هي la grand-mère."
                ),
                VocabWord(
                    id = "w_c1_enfant",
                    unitId = "family",
                    french = "Les enfants",
                    arabicMeaning = "الأطفال",
                    arabicPhonetic = "ليه زونفون",
                    latinPhonetic = "lay zahn-fahn",
                    exampleFr = "Les enfants jouent dans le parc.",
                    exampleAr = "يلعب الأطفال في الحديقة.",
                    tipAr = "يُربط حرف s في les مع enfants ليُنطق (ز)."
                ),
                VocabWord(
                    id = "w_c1_cousin",
                    unitId = "family",
                    french = "Mon cousin",
                    arabicMeaning = "ابن عمي / ابن خالي",
                    arabicPhonetic = "مون كوزان",
                    latinPhonetic = "mohn koo-zan",
                    exampleFr = "Mon cousin habite à Marseille.",
                    exampleAr = "ابن عمي يسكن في مرسيليا.",
                    tipAr = "ابنة العم أو الخال هي ma cousine."
                ),
                VocabWord(
                    id = "w_c1_jardin",
                    unitId = "family",
                    french = "Le jardin",
                    arabicMeaning = "الحديقة",
                    arabicPhonetic = "لو جاردان",
                    latinPhonetic = "luh zhar-dan",
                    exampleFr = "Nous prenons le thé dans le jardin.",
                    exampleAr = "نشرب الشاي في الحديقة.",
                    tipAr = "حديقة عامة في باريس مثل Jardin du Luxembourg."
                ),
                VocabWord(
                    id = "w_c1_voisin",
                    unitId = "family",
                    french = "Le voisin",
                    arabicMeaning = "الجار",
                    arabicPhonetic = "لو فوازان",
                    latinPhonetic = "luh vwah-zan",
                    exampleFr = "Notre voisin est très gentil.",
                    exampleAr = "جارنا لطيف جداً.",
                    tipAr = "الجارة هي la voisine."
                ),
                VocabWord(
                    id = "w_c1_anniversaire",
                    unitId = "family",
                    french = "Joyeux anniversaire !",
                    arabicMeaning = "عيد ميلاد سعيد!",
                    arabicPhonetic = "جوايو زانيفيرسير",
                    latinPhonetic = "zhwah-yuh zah-nee-vehr-sehr",
                    exampleFr = "Joyeux anniversaire à ma petite sœur !",
                    exampleAr = "عيد ميلاد سعيد لأختي الصغيرة!",
                    tipAr = "يمكن أيضاً قول Bon anniversaire!"
                ),
                VocabWord(
                    id = "w_c1_sourire",
                    unitId = "family",
                    french = "Le sourire",
                    arabicMeaning = "الابتسامة",
                    arabicPhonetic = "لو سورير",
                    latinPhonetic = "luh soo-reer",
                    exampleFr = "Elle a toujours un beau sourire.",
                    exampleAr = "لديها دائماً ابتسامة جميلة.",
                    tipAr = "تُستخدم اسماً (الابتسامة) وفعلاً (يبتسم)."
                ),
                VocabWord(
                    id = "w_c1_bonheur",
                    unitId = "family",
                    french = "Le bonheur",
                    arabicMeaning = "السعادة",
                    arabicPhonetic = "لو بونور",
                    latinPhonetic = "luh boh-nuhr",
                    exampleFr = "La famille, c'est le vrai bonheur.",
                    exampleAr = "العائلة هي السعادة الحقيقية.",
                    tipAr = "حرف h في المنتصف صامت تماماً."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_tante",
                    unitId = "family",
                    french = "Ma tante",
                    arabicMeaning = "عمتي / خالتي",
                    arabicPhonetic = "ما تونت",
                    latinPhonetic = "mah tahnt",
                    exampleFr = "Nous rendons visite à ma tante.",
                    exampleAr = "نحن نزور عمتي.",
                    tipAr = "والعم أو الخال هو mon oncle."
                ),
                VocabWord(
                    id = "w_c2_chat",
                    unitId = "family",
                    french = "Le chat de la maison",
                    arabicMeaning = "قط المنزل",
                    arabicPhonetic = "لو شا دو لا ميزون",
                    latinPhonetic = "luh shah duh lah meh-zohn",
                    exampleFr = "Le chat dort sur le canapé.",
                    exampleAr = "ينام القط على الأريكة.",
                    tipAr = "حرف t في نهاية chat صامت."
                ),
                VocabWord(
                    id = "w_c2_cadeau",
                    unitId = "family",
                    french = "Un cadeau",
                    arabicMeaning = "هدية",
                    arabicPhonetic = "آن كادو",
                    latinPhonetic = "uhn kah-doh",
                    exampleFr = "J'ai apporté un petit cadeau pour toi.",
                    exampleAr = "أحضرت هدية صغيرة لك.",
                    tipAr = "جمعها des cadeaux بإضافة x بدلاً من s!"
                ),
                VocabWord(
                    id = "w_c2_fete",
                    unitId = "family",
                    french = "Faire la fête",
                    arabicMeaning = "الاحتفال",
                    arabicPhonetic = "فير لا فيت",
                    latinPhonetic = "fehr lah fet",
                    exampleFr = "Ce soir, toute la famille fait la fête.",
                    exampleAr = "هذا المساء، تحتفل العائلة كلها.",
                    tipAr = "علامة ^ فوق حرف ê تشير إلى أصل تاريخي لحرف s قديم."
                ),
                VocabWord(
                    id = "w_c2_partager",
                    unitId = "family",
                    french = "Partager un moment",
                    arabicMeaning = "مشاركة لحظة جميلة",
                    arabicPhonetic = "بارتاجيه آن مومون",
                    latinPhonetic = "par-tah-zhay uhn moh-mahn",
                    exampleFr = "Nous aimons partager un repas ensemble.",
                    exampleAr = "نحب مشاركة وجبة معاً.",
                    tipAr = "مهم جداً للتحدث عن اللحظات العائلية."
                ),
                VocabWord(
                    id = "w_c2_souvenir",
                    unitId = "family",
                    french = "Un beau souvenir",
                    arabicMeaning = "ذكرى جميلة",
                    arabicPhonetic = "آن بو سوفونير",
                    latinPhonetic = "uhn boh soo-vuh-neer",
                    exampleFr = "C'est un souvenir inoubliable.",
                    exampleAr = "إنها ذكرى لا تُنسى.",
                    tipAr = "تُستخدم أيضاً للهدايا التذكارية من السفر."
                ),
                VocabWord(
                    id = "w_c2_confiance",
                    unitId = "family",
                    french = "Avoir confiance",
                    arabicMeaning = "الثقة",
                    arabicPhonetic = "أفوار كونفيونس",
                    latinPhonetic = "ah-vwar kohn-fyahns",
                    exampleFr = "J'ai entièrement confiance en toi.",
                    exampleAr = "أثق بك تماماً.",
                    tipAr = "نستخدم معها فعل avoir (يملك) وحرف الجر en."
                ),
                VocabWord(
                    id = "w_c2_tu_me_manques",
                    unitId = "family",
                    french = "Tu me manques",
                    arabicMeaning = "أشتاق إليك",
                    arabicPhonetic = "تو مو مونك",
                    latinPhonetic = "too muh mahnk",
                    exampleFr = "Appelle-moi vite, tu me manques !",
                    exampleAr = "اتصل بي سريعاً، أشتاق إليك!",
                    tipAr = "في الفرنسية تُبنى الجملة بالعكس حرفياً: (أنت تفتقدني) لتعني أشتاق إليك."
                )
            )
        ),
        "time_weather" to listOf(
            // Cycle 1
            listOf(
                VocabWord(
                    id = "w_c1_soleil",
                    unitId = "time_weather",
                    french = "Il y a du soleil",
                    arabicMeaning = "الجو مشمس",
                    arabicPhonetic = "إيل يا دو سولاي",
                    latinPhonetic = "eel yah doo soh-lay",
                    exampleFr = "Sortons marcher, il y a du soleil !",
                    exampleAr = "لنخرج للمشي، الجو مشمس!",
                    tipAr = "كلمة soleil تعني الشمس وهي اسم مذكر."
                ),
                VocabWord(
                    id = "w_c1_froid",
                    unitId = "time_weather",
                    french = "Il fait froid",
                    arabicMeaning = "الجو بارد",
                    arabicPhonetic = "إيل فيه فروا",
                    latinPhonetic = "eel feh frwah",
                    exampleFr = "Mets ton manteau, il fait froid dehors.",
                    exampleAr = "ارتدِ معطفك، الجو بارد في الخارج.",
                    tipAr = "عكسها: Il fait chaud (الجو حار)."
                ),
                VocabWord(
                    id = "w_c1_chaud",
                    unitId = "time_weather",
                    french = "Il fait chaud",
                    arabicMeaning = "الجو حار",
                    arabicPhonetic = "إيل فيه شو",
                    latinPhonetic = "eel feh shoh",
                    exampleFr = "En été, il fait très chaud.",
                    exampleAr = "في الصيف، يكون الجو حاراً جداً.",
                    tipAr = "حرف d في نهاية chaud صامت."
                ),
                VocabWord(
                    id = "w_c1_printemps",
                    unitId = "time_weather",
                    french = "Le printemps",
                    arabicMeaning = "فصل الربيع",
                    arabicPhonetic = "لو برانتون",
                    latinPhonetic = "luh pran-tahn",
                    exampleFr = "Les fleurs s'ouvrent au printemps.",
                    exampleAr = "تتفتح الأزهار في الربيع.",
                    tipAr = "نستخدم حرف الجر au مع الربيع: au printemps، بينما en مع بقية الفصول."
                ),
                VocabWord(
                    id = "w_c1_soir",
                    unitId = "time_weather",
                    french = "Ce soir",
                    arabicMeaning = "هذا المساء",
                    arabicPhonetic = "سو سوار",
                    latinPhonetic = "suh swar",
                    exampleFr = "Qu'est-ce qu'on fait ce soir ?",
                    exampleAr = "ماذا سنفعل هذا المساء؟",
                    tipAr = "عبارة ممتازة للتخطيط المسائي مع الأصدقاء."
                ),
                VocabWord(
                    id = "w_c1_hier",
                    unitId = "time_weather",
                    french = "Hier",
                    arabicMeaning = "أمس",
                    arabicPhonetic = "إيير",
                    latinPhonetic = "yehr",
                    exampleFr = "Hier, j'ai vu un film français.",
                    exampleAr = "أمس، شاهدت فيلماً فرنسياً.",
                    tipAr = "حرف h صامت وحرف r في النهاية يُنطق بوضوح."
                ),
                VocabWord(
                    id = "w_c1_bientot_heure",
                    unitId = "time_weather",
                    french = "Tout de suite",
                    arabicMeaning = "على الفور / فوراً",
                    arabicPhonetic = "تو دو سويت",
                    latinPhonetic = "too duh sweet",
                    exampleFr = "J'arrive tout de suite !",
                    exampleAr = "أنا قادم على الفور!",
                    tipAr = "تُسمع كثيراً في المطاعم والمكاتب للاستجابة السريعة."
                ),
                VocabWord(
                    id = "w_c1_weekend",
                    unitId = "time_weather",
                    french = "Bon week-end !",
                    arabicMeaning = "عطلة نهاية أسبوع سعيدة!",
                    arabicPhonetic = "بون ويك إند",
                    latinPhonetic = "bohn week-end",
                    exampleFr = "À lundi et bon week-end !",
                    exampleAr = "أراك يوم الإثنين وعطلة نهاية أسبوع سعيدة!",
                    tipAr = "تُقال عادةً بعد ظهر يوم الجمعة."
                )
            ),
            // Cycle 2
            listOf(
                VocabWord(
                    id = "w_c2_neige",
                    unitId = "time_weather",
                    french = "Il neige",
                    arabicMeaning = "إنها تثلج",
                    arabicPhonetic = "إيل نيج",
                    latinPhonetic = "eel nezh",
                    exampleFr = "Regarde par la fenêtre, il neige !",
                    exampleAr = "انظر من النافذة، إنها تثلج!",
                    tipAr = "والثلج اسماً هو la neige."
                ),
                VocabWord(
                    id = "w_c2_vent",
                    unitId = "time_weather",
                    french = "Il y a du vent",
                    arabicMeaning = "الجو عاصف / توجد رياح",
                    arabicPhonetic = "إيل يا دو فون",
                    latinPhonetic = "eel yah doo vahn",
                    exampleFr = "Il y a beaucoup de vent sur la plage.",
                    exampleAr = "توجد رياح قوية على الشاطئ.",
                    tipAr = "حرف t في نهاية vent صامت."
                ),
                VocabWord(
                    id = "w_c2_automne",
                    unitId = "time_weather",
                    french = "L'automne",
                    arabicMeaning = "فصل الخريف",
                    arabicPhonetic = "لوتون",
                    latinPhonetic = "loh-ton",
                    exampleFr = "Les feuilles tombent en automne.",
                    exampleAr = "تتساقط الأوراق في فصل الخريف.",
                    tipAr = "حرف m قبل n في automne صامت ولا يُنطق!"
                ),
                VocabWord(
                    id = "w_c2_midi",
                    unitId = "time_weather",
                    french = "À midi",
                    arabicMeaning = "في منتصف النهار (12 ظهراً)",
                    arabicPhonetic = "آ ميدي",
                    latinPhonetic = "ah mee-dee",
                    exampleFr = "Nous déjeunons à midi.",
                    exampleAr = "نتناول الغداء عند الظهر.",
                    tipAr = "ومنتصف الليل هو minuit."
                ),
                VocabWord(
                    id = "w_c2_tôt",
                    unitId = "time_weather",
                    french = "De bonne heure",
                    arabicMeaning = "باكراً",
                    arabicPhonetic = "دو بون أور",
                    latinPhonetic = "duh bohn uhr",
                    exampleFr = "Demain, je me lève de bonne heure.",
                    exampleAr = "غداً، سأستيقظ باكراً.",
                    tipAr = "تعبير أنيق يساوي كلمة tôt (باكراً)."
                ),
                VocabWord(
                    id = "w_c2_semaine",
                    unitId = "time_weather",
                    french = "Cette semaine",
                    arabicMeaning = "هذا الأسبوع",
                    arabicPhonetic = "سيت سومين",
                    latinPhonetic = "set suh-men",
                    exampleFr = "J'ai beaucoup de projets cette semaine.",
                    exampleAr = "لدي مشاريع كثيرة هذا الأسبوع.",
                    tipAr = "نستخدم cette لأن كلمة semaine مؤنثة."
                ),
                VocabWord(
                    id = "w_c2_etoiles",
                    unitId = "time_weather",
                    french = "Sous les étoiles",
                    arabicMeaning = "تحت النجوم",
                    arabicPhonetic = "سو ليه زيتوال",
                    latinPhonetic = "soo lay zay-twal",
                    exampleFr = "La nuit est claire sous les étoiles.",
                    exampleAr = "الليلة صافية تحت النجوم.",
                    tipAr = "كلمة étoile مؤنثة ومفردها النجمة."
                ),
                VocabWord(
                    id = "w_c2_toujours",
                    unitId = "time_weather",
                    french = "Toujours",
                    arabicMeaning = "دائماً",
                    arabicPhonetic = "توجور",
                    latinPhonetic = "too-zhoor",
                    exampleFr = "Je garde toujours un livre dans mon sac.",
                    exampleAr = "أحتفظ دائماً بكتاب في حقيبتي.",
                    tipAr = "حرف s في النهاية صامت دائماً."
                )
            )
        )
    )
}
