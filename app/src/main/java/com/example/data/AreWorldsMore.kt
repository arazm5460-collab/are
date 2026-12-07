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

internal fun videoEditingWorld() = quickSkillWorld(
    id = SkillId.VIDEO_EDITING,
    titleEn = "Video Editing", titleFa = "تدوین ویدیو",
    worldNameEn = "Cut & Motion Lab", worldNameFa = "آزمایشگاه کات و موشن",
    taglineEn = "J-cuts, pacing, and viral storytelling.",
    taglineFa = "برش‌های سریع، ریتم تدوین و داستان‌گویی.",
    primary = CoralOrange, secondary = SkyBlue,
    backdrop = WorldBackdropType.CREATIVE_STAGE,
    m1TitleEn = "Cut on Action", m1TitleFa = "برش روی حرکت",
    m1PromptEn = "Why do editors cut right in the middle of a physical movement?",
    m1PromptFa = "چرا تدوینگران درست وسط یک حرکت فیزیکی کات می‌زنند؟",
    m1OptionsEn = listOf("It hides the cut seamlessly", "It lowers file size", "It removes audio", "It slows the frame rate"),
    m1OptionsFa = listOf("برش را نامحسوس و روان می‌کند", "حجم فایل را کم می‌کند", "صدا را حذف می‌کند", "نرخ فریم را پایین می‌آورد"),
    m1Correct = 0,
    m1HintEn = "Eyes track motion across the cut so the transition feels invisible.",
    m1HintFa = "چشم بیننده حرکت را دنبال می‌کند و متوجه پرش تصویر نمی‌شود.",
    m2TitleEn = "Edit Workflow Order", m2TitleFa = "مراحل تدوین",
    stepsEn = listOf("Organize footage & selects", "Build rough story assembly", "Tighten pacing & J-cuts", "Color grade & mix audio"),
    stepsFa = listOf("مرتب‌سازی راش‌ها و انتخاب‌ها", "چیدمان اولیه داستان (Rough Cut)", "تنظیم ریتم و برش‌های صدا", "اصلاح رنگ و میکس نهایی صدا")
)

internal fun drawingWorld() = quickSkillWorld(
    id = SkillId.DRAWING,
    titleEn = "Drawing", titleFa = "طراحی و نقاشی",
    worldNameEn = "Sketch & Ink Alley", worldNameFa = "کوچه اسکیس و جوهر",
    taglineEn = "Gesture lines, 3D forms, and character energy.",
    taglineFa = "خطوط پرانرژی، حجم سه‌بعدی و طراحی کاراکتر.",
    primary = LimeGreen, secondary = SunnyYellow,
    backdrop = WorldBackdropType.DESIGN_STUDIO,
    m1TitleEn = "Shape Before Detail", m1TitleFa = "فرم قبل از جزئیات",
    m1PromptEn = "What should you draw first when sketching a cartoon character?",
    m1PromptFa = "موقع طراحی یک کاراکتر کارتونی اول از همه چی باید کشید؟",
    m1OptionsEn = listOf("Tiny eyelashes and textures", "Simple 3D spheres & gesture line", "Final dark ink outlines", "Background clouds"),
    m1OptionsFa = listOf("مژه‌ها و بافت‌های ریز", "اشکال ساده حجمی و خط حرکت", "خط‌گیری نهایی با جوهر", "ابرهای پس‌زمینه"),
    m1Correct = 1,
    m1HintEn = "Build the skeleton/proportions with simple shapes before polishing.",
    m1HintFa = "اول ساختار و تناسبات ساده، بعد جزئیات!",
    m2TitleEn = "Sketching Flow", m2TitleFa = "ترتیب طراحی",
    stepsEn = listOf("Capture loose line of action", "Block basic 3D shapes", "Refine anatomy & silhouette", "Add shadow & bold line weight"),
    stepsFa = listOf("کشیدن خط حرکت (Gesture)", "ساخت حجم‌های پایه سه‌بعدی", "اصلاح فرم و سیلوئت", "اضافه کردن سایه و ضخامت خط")
)

internal fun writingWorld() = quickSkillWorld(
    id = SkillId.WRITING,
    titleEn = "Writing", titleFa = "نویسندگی",
    worldNameEn = "Storyforge City", worldNameFa = "شهر داستان‌سراها",
    taglineEn = "Hooks that grab attention and vivid scenes.",
    taglineFa = "شروع‌های میخکوب‌کننده و صحنه‌پردازی زنده.",
    primary = SunnyYellow, secondary = ElectricPurple,
    backdrop = WorldBackdropType.DESIGN_STUDIO,
    m1TitleEn = "Show, Don't Tell", m1TitleFa = "نشان بده، نگو",
    m1PromptEn = "Which sentence 'shows' nervousness instead of just telling it?",
    m1PromptFa = "کدام جمله اضطراب را به‌جای بیان مستقیم، «نشان» می‌دهد؟",
    m1OptionsEn = listOf("Sara was very nervous.", "Sara felt bad anxiety.", "Sara tapped her pen rapidly and checked the clock twice.", "Sara had fear inside."),
    m1OptionsFa = listOf("سارا خیلی مضطرب بود.", "سارا استرس زیادی حس می‌کرد.", "سارا مدام خودکارش را به میز می‌زد و دو بار ساعت را چک کرد.", "سارا ترسیده بود."),
    m1Correct = 2,
    m1HintEn = "Look for concrete physical actions readers can picture.",
    m1HintFa = "جمله‌ای که رفتار قابل دیدن را توصیف می‌کند.",
    m2TitleEn = "Story Blueprint", m2TitleFa = "ساختار داستان",
    stepsEn = listOf("Open with an irresistible hook", "Introduce stakes & conflict", "Escalate turning point", "Deliver memorable payoff"),
    stepsFa = listOf("شروع با یک قلاب جذاب", "معرفی چالش و کشمکش", "اوج‌گیری نقطه عطف", "جمع‌بندی و پایان ماندگار")
)

internal fun publicSpeakingWorld() = quickSkillWorld(
    id = SkillId.PUBLIC_SPEAKING,
    titleEn = "Public Speaking", titleFa = "فن بیان و سخنرانی",
    worldNameEn = "Spotlight Stage", worldNameFa = "صحنه نورافکن",
    taglineEn = "Vocal power, pauses, and fearless presence.",
    taglineFa = "قدرت صدا، مکث هوشمندانه و حضور مطمئن.",
    primary = CoralOrange, secondary = SunnyYellow,
    backdrop = WorldBackdropType.CREATIVE_STAGE,
    m1TitleEn = "Power of the Pause", m1TitleFa = "قدرت مکث",
    m1PromptEn = "Why do great speakers pause for 2 seconds right after a bold point?",
    m1PromptFa = "چرا سخنرانان حرفه‌ای بعد از یک جمله کلیدی ۲ ثانیه مکث می‌کنند؟",
    m1OptionsEn = listOf("To let the idea sink in", "Because they forgot their lines", "To check their phone", "To speak faster afterwards"),
    m1OptionsFa = listOf("تا ایده در ذهن مخاطب بنشیند", "چون متن را فراموش کرده‌اند", "برای چک کردن گوشی", "تا بعدش سریع‌تر حرف بزنند"),
    m1Correct = 0,
    m1HintEn = "Silence acts like whitespace in graphic design!",
    m1HintFa = "سکوت مثل فضای خالی در طراحی گرافیک عمل می‌کند!",
    m2TitleEn = "Talk Prep Flow", m2TitleFa = "آماده‌سازی سخنرانی",
    stepsEn = listOf("Pick 1 core takeaway", "Open with a surprising story", "Practice out loud standing up", "End with a clear call to action"),
    stepsFa = listOf("انتخاب یک پیام محوری", "شروع با یک داستان غافلگیرکننده", "تمرین ایستاده با صدای بلند", "پایان با یک فراخوان روشن")
)

internal fun cookingWorld() = quickSkillWorld(
    id = SkillId.COOKING,
    titleEn = "Cooking", titleFa = "آشپزی",
    worldNameEn = "Flavor Street Kitchen", worldNameFa = "آشپزخانه طعم‌ها",
    taglineEn = "Heat control, flavor balance, and mise en place.",
    taglineFa = "کنترل حرارت، تعادل طعم و نظم سرآشپز.",
    primary = CoralOrange, secondary = LimeGreen,
    backdrop = WorldBackdropType.DESIGN_STUDIO,
    m1TitleEn = "Flavor Balance", m1TitleFa = "تعادل طعم‌ها",
    m1PromptEn = "If a soup tastes flat even after adding salt, what secret ingredient wakes it up?",
    m1PromptFa = "اگر غذا با وجود نمک هنوز بی‌روح است، چه چیزی طعمش را زنده می‌کند؟",
    m1OptionsEn = listOf("More cold water", "A splash of acid like lemon or vinegar", "Extra flour", "Turning off the fridge"),
    m1OptionsFa = listOf("آب سرد بیشتر", "کمی اسید مثل آب‌لیمو یا سرکه", "آرد اضافه", "خاموش کردن یخچال"),
    m1Correct = 1,
    m1HintEn = "Salt + Fat + Acid + Heat work together!",
    m1HintFa = "ترکیب نمک، چربی، اسید و حرارت طعم‌ها را منفجر می‌کند!",
    m2TitleEn = "Chef Prep Order", m2TitleFa = "ترتیب آشپزی",
    stepsEn = listOf("Mise en place: chop & measure all", "Preheat pan before adding oil", "Layer aromatics & spices", "Taste and adjust acid/salt last"),
    stepsFa = listOf("آماده‌سازی و خرد کردن مواد", "داغ کردن تابه قبل از روغن", "تفت دادن معطرها و ادویه", "چشیدن و تنظیم نهایی نمک و چاشنی")
)

internal fun businessWorld() = quickSkillWorld(
    id = SkillId.BUSINESS,
    titleEn = "Business", titleFa = "کسب‌وکار",
    worldNameEn = "Strategy Tower", worldNameFa = "برج استراتژی",
    taglineEn = "Value creation, pricing smarts, and customer empathy.",
    taglineFa = "خلق ارزش، قیمت‌گذاری هوشمند و درک مشتری.",
    primary = SkyBlue, secondary = ElectricPurple,
    backdrop = WorldBackdropType.CYBER_CODE,
    m1TitleEn = "Value Over Features", m1TitleFa = "ارزش به‌جای ویژگی",
    m1PromptEn = "What makes customers happily pay for a product?",
    m1PromptFa = "چه چیزی باعث می‌شود مشتری با رضایت برای یک محصول هزینه کند؟",
    m1OptionsEn = listOf("It solves a painful real problem", "It has 100 unused buttons", "Its logo uses 12 colors", "It copies a competitor word for word"),
    m1OptionsFa = listOf("یک مشکل واقعی و آزاردهنده را حل می‌کند", "۱۰۰ دکمه بی‌کاربرد دارد", "لوگویش ۱۲ رنگ دارد", "کپی دقیق رقیب است"),
    m1Correct = 0,
    m1HintEn = "People buy outcomes and relief, not complexity.",
    m1HintFa = "مشتری دنبال حل مشکل و نتیجه است، نه پیچیدگی.",
    m2TitleEn = "Offer Launch Order", m2TitleFa = "مراحل ارائه محصول",
    stepsEn = listOf("Interview 5 target customers", "Define the core value promise", "Set clear value-based pricing", "Deliver & measure retention"),
    stepsFa = listOf("گفتگو با ۵ مشتری هدف", "تعریف وعده ارزش اصلی", "تعیین قیمت‌گذاری شفاف", "ارائه و سنجش رضایت مشتری")
)

internal fun entrepreneurshipWorld() = quickSkillWorld(
    id = SkillId.ENTREPRENEURSHIP,
    titleEn = "Entrepreneurship", titleFa = "کارآفرینی",
    worldNameEn = "Launchpad Garage", worldNameFa = "گاراژ استارتاپ",
    taglineEn = "MVPs, rapid experiments, and fearless pivots.",
    taglineFa = "ساخت MVP، آزمایش سریع و رشد هوشمند.",
    primary = LimeGreen, secondary = CoralOrange,
    backdrop = WorldBackdropType.CYBER_CODE,
    m1TitleEn = "MVP Mindset", m1TitleFa = "ذهنیت MVP",
    m1PromptEn = "What is the smartest goal of a Minimum Viable Product (MVP)?",
    m1PromptFa = "هوشمندانه‌ترین هدف ساخت محصول اولیه حداقلی (MVP) چیست؟",
    m1OptionsEn = listOf("Spend 3 years building before showing anyone", "Test your riskiest assumption fast with real users", "Design marble office desks", "Hide your idea from everyone"),
    m1OptionsFa = listOf("۳ سال ساخت مخفیانه بدون نمایش به کسی", "تست سریع فرضیه اصلی با کاربران واقعی", "خرید میزهای لوکس اداری", "پنهان کردن ایده از همه"),
    m1Correct = 1,
    m1HintEn = "Learn fast with minimum wasted time!",
    m1HintFa = "سریع یاد بگیر بدون اتلاف وقت و هزینه.",
    m2TitleEn = "Startup Sprint", m2TitleFa = "اسپرینت استارتاپ",
    stepsEn = listOf("Spot a real user frustration", "Build the tiniest testable prototype", "Put it in users' hands", "Iterate from honest feedback"),
    stepsFa = listOf("کشف یک درد یا نیاز واقعی", "ساخت ساده‌ترین نمونه قابل تست", "قرار دادن در دست کاربران واقعی", "اصلاح سریع بر اساس بازخورد")
)

internal fun productivityWorld() = quickSkillWorld(
    id = SkillId.PRODUCTIVITY,
    titleEn = "Productivity", titleFa = "بهره‌وری",
    worldNameEn = "Focus Flow Station", worldNameFa = "ایستگاه تمرکز عمیق",
    taglineEn = "Deep work sprints, energy management, and zero burnout.",
    taglineFa = "کار عمیق، مدیریت انرژی و خداحافظی با اهمال‌کاری.",
    primary = SkyBlue, secondary = LimeGreen,
    backdrop = WorldBackdropType.CYBER_CODE,
    m1TitleEn = "2-Minute Rule", m1TitleFa = "قانون ۲ دقیقه",
    m1PromptEn = "When facing a scary big project, how do you beat procrastination?",
    m1PromptFa = "در برابر یک پروژه بزرگ و ترسناک چطور بر اهمال‌کاری غلبه کنیم؟",
    m1OptionsEn = listOf("Wait for magical motivation next week", "Shrink step 1 to a tiny 2-minute action", "Open 25 browser tabs", "Rewrite your to-do list 10 times"),
    m1OptionsFa = listOf("صبر کردن برای انگیزه جادویی هفته بعد", "کوچک کردن قدم اول به یک کار ۲ دقیقه‌ای", "باز کردن ۲۵ تب مرورگر", "بازنویسی ۱۰ باره لیست کارها"),
    m1Correct = 1,
    m1HintEn = "Action creates motivation—just start tiny.",
    m1HintFa = "شروع کوچک خودش موتور انگیزه رو روشن می‌کنه.",
    m2TitleEn = "Deep Work Block", m2TitleFa = "ساختار کار عمیق",
    stepsEn = listOf("Pick ONE clear priority task", "Silence notifications & set 25m timer", "Work deeply without task-switching", "Take a 5m stretch break"),
    stepsFa = listOf("انتخاب فقط یک اولویت روشن", "بستن اعلان‌ها و تنظیم تایمر ۲۵ دقیقه‌ای", "تمرکز کامل بدون پرش بین کارها", "۵ دقیقه استراحت و کشش بدن")
)

internal fun otherSkillsWorld() = quickSkillWorld(
    id = SkillId.OTHER_SKILLS,
    titleEn = "Other Skills", titleFa = "سایر مهارت‌ها",
    worldNameEn = "Wildcard Sandbox", worldNameFa = "جعبه شن آزاد",
    taglineEn = "Meta-learning, memory tricks, and custom quests.",
    taglineFa = "فراگیری سریع، تقویت حافظه و مهارت‌های شخصی.",
    primary = SunnyYellow, secondary = LimeGreen,
    backdrop = WorldBackdropType.DESIGN_STUDIO,
    m1TitleEn = "Active Recall", m1TitleFa = "بازیابی فعال",
    m1PromptEn = "Which study method builds 2x stronger long-term memory?",
    m1PromptFa = "کدام روش یادگیری حافظه بلندمدت را دو برابر قوی‌تر می‌سازد؟",
    m1OptionsEn = listOf("Re-reading highlights passively 5 times", "Closing the book and testing yourself from memory", "Copying text word for word", "Cramming at 3 AM"),
    m1OptionsFa = listOf("روخوانی منفعلانه جزوه برای ۵ بار", "بستن کتاب و امتحان گرفتن از خودت", "رونویسی کلمه‌به‌کلمه متن", "شب امتحانی تا ۳ صبح"),
    m1Correct = 1,
    m1HintEn = "Retrieving info forces your brain to strengthen neural pathways.",
    m1HintFa = "تلاش مغز برای به یاد آوردن، مسیرهای عصبی را محکم می‌کند.",
    m2TitleEn = "Learn Anything Fast", m2TitleFa = "یادگیری سریع هر مهارت",
    stepsEn = listOf("Break skill into sub-skills", "Learn just enough to self-correct", "Remove distractions from environment", "Practice deliberately for 15m daily"),
    stepsFa = listOf("شکستن مهارت به زیرمهارت‌های کوچک", "یادگیری پایه برای اصلاح اشتباهات خود", "حذف عوامل حواس‌پرتی از محیط", "تمرین آگاهانه روزی ۱۵ دقیقه")
)

private fun quickSkillWorld(
    id: SkillId,
    titleEn: String, titleFa: String,
    worldNameEn: String, worldNameFa: String,
    taglineEn: String, taglineFa: String,
    primary: androidx.compose.ui.graphics.Color,
    secondary: androidx.compose.ui.graphics.Color,
    backdrop: WorldBackdropType,
    m1TitleEn: String, m1TitleFa: String,
    m1PromptEn: String, m1PromptFa: String,
    m1OptionsEn: List<String>, m1OptionsFa: List<String>,
    m1Correct: Int,
    m1HintEn: String, m1HintFa: String,
    m2TitleEn: String, m2TitleFa: String,
    stepsEn: List<String>, stepsFa: List<String>
): SkillWorld {
    val prefix = id.id.take(3)
    return SkillWorld(
        id = id,
        titleEn = titleEn, titleFa = titleFa,
        worldNameEn = worldNameEn, worldNameFa = worldNameFa,
        taglineEn = taglineEn, taglineFa = taglineFa,
        primaryAccent = primary, secondaryAccent = secondary,
        backdropType = backdrop,
        levels = listOf(
            SkillLevel(
                levelNumber = 1, code = "01",
                titleEn = "THE SPARK", titleFa = "جرقه اول",
                descriptionEn = "Unlock the core mindset of $titleEn.",
                descriptionFa = "ذهنیت و اصول پایه $titleFa رو باز کن.",
                missions = listOf(
                    MissionDef(
                        id = "${prefix}_l1_m1", skillId = id, levelNumber = 1, orderIndex = 0,
                        titleEn = m1TitleEn, titleFa = m1TitleFa,
                        xpReward = 65, durationMinutes = 3, format = MissionFormat.MULTIPLE_CHOICE,
                        areIntroEn = "Let's level up your $titleEn instincts!",
                        areIntroFa = "بیا غریزه $titleFa رو تقویت کنیم!",
                        challenge = MissionChallenge.MultipleChoice(
                            promptEn = m1PromptEn, promptFa = m1PromptFa,
                            optionsEn = m1OptionsEn, optionsFa = m1OptionsFa,
                            correctIndex = m1Correct,
                            hintEn = m1HintEn, hintFa = m1HintFa,
                            explanationEn = m1HintEn, explanationFa = m1HintFa
                        )
                    ),
                    MissionDef(
                        id = "${prefix}_l1_m2", skillId = id, levelNumber = 1, orderIndex = 1,
                        titleEn = m2TitleEn, titleFa = m2TitleFa,
                        xpReward = 75, durationMinutes = 4, format = MissionFormat.SEQUENCE_ORDER,
                        areIntroEn = "Put the pro workflow in order—no shortcuts!",
                        areIntroFa = "مراحل حرفه‌ای رو به ترتیب درست بچین!",
                        challenge = MissionChallenge.SequenceOrder(
                            promptEn = "Arrange these 4 steps in the smartest sequence:",
                            promptFa = "این ۴ مرحله را به ترتیب درست بچین:",
                            stepsEn = stepsEn, stepsFa = stepsFa,
                            hintEn = "Preparation -> execution -> refinement.",
                            hintFa = "آماده‌سازی -> اجرا -> اصلاح نهایی."
                        )
                    )
                )
            ),
            SkillLevel(
                levelNumber = 2, code = "02",
                titleEn = "ACTION BOSS", titleFa = "چالش عملی",
                descriptionEn = "Take what you learned into the real world.",
                descriptionFa = "چیزی که یاد گرفتی رو در دنیای واقعی اجرا کن.",
                missions = listOf(
                    MissionDef(
                        id = "${prefix}_l2_boss", skillId = id, levelNumber = 2, orderIndex = 0,
                        titleEn = "BOSS: 10-Min Quest", titleFa = "غول آخر: مأموریت ۱۰ دقیقه‌ای",
                        xpReward = 135, durationMinutes = 10, isBoss = true, format = MissionFormat.PRACTICAL_BOSS,
                        areIntroEn = "Real skills happen off-screen too. Show me what you've got!",
                        areIntroFa = "مهارت واقعی بیرون صفحه گوشی ساخته می‌شه. نشونم بده!",
                        challenge = MissionChallenge.PracticalBoss(
                            promptEn = "Complete a focused 10-minute $titleEn sprint today:",
                            promptFa = "امروز یک تمرین متمرکز ۱۰ دقیقه‌ای در $titleFa انجام بده:",
                            checklistEn = listOf(
                                "Set a 10-minute timer with zero distractions",
                                "Apply the core rule from Mission 1",
                                "Save or write down one concrete result"
                            ),
                            checklistFa = listOf(
                                "تنظیم تایمر ۱۰ دقیقه‌ای بدون حواس‌پرتی",
                                "اجرای نکته کلیدی مأموریت اول",
                                "ثبت یک نتیجه ملموس و واقعی"
                            ),
                            reflectionPromptEn = "What was your biggest win from this sprint?",
                            reflectionPromptFa = "بهترین دستاوردت از این تمرین چی بود؟"
                        )
                    )
                )
            )
        )
    )
}
