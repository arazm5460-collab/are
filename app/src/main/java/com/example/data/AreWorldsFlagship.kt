package com.example.data

import com.example.model.MissionChallenge
import com.example.model.MissionDef
import com.example.model.MissionFormat
import com.example.model.PairItem
import com.example.model.SkillId
import com.example.model.SkillLevel
import com.example.model.SkillWorld
import com.example.model.WorldBackdropType
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow

internal fun graphicDesignWorld() = SkillWorld(
    id = SkillId.GRAPHIC_DESIGN,
    titleEn = "Graphic Design",
    titleFa = "طراحی گرافیک",
    worldNameEn = "Pixel & Palette Studio",
    worldNameFa = "استودیو رنگ و فرم",
    taglineEn = "Floating type, bold palettes, and killer layouts.",
    taglineFa = "تایپوگرافی، پالت‌های جسورانه و چیدمان حرفه‌ای.",
    primaryAccent = CoralOrange,
    secondaryAccent = SunnyYellow,
    backdropType = WorldBackdropType.DESIGN_STUDIO,
    levels = listOf(
        SkillLevel(
            levelNumber = 1, code = "01",
            titleEn = "THE ROOKIE", titleFa = "طراح تازه‌کار",
            descriptionEn = "Learn the core visual building blocks of design.",
            descriptionFa = "اصول پایه و عناصر بصری طراحی رو یاد بگیر.",
            missions = listOf(
                MissionDef(
                    id = "gd_l1_m1", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 1, orderIndex = 0,
                    titleEn = "Contrast Is King", titleFa = "کنتراست پادشاهه",
                    xpReward = 60, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Yo! First rule of street design: make your focal point pop!",
                    areIntroFa = "سلام! اولین قانون طراحی: نقطه تمرکزت باید بزنه بیرون!",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "Which color pair gives the strongest readability contrast for a poster headline?",
                        promptFa = "کدام جفت رنگ بالاترین خوانایی و کنتراست را برای تیتر پوستر دارد؟",
                        optionsEn = listOf(
                            "Pastel yellow text on white",
                            "Vibrant lime text on deep purple",
                            "Light gray text on silver",
                            "Dark blue text on pure black"
                        ),
                        optionsFa = listOf(
                            "متن زرد کمرنگ روی سفید",
                            "متن سبز لیمویی روی بنفش تیره",
                            "متن خاکستری روشن روی نقره‌ای",
                            "متن آبی تیره روی مشکی خالص"
                        ),
                        correctIndex = 1,
                        hintEn = "Compare brightness difference (luminance) between foreground and background.",
                        hintFa = "به تفاوت روشنایی بین متن و پس‌زمینه دقت کن.",
                        explanationEn = "Bright Lime (#A7E843) against Deep Purple (#37205F) creates crisp high luminance contrast.",
                        explanationFa = "سبز لیمویی درخشان روی بنفش تیره بیشترین تضاد روشنایی و خوانایی را می‌سازد."
                    )
                ),
                MissionDef(
                    id = "gd_l1_m2", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 1, orderIndex = 1,
                    titleEn = "Design Tools Match", titleFa = "جفت‌سازی ابزار طراحی",
                    xpReward = 65, durationMinutes = 4, format = MissionFormat.PAIR_MATCH,
                    areIntroEn = "Match each design element to what it actually controls.",
                    areIntroFa = "هر مفهوم طراحی رو به کاربرد واقعیش وصل کن.",
                    challenge = MissionChallenge.PairMatch(
                        promptEn = "Connect each design term with its real job:",
                        promptFa = "هر اصطلاح طراحی را به نقش اصلی‌اش وصل کن:",
                        pairs = listOf(
                            PairItem("p1", "Whitespace", "فضای خالی", "Breathing room around elements", "نفس دادن به چیدمان"),
                            PairItem("p2", "Hierarchy", "سلسله‌مراتب", "Guides where eyes look first", "هدایت نگاه مخاطب"),
                            PairItem("p3", "Alignment", "ترازبندی", "Keeps grids crisp and clean", "نظم و هماهنگی شبکه"),
                            PairItem("p4", "Kerning", "فاصله حروف", "Spacing between two letters", "تنظیم فاصله دو حرف")
                        ),
                        hintEn = "Whitespace is about breathing room; Hierarchy directs eye flow.",
                        hintFa = "فضای خالی به چشم استراحت می‌دهد و سلسله‌مراتب مسیر نگاه را تعیین می‌کند."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 2, code = "02",
            titleEn = "COLOR BANDIT", titleFa = "راهزن رنگ‌ها",
            descriptionEn = "Master color harmony, emotion, and bold combos.",
            descriptionFa = "هماهنگی رنگ‌ها، حس رنگ و ترکیب‌های جسورانه.",
            missions = listOf(
                MissionDef(
                    id = "gd_l2_m1", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 2, orderIndex = 0,
                    titleEn = "Complementary Strike", titleFa = "ضربه رنگ مکمل",
                    xpReward = 80, durationMinutes = 3, format = MissionFormat.COLOR_BANDIT,
                    areIntroEn = "Think you know your colors? Let's test that.",
                    areIntroFa = "فکر می‌کنی رنگ‌ها رو می‌شناسی؟ بیا امتحانش کنیم!",
                    challenge = MissionChallenge.ColorBandit(
                        promptEn = "Pick the vibrant complementary partner for Electric Purple (#7956F5) on the color wheel:",
                        promptFa = "رنگ مکمل پرانرژی برای بنفش الکتریکی (#7956F5) در چرخه رنگ کدام است؟",
                        targetColorHex = 0xFF7956F5,
                        targetColorNameEn = "Electric Purple",
                        targetColorNameFa = "بنفش الکتریکی",
                        paletteOptionsHex = listOf(0xFF4A3B8C, 0xFFA7E843, 0xFF55C9F0, 0xFF8C2D52),
                        paletteNamesEn = listOf("Muted Indigo", "Lime Yellow-Green", "Sky Cyan", "Deep Berry"),
                        paletteNamesFa = listOf("نیلی تیره", "سبز لیمویی", "آبی آسمانی", "زرشکی تیره"),
                        correctIndex = 1,
                        hintEn = "Across from violet/purple on the color wheel sits energetic yellow-green!",
                        hintFa = "دقیقاً روبه‌روی بنفش در چرخه رنگ، طیف زرد-سبز قرار دارد!",
                        explanationEn = "Opposite hues on the wheel create maximum energy—that's why ARE rocks Purple + Lime!",
                        explanationFa = "رنگ‌های روبه‌رو در چرخه رنگ بیشترین انرژی بصری را می‌سازند—راز ترکیب بنفش و لیمویی ARE!"
                    )
                ),
                MissionDef(
                    id = "gd_l2_m2", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 2, orderIndex = 1,
                    titleEn = "60-30-10 Rule", titleFa = "قانون ۶۰-۳۰-۱۰",
                    xpReward = 70, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Too many loud colors = visual chaos. Balance it like a pro.",
                    areIntroFa = "رنگ زیاد یعنی شلوغی! مثل حرفه‌ای‌ها بالانس بساز.",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "In the 60-30-10 color rule, what is the 10% color used for?",
                        promptFa = "در قانون رنگی ۶۰-۳۰-۱۰، ۱۰ درصد پایانی برای چه چیزی استفاده می‌شود؟",
                        optionsEn = listOf(
                            "Main background fill",
                            "Body paragraph text",
                            "High-impact CTAs & accents",
                            "Page borders only"
                        ),
                        optionsFa = listOf(
                            "پس‌زمینه اصلی صفحه",
                            "متن‌های طولانی بدنه",
                            "دکمه‌های اصلی و نقاط تأکید",
                            "فقط حاشیه‌های کادر"
                        ),
                        correctIndex = 2,
                        hintEn = "Scarce bright color grabs instant attention on buttons.",
                        hintFa = "رنگی که کمترین سهم را دارد بیشترین توجه را به دکمه‌ها جلب می‌کند.",
                        explanationEn = "60% dominant base, 30% secondary support, and 10% punchy accent for actions.",
                        explanationFa = "۶۰٪ رنگ پایه، ۳۰٪ رنگ مکمل دوم و ۱۰٪ رنگ شاخص برای دکمه‌های مهم."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 3, code = "03",
            titleEn = "TYPE WARRIOR", titleFa = "جنگجوی تایپوگرافی",
            descriptionEn = "Command fonts, pairing, and readable rhythm.",
            descriptionFa = "ترکیب فونت‌ها، ریتم نوشتار و خوانایی.",
            missions = listOf(
                MissionDef(
                    id = "gd_l3_m1", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 3, orderIndex = 0,
                    titleEn = "Font Pairing Duel", titleFa = "دوئل ترکیب فونت",
                    xpReward = 75, durationMinutes = 4, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Display fonts shout. Body fonts whisper clearly. Pair 'em right!",
                    areIntroFa = "فونت تیتر فریاد می‌زنه، فونت متن شفاف توضیح می‌ده. درست ترکیبشون کن!",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "Which font pairing strategy feels clean and intentional?",
                        promptFa = "کدام استراتژی ترکیب فونت حرفه‌ای و منسجم است؟",
                        optionsEn = listOf(
                            "Use 5 totally different decorative fonts on one screen",
                            "Pair 1 expressive display font with 1 clean sans-serif body font",
                            "Set all body paragraphs in ultra-thin all-caps script",
                            "Make title and caption the exact same size and weight"
                        ),
                        optionsFa = listOf(
                            "استفاده از ۵ فونت فانتزی مختلف در یک صفحه",
                            "ترکیب یک فونت تیتر شخصیت‌دار با یک فونت خوانا برای متن",
                            "نوشتن کل پاراگراف با فونت دست‌نویس خیلی نازک",
                            "یکسان گذاشتن اندازه و ضخامت تیتر و زیرنویس"
                        ),
                        correctIndex = 1,
                        hintEn = "Keep your font family count tight—usually two complementary voices.",
                        hintFa = "تعداد فونت‌ها را محدود و مکمل نگه دار—معمولاً دو فونت کافیست.",
                        explanationEn = "A bold display font + clean readable body font creates instant visual hierarchy.",
                        explanationFa = "یک فونت تیتر جسور در کنار فونت بدنه خوانا، ساختار و زیبایی فوری می‌سازد."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 4, code = "04",
            titleEn = "LAYOUT MASTER", titleFa = "استاد چیدمان",
            descriptionEn = "Build clean grids, spacing, and visual hierarchy.",
            descriptionFa = "شبکه‌بندی، فاصله‌گذاری و هدایت نگاه.",
            missions = listOf(
                MissionDef(
                    id = "gd_l4_m1", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 4, orderIndex = 0,
                    titleEn = "Poster Flow Order", titleFa = "ترتیب طراحی پوستر",
                    xpReward = 85, durationMinutes = 4, format = MissionFormat.SEQUENCE_ORDER,
                    areIntroEn = "Put the poster design workflow in pro order from start to finish!",
                    areIntroFa = "مراحل طراحی یک پوستر حرفه‌ای رو از اول تا آخر مرتب کن!",
                    challenge = MissionChallenge.SequenceOrder(
                        promptEn = "Arrange the 4 steps of crafting a high-impact layout:",
                        promptFa = "۴ مرحله ساخت یک چیدمان اثرگذار را به ترتیب بچین:",
                        stepsEn = listOf(
                            "Define the single main message",
                            "Sketch rough grid & visual hierarchy",
                            "Apply 60-30-10 color palette & typography",
                            "Test readability at arm's length"
                        ),
                        stepsFa = listOf(
                            "تعیین پیام اصلی و هدف پوستر",
                            "طراحی شبکه اولیه و سلسله‌مراتب دیداری",
                            "اعمال پالت رنگی ۶۰-۳۰-۱۰ و تایپوگرافی",
                            "تست خوانایی از فاصله استاندارد"
                        ),
                        hintEn = "Message first -> structure -> styling -> final readability check.",
                        hintFa = "اول پیام، بعد ساختار، سپس رنگ و فونت، و در آخر تست خوانایی."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 5, code = "05",
            titleEn = "CREATIVE BEAST", titleFa = "هیولای خلاق",
            descriptionEn = "Complete a practical real-world streetwear poster quest!",
            descriptionFa = "پروژه عملی نهایی: طراحی کانسپت برند شخصی!",
            missions = listOf(
                MissionDef(
                    id = "gd_l5_boss", skillId = SkillId.GRAPHIC_DESIGN, levelNumber = 5, orderIndex = 0,
                    titleEn = "BOSS: Brand Card Drop", titleFa = "غول آخر: کارت برند",
                    xpReward = 150, durationMinutes = 8, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                    areIntroEn = "BOSS TIME! Grab paper or any sketch app and craft a 3-color sticker concept.",
                    areIntroFa = "وقت غول آخره! کاغذ یا اپلیکیشن طراحی رو بیار و یه استیکر ۳ رنگ بساز.",
                    challenge = MissionChallenge.PracticalBoss(
                        promptEn = "Create a bold personal sticker or social card using Graphic Design rules:",
                        promptFa = "یک استیکر یا کارت برند شخصی با قوانین طراحی گرافیک بساز:",
                        checklistEn = listOf(
                            "Pick 1 dominant dark or bright backdrop (60%)",
                            "Add 1 bold headline using a display style",
                            "Include 1 high-contrast accent shape or badge"
                        ),
                        checklistFa = listOf(
                            "انتخاب یک رنگ پس‌زمینه غالب (۶۰٪)",
                            "افزودن یک تیتر برجسته و خوانا",
                            "قرار دادن یک المان یا نشان با کنتراست بالا"
                        ),
                        reflectionPromptEn = "Describe your 3 colors and main headline!",
                        reflectionPromptFa = "۳ رنگ انتخابی و تیتر اصلی کارتت رو بنویس!"
                    )
                )
            )
        )
    )
)

internal fun codingWorld() = SkillWorld(
    id = SkillId.CODING,
    titleEn = "Coding",
    titleFa = "برنامه‌نویسی",
    worldNameEn = "Neon Cyber Grid",
    worldNameFa = "شبکه سایبری کد",
    taglineEn = "Code blocks, algorithms, and bug-squashing quests.",
    taglineFa = "بلاک‌های کد، الگوریتم‌ها و شکار باگ‌ها.",
    primaryAccent = SkyBlue,
    secondaryAccent = LimeGreen,
    backdropType = WorldBackdropType.CYBER_CODE,
    levels = listOf(
        SkillLevel(
            levelNumber = 1, code = "01",
            titleEn = "SYNTAX SPARK", titleFa = "جرقه کدنویسی",
            descriptionEn = "Think like a programmer with variables and logic.",
            descriptionFa = "تفکر الگوریتمی، متغیرها و منطق برنامه.",
            missions = listOf(
                MissionDef(
                    id = "cd_l1_m1", skillId = SkillId.CODING, levelNumber = 1, orderIndex = 0,
                    titleEn = "Variables Vault", titleFa = "صندوق متغیرها",
                    xpReward = 60, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Welcome to the Neon Grid! Let's store some player XP in memory.",
                    areIntroFa = "به شبکه نئونی خوش اومدی! بیا امتیاز بازیکن رو توی حافظه ذخیره کنیم.",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "In Kotlin, which keyword creates a variable whose value CAN change later (like player XP)?",
                        promptFa = "در کاتلین کدام کلیدواژه متغیری می‌سازد که مقدارش در طول بازی قابل تغییر باشد (مثل XP)؟",
                        optionsEn = listOf("val", "var", "const", "fun"),
                        optionsFa = listOf("val", "var", "const", "fun"),
                        correctIndex = 1,
                        hintEn = "Think 'variable' (mutable) vs 'value' (read-only).",
                        hintFa = "تفاوت بین متغیر قابل تغییر (variable) و مقدار ثابت (value) چیه؟",
                        explanationEn = "`var` is mutable so `xp += 50` works; `val` is read-only once assigned.",
                        explanationFa = "`var` قابل تغییر است و برای امتیازهای در حال رشد استفاده می‌شود؛ `val` فقط‌خواندنی است."
                    )
                ),
                MissionDef(
                    id = "cd_l1_m2", skillId = SkillId.CODING, levelNumber = 1, orderIndex = 1,
                    titleEn = "Algorithm Sequence", titleFa = "ترتیب الگوریتم",
                    xpReward = 75, durationMinutes = 4, format = MissionFormat.SEQUENCE_ORDER,
                    areIntroEn = "Order this game loop so the player levels up without bugs!",
                    areIntroFa = "این حلقه بازی رو مرتب کن تا بازیکن بدون باگ لول آپ بشه!",
                    challenge = MissionChallenge.SequenceOrder(
                        promptEn = "Order the steps for awarding XP when a mission finishes:",
                        promptFa = "مراحل ثبت امتیاز پس از پایان مأموریت را مرتب کن:",
                        stepsEn = listOf(
                            "Verify mission challenge is solved",
                            "Add mission XP to player total",
                            "Check if XP crossed next level threshold",
                            "Trigger celebration & save to local DB"
                        ),
                        stepsFa = listOf(
                            "بررسی صحیح بودن حل چالش",
                            "اضافه کردن XP به امتیاز کل بازیکن",
                            "چک کردن عبور از حد نصاب سطح بعدی",
                            "نمایش جشن و ذخیره در دیتابیس محلی"
                        ),
                        hintEn = "Validate first -> update score -> check level -> save & celebrate.",
                        hintFa = "اول بررسی، بعد جمع امتیاز، سپس چک کردن سطح و در نهایت ذخیره و جشن."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 2, code = "02",
            titleEn = "LOOP NINJA", titleFa = "نینجای حلقه‌ها",
            descriptionEn = "Automate repetition and match core coding concepts.",
            descriptionFa = "خودکارسازی تکرار و شناخت مفاهیم اصلی.",
            missions = listOf(
                MissionDef(
                    id = "cd_l2_m1", skillId = SkillId.CODING, levelNumber = 2, orderIndex = 0,
                    titleEn = "Code Concept Match", titleFa = "اتصال مفاهیم کد",
                    xpReward = 80, durationMinutes = 4, format = MissionFormat.PAIR_MATCH,
                    areIntroEn = "Pair each programming tool with its superpower.",
                    areIntroFa = "هر ابزار برنامه‌نویسی رو به ابرقدرتش وصل کن.",
                    challenge = MissionChallenge.PairMatch(
                        promptEn = "Match each coding concept to what it does:",
                        promptFa = "هر مفهوم کدنویسی را به عملکردش متصل کن:",
                        pairs = listOf(
                            PairItem("c1", "Loop", "حلقه", "Repeats code automatically", "تکرار خودکار کد"),
                            PairItem("c2", "Function", "تابع", "Reusable named action block", "بلوک کد قابل استفاده مجدد"),
                            PairItem("c3", "Boolean", "بولی", "True or False switch", "کلید درست یا غلط"),
                            PairItem("c4", "List", "لیست", "Ordered collection of items", "مجموعه مرتب از داده‌ها")
                        ),
                        hintEn = "Booleans hold true/false; functions bundle reusable logic.",
                        hintFa = "بولی فقط درست/غلط است و تابع یک عملیات قابل فراخوانی است."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 3, code = "03",
            titleEn = "CYBER ARCHITECT", titleFa = "معمار سایبری",
            descriptionEn = "Write and test a real mini-function in the wild.",
            descriptionFa = "چالش عملی: طراحی منطق یک بازی واقعی!",
            missions = listOf(
                MissionDef(
                    id = "cd_l3_boss", skillId = SkillId.CODING, levelNumber = 3, orderIndex = 0,
                    titleEn = "BOSS: Streak Logic", titleFa = "غول آخر: منطق استریک",
                    xpReward = 140, durationMinutes = 7, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                    areIntroEn = "Boss fight! Design pseudocode for a daily streak system.",
                    areIntroFa = "مبارزه با غول آخر! سودوکد یک سیستم استریک روزانه بنویس.",
                    challenge = MissionChallenge.PracticalBoss(
                        promptEn = "Write or sketch pseudocode for checking a user's daily streak:",
                        promptFa = "سودوکد یا منطق بررسی زنجیره روزانه کاربر را طراحی کن:",
                        checklistEn = listOf(
                            "Compare today's date with lastActiveDate",
                            "If difference == 1 day, increment streak by 1",
                            "If difference > 1 day, reset streak to 1"
                        ),
                        checklistFa = listOf(
                            "مقایسه تاریخ امروز با آخرین روز فعالیت",
                            "اگر اختلاف ۱ روز بود، استریک +۱ شود",
                            "اگر اختلاف بیشتر از ۱ روز بود، استریک به ۱ برگردد"
                        ),
                        reflectionPromptEn = "How would you prevent cheating if a user changes device time?",
                        reflectionPromptFa = "چطور از باگ تغییر ساعت یا روز تکراری جلوگیری می‌کنی؟"
                    )
                )
            )
        )
    )
)

internal fun photographyWorld() = SkillWorld(
    id = SkillId.PHOTOGRAPHY,
    titleEn = "Photography",
    titleFa = "عکاسی",
    worldNameEn = "Golden Lens Cinema",
    worldNameFa = "سینمای لنز طلایی",
    taglineEn = "Frames, light leaks, and street-level storytelling.",
    taglineFa = "قاب‌بندی، نورپردازی و داستان‌گویی با لنز.",
    primaryAccent = SunnyYellow,
    secondaryAccent = CoralOrange,
    backdropType = WorldBackdropType.CREATIVE_STAGE,
    levels = listOf(
        SkillLevel(
            levelNumber = 1, code = "01",
            titleEn = "FRAME HUNTER", titleFa = "شکارچی قاب",
            descriptionEn = "Compose unforgettable shots using classic visual rules.",
            descriptionFa = "ترکیب‌بندی عکس‌های ماندگار با قوانین بصری.",
            missions = listOf(
                MissionDef(
                    id = "ph_l1_m1", skillId = SkillId.PHOTOGRAPHY, levelNumber = 1, orderIndex = 0,
                    titleEn = "Rule of Thirds", titleFa = "قانون یک‌سوم",
                    xpReward = 75, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Snap the shot, steal the spotlight! Where does the subject go?",
                    areIntroFa = "عکست رو خاص کن! سوژه اصلی رو کجای قاب بذاریم؟",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "Using the Rule of Thirds, where should you place a portrait subject's eyes for dynamic balance?",
                        promptFa = "طبق قانون یک‌سوم، چشم‌های سوژه در عکاسی پرتره کجا قرار بگیرد جذاب‌تر است؟",
                        optionsEn = listOf(
                            "Cut right at the very bottom edge",
                            "Along the upper grid intersections",
                            "Squeezed into the far bottom corner",
                            "Completely hidden behind foreground blur"
                        ),
                        optionsFa = listOf(
                            "چسبیده به لبه پایینی کادر",
                            "روی نقاط تقاطع خطوط یک‌سوم بالایی",
                            "گوشه پایین سمت چپ کادر",
                            "کاملاً محو پشت پیش‌زمینه"
                        ),
                        correctIndex = 1,
                        hintEn = "Think of the 3x3 tic-tac-toe grid over your viewfinder.",
                        hintFa = "شبکه ۳ در ۳ روی صفحه دوربین رو تصور کن.",
                        explanationEn = "Placing eyes on the top third intersection creates natural tension and breathing room.",
                        explanationFa = "قرار دادن چشم‌ها روی خط یک‌سوم بالایی حس طبیعی و حرفه‌ای به پرتره می‌دهد."
                    )
                ),
                MissionDef(
                    id = "ph_l1_m2", skillId = SkillId.PHOTOGRAPHY, levelNumber = 1, orderIndex = 1,
                    titleEn = "Exposure Triangle", titleFa = "مثلث نوردهی",
                    xpReward = 80, durationMinutes = 4, format = MissionFormat.PAIR_MATCH,
                    areIntroEn = "Master Aperture, Shutter, and ISO—no blurry accidents!",
                    areIntroFa = "دیافراگم، شاتر و ایزو رو بشناس تا هیچ عکسی خراب نشه!",
                    challenge = MissionChallenge.PairMatch(
                        promptEn = "Match each camera setting to its visual effect:",
                        promptFa = "هر تنظیم دوربین را به اثر بصری‌اش وصل کن:",
                        pairs = listOf(
                            PairItem("ph1", "Aperture (f/)", "دیافراگم", "Controls background blur", "کنترل عمق میدان و محوی پس‌زمینه"),
                            PairItem("ph2", "Shutter Speed", "سرعت شاتر", "Freezes fast motion", "فریز کردن حرکت سریع"),
                            PairItem("ph3", "ISO", "ایزو", "Sensor light sensitivity", "حساسیت سنسور به نور"),
                            PairItem("ph4", "Golden Hour", "ساعت طلایی", "Soft warm sunset glow", "نور نرم و گرم غروب")
                        ),
                        hintEn = "Low f-number blurs backgrounds; fast shutter freezes action.",
                        hintFa = "عدد دیافراگم پایین پس‌زمینه را محو می‌کند و شاتر سریع حرکت را فریز می‌کند."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 2, code = "02",
            titleEn = "LIGHT CHASER", titleFa = "شکارچی نور",
            descriptionEn = "Go shoot a real-world photo quest right now!",
            descriptionFa = "یک چالش واقعی عکاسی با گوشی یا دوربین انجام بده!",
            missions = listOf(
                MissionDef(
                    id = "ph_l2_boss", skillId = SkillId.PHOTOGRAPHY, levelNumber = 2, orderIndex = 0,
                    titleEn = "BOSS: Shadow Story", titleFa = "غول آخر: داستان سایه‌ها",
                    xpReward = 140, durationMinutes = 6, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                    areIntroEn = "Grab your phone camera and hunt for dramatic light & shadows!",
                    areIntroFa = "دوربین گوشی رو بردار و یه نور و سایه دراماتیک شکار کن!",
                    challenge = MissionChallenge.PracticalBoss(
                        promptEn = "Take 1 real photo near a window or lamp using intentional framing:",
                        promptFa = "یک عکس واقعی کنار پنجره یا چراغ با کادربندی هدفمند بگیر:",
                        checklistEn = listOf(
                            "Turn on your camera's 3x3 grid lines",
                            "Place your subject on a third-line intersection",
                            "Capture natural contrast between light and shadow"
                        ),
                        checklistFa = listOf(
                            "خطوط شبکه ۳x۳ دوربین را روشن کن",
                            "سوژه را روی یکی از تقاطع‌های یک‌سوم بگذار",
                            "تضاد طبیعی بین نور و سایه ثبت کن"
                        ),
                        reflectionPromptEn = "What object did you photograph and how did light hit it?",
                        reflectionPromptFa = "از چه سوژه‌ای عکس گرفتی و نور از کدوم سمت می‌تابید؟"
                    )
                )
            )
        )
    )
)

internal fun englishWorld() = SkillWorld(
    id = SkillId.ENGLISH,
    titleEn = "English",
    titleFa = "زبان انگلیسی",
    worldNameEn = "Wordplay Metro",
    worldNameFa = "متروی واژه‌ها",
    taglineEn = "Real conversations, street idioms, and sharp vocabulary.",
    taglineFa = "مکالمات واقعی، اصطلاحات روزمره و دایره لغات قوی.",
    primaryAccent = LimeGreen,
    secondaryAccent = SkyBlue,
    backdropType = WorldBackdropType.DESIGN_STUDIO,
    levels = listOf(
        SkillLevel(
            levelNumber = 1, code = "01",
            titleEn = "CITY TALKER", titleFa = "مکالمه شهری",
            descriptionEn = "Speak naturally instead of sounding like a textbook.",
            descriptionFa = "طبیعی و امروزی حرف بزن، نه مثل کتاب درسی!",
            missions = listOf(
                MissionDef(
                    id = "en_l1_m1", skillId = SkillId.ENGLISH, levelNumber = 1, orderIndex = 0,
                    titleEn = "Natural Replies", titleFa = "پاسخ‌های طبیعی",
                    xpReward = 65, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Somebody says 'What's up?' — don't freeze, reply smooth!",
                    areIntroFa = "وقتی می‌پرسن What's up؟ خشک نشو، مثل نیتیوها جواب بده!",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "Which reply sounds most natural when a friend greets you with 'How's it going?'",
                        promptFa = "کدام پاسخ به سلام صمیمی «How's it going?» طبیعی‌تر است؟",
                        optionsEn = listOf(
                            "I am going to the library right now.",
                            "Pretty good! Just working on a cool project.",
                            "Yes, it is going very fast.",
                            "Thank you for your formal inquiry."
                        ),
                        optionsFa = listOf(
                            "من الان دارم می‌روم کتابخانه.",
                            "خیلی خوب! مشغول یه پروژه باحالم.",
                            "بله، خیلی سریع می‌رود.",
                            "از پرسش رسمی شما سپاسگزارم."
                        ),
                        correctIndex = 1,
                        hintEn = "'How's it going?' means 'How are you doing?'—not physical movement!",
                        hintFa = "این عبارت یعنی «اوضاع چطوره؟» نه اینکه کجا داری می‌ری!",
                        explanationEn = "'Pretty good!' or 'Can't complain!' are natural, upbeat everyday responses.",
                        explanationFa = "عبارت 'Pretty good!' بهترین و طبیعی‌ترین جواب روزمره است."
                    )
                ),
                MissionDef(
                    id = "en_l1_m2", skillId = SkillId.ENGLISH, levelNumber = 1, orderIndex = 1,
                    titleEn = "Idiom Match", titleFa = "جفت‌سازی اصطلاحات",
                    xpReward = 85, durationMinutes = 5, format = MissionFormat.PAIR_MATCH,
                    areIntroEn = "Connect 4 real-world English idioms to what they mean!",
                    areIntroFa = "۴ اصطلاح پرکاربرد انگلیسی رو به معنی دقیقشون وصل کن!",
                    challenge = MissionChallenge.PairMatch(
                        promptEn = "Match each English idiom with its true meaning:",
                        promptFa = "هر اصطلاح انگلیسی را به معنای درستش متصل کن:",
                        pairs = listOf(
                            PairItem("e1", "Break a leg", "Break a leg", "Good luck!", "موفق باشی!"),
                            PairItem("e2", "Piece of cake", "Piece of cake", "Super easy", "مثل آب خوردن"),
                            PairItem("e3", "Level up", "Level up", "Improve your skills", "پیشرفت کردن"),
                            PairItem("e4", "Nailed it", "Nailed it", "Did it perfectly", "عالی انجامش داد")
                        ),
                        hintEn = "Performers say 'Break a leg' right before going on stage.",
                        hintFa = "بازیگران قبل از رفتن روی صحنه برای آرزوی موفقیت می‌گن Break a leg."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 2, code = "02",
            titleEn = "STORY BUILDER", titleFa = "داستان‌ساز",
            descriptionEn = "Craft crisp sentences and speak out loud.",
            descriptionFa = "جمله‌سازی روان و تمرین صحبت کردن با صدای بلند.",
            missions = listOf(
                MissionDef(
                    id = "en_l2_boss", skillId = SkillId.ENGLISH, levelNumber = 2, orderIndex = 0,
                    titleEn = "BOSS: 30-Second Pitch", titleFa = "غول آخر: معرفی ۳۰ ثانیه‌ای",
                    xpReward = 135, durationMinutes = 5, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                    areIntroEn = "Speak out loud! Introduce your favorite hobby in 3 clean English sentences.",
                    areIntroFa = "با صدای بلند تمرین کن! سرگرمی محبوبت رو توی ۳ جمله انگلیسی بگو.",
                    challenge = MissionChallenge.PracticalBoss(
                        promptEn = "Say a 3-sentence intro out loud using natural connectors:",
                        promptFa = "یک معرفی ۳ جمله‌ای انگلیسی را با صدای بلند تمرین کن:",
                        checklistEn = listOf(
                            "Start with what you enjoy ('I'm really into...')",
                            "Add why it excites you ('What I love about it is...')",
                            "End with your next goal ('Right now I'm trying to...')"
                        ),
                        checklistFa = listOf(
                            "شروع با علاقه ('I'm really into...')",
                            "دلیل جذابیتش ('What I love about it is...')",
                            "هدف بعدی ('Right now I'm trying to...')"
                        ),
                        reflectionPromptEn = "Type your favorite English sentence from your pitch!",
                        reflectionPromptFa = "بهترین جمله انگلیسی که گفتی رو اینجا بنویس!"
                    )
                )
            )
        )
    )
)

internal fun musicWorld() = SkillWorld(
    id = SkillId.MUSIC,
    titleEn = "Music",
    titleFa = "موسیقی",
    worldNameEn = "Beat & Synth Arena",
    worldNameFa = "آرنای ریتم و سینت",
    taglineEn = "Grooves, chords, and ear-training challenges.",
    taglineFa = "ریتم، آکوردها و پرورش گوش موسیقی.",
    primaryAccent = ElectricPurple,
    secondaryAccent = CoralOrange,
    backdropType = WorldBackdropType.CREATIVE_STAGE,
    levels = listOf(
        SkillLevel(
            levelNumber = 1, code = "01",
            titleEn = "RHYTHM REBEL", titleFa = "شورشی ریتم",
            descriptionEn = "Feel the pulse, tempo, and chord mood.",
            descriptionFa = "درک ضرباهنگ، تمپو و حس آکوردها.",
            missions = listOf(
                MissionDef(
                    id = "mu_l1_m1", skillId = SkillId.MUSIC, levelNumber = 1, orderIndex = 0,
                    titleEn = "Major vs Minor Mood", titleFa = "حس ماژور و مینور",
                    xpReward = 65, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                    areIntroEn = "Every soundtrack controls emotion with chords. Ready to decode it?",
                    areIntroFa = "هر آهنگ با آکوردها حس می‌سازه. آماده‌ای کشفش کنی؟",
                    challenge = MissionChallenge.MultipleChoice(
                        promptEn = "Which chord type usually sounds bright, uplifting, and triumphant?",
                        promptFa = "کدام نوع آکورد معمولاً صدایی روشن، شاد و پیروزمندانه دارد؟",
                        optionsEn = listOf("Diminished chord", "Major triad", "Tritone cluster", "Minor second"),
                        optionsFa = listOf("آکورد کاسته", "آکورد ماژور", "فاصله تری‌تون", "دوم کوچک"),
                        correctIndex = 1,
                        hintEn = "Think sunny victory music vs moody rainy-night minor keys.",
                        hintFa = "تضاد بین حس روشن پیروزی و حس غمگین مینور.",
                        explanationEn = "Major triads have a bright major 3rd interval that feels upbeat and resolved.",
                        explanationFa = "آکورد ماژور به خاطر فاصله سوم بزرگ صدایی روشن و پرانرژی دارد."
                    )
                ),
                MissionDef(
                    id = "mu_l1_m2", skillId = SkillId.MUSIC, levelNumber = 1, orderIndex = 1,
                    titleEn = "Studio Gear Match", titleFa = "جفت‌سازی مفاهیم صوتی",
                    xpReward = 75, durationMinutes = 4, format = MissionFormat.PAIR_MATCH,
                    areIntroEn = "Connect each music production term to what it shapes.",
                    areIntroFa = "هر اصطلاح ساخت موسیقی رو به اثرش وصل کن.",
                    challenge = MissionChallenge.PairMatch(
                        promptEn = "Pair each music term with its role:",
                        promptFa = "هر اصطلاح موسیقی را به نقشش متصل کن:",
                        pairs = listOf(
                            PairItem("m1", "BPM", "BPM", "Speed of the beat", "سرعت ضرباهنگ"),
                            PairItem("m2", "Reverb", "ریورب", "Room echo & space", "فضاسازی و پژواک"),
                            PairItem("m3", "Bassline", "بیس‌لاین", "Low-end groove anchor", "ستون فرکانس بم و گروو"),
                            PairItem("m4", "Hook", "هوک", "Catchy memorable melody", "ملودی اصلی و ماندگار")
                        ),
                        hintEn = "BPM stands for Beats Per Minute.",
                        hintFa = "BPM مخفف تعداد ضرب در دقیقه است."
                    )
                )
            )
        ),
        SkillLevel(
            levelNumber = 2, code = "02",
            titleEn = "BEAT DROPPER", titleFa = "بیت‌ساز",
            descriptionEn = "Tap out a real polyrhythm groove.",
            descriptionFa = "ساخت یک ریتم واقعی ۴ ضربی.",
            missions = listOf(
                MissionDef(
                    id = "mu_l2_boss", skillId = SkillId.MUSIC, levelNumber = 2, orderIndex = 0,
                    titleEn = "BOSS: 4-Bar Groove", titleFa = "غول آخر: ریتم ۴ میزانه",
                    xpReward = 135, durationMinutes = 5, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                    areIntroEn = "Tap your desk or hum a kick-snare beat right now!",
                    areIntroFa = "روی میز ضرب بگیر یا یک ریتم کیک و اسنیر بساز!",
                    challenge = MissionChallenge.PracticalBoss(
                        promptEn = "Perform a classic 4/4 boom-bap groove:",
                        promptFa = "یک ریتم کلاسیک ۴/۴ هیپ‌هاپ اجرا کن:",
                        checklistEn = listOf(
                            "Count steady 1-2-3-4 out loud",
                            "Hit low kick on beats 1 and 3",
                            "Snap or clap snare on beats 2 and 4"
                        ),
                        checklistFa = listOf(
                            "شمارش منظم ۱-۲-۳-۴ با صدای بلند",
                            "ضربه بم (کیک) روی ضرب ۱ و ۳",
                            "ضربه تیز (اسنیر/کف زدن) روی ضرب ۲ و ۴"
                        ),
                        reflectionPromptEn = "What tempo (slow chill or fast hype) felt best?",
                        reflectionPromptFa = "کدام سرعت (آروم یا تند) برات جذاب‌تر بود؟"
                    )
                )
            )
        )
    )
)
