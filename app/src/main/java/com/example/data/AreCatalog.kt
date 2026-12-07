package com.example.data

import com.example.model.AchievementDef
import com.example.model.DailyChallengeDef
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

object AreCatalog {

    val allWorlds: List<SkillWorld> by lazy {
        listOf(
            graphicDesignWorld(),
            codingWorld(),
            photographyWorld(),
            englishWorld(),
            musicWorld(),
            videoEditingWorld(),
            drawingWorld(),
            writingWorld(),
            publicSpeakingWorld(),
            cookingWorld(),
            businessWorld(),
            entrepreneurshipWorld(),
            productivityWorld(),
            otherSkillsWorld()
        )
    }

    fun getWorld(skillId: SkillId): SkillWorld =
        allWorlds.firstOrNull { it.id == skillId } ?: allWorlds.first()

    fun getMission(missionId: String): MissionDef? =
        allWorlds.asSequence().flatMap { it.levels }.flatMap { it.missions }
            .firstOrNull { it.id == missionId }

    val achievements: List<AchievementDef> = listOf(
        AchievementDef(
            id = "first_mission",
            titleEn = "First Mission",
            titleFa = "اولین مأموریت",
            descriptionEn = "Complete your very first mission in any Skill World.",
            descriptionFa = "اولین مأموریتت رو در هر دنیای مهارتی تکمیل کن.",
            xpBonus = 50,
            badgeColor = LimeGreen
        ),
        AchievementDef(
            id = "skill_explorer",
            titleEn = "Skill Explorer",
            titleFa = "کاشف مهارت",
            descriptionEn = "Join at least 3 different Skill Worlds.",
            descriptionFa = "حداقل به ۳ دنیای مهارتی مختلف بپیوند.",
            xpBonus = 75,
            badgeColor = SkyBlue
        ),
        AchievementDef(
            id = "color_bandit",
            titleEn = "Color Bandit",
            titleFa = "راهزن رنگ‌ها",
            descriptionEn = "Master the Color Bandit duel in Graphic Design.",
            descriptionFa = "چالش راهزن رنگ‌ها رو در طراحی گرافیک فتح کن.",
            xpBonus = 100,
            badgeColor = CoralOrange
        ),
        AchievementDef(
            id = "streak_5",
            titleEn = "5-Day Streak",
            titleFa = "زنجیره ۵ روزه",
            descriptionEn = "Keep your daily learning streak alive for 5 days.",
            descriptionFa = "زنجیره یادگیری روزانه رو ۵ روز پشت سر هم حفظ کن.",
            xpBonus = 150,
            badgeColor = SunnyYellow
        ),
        AchievementDef(
            id = "challenge_crusher",
            titleEn = "Challenge Crusher",
            titleFa = "شکارچی چالش‌ها",
            descriptionEn = "Complete 3 Today's Daily Challenges.",
            descriptionFa = "۳ چالش روزانه رو با موفقیت تموم کن.",
            xpBonus = 120,
            badgeColor = ElectricPurple
        ),
        AchievementDef(
            id = "creative_beast",
            titleEn = "Creative Beast",
            titleFa = "هیولای خلاق",
            descriptionEn = "Conquer any Boss Challenge across the ARE Universe.",
            descriptionFa = "یک چالش غول آخر رو در دنیای ARE شکست بده.",
            xpBonus = 180,
            badgeColor = CoralOrange
        ),
        AchievementDef(
            id = "are_legend",
            titleEn = "ARE Legend",
            titleFa = "افسانه ARE",
            descriptionEn = "Complete 12 missions and prove your unstoppable skill.",
            descriptionFa = "۱۲ مأموریت رو تموم کن و مهارت توقف‌ناپذیرت رو ثابت کن.",
            xpBonus = 300,
            badgeColor = SunnyYellow
        )
    )

    val dailyChallenges: List<DailyChallengeDef> = listOf(
        DailyChallengeDef(
            id = "daily_color_palette",
            skillId = SkillId.GRAPHIC_DESIGN,
            titleEn = "Complementary Color Duel",
            titleFa = "دوئل رنگ‌های مکمل",
            objectiveEn = "Pick the true complementary match for Electric Purple.",
            objectiveFa = "رنگ مکمل درست برای بنفش الکتریکی رو پیدا کن.",
            areQuoteEn = "Got 3 minutes? Let's test your designer eye!",
            areQuoteFa = "۳ دقیقه وقت داری؟ بیا چشم طراحت رو محک بزنیم!",
            durationMinutes = 3,
            xpReward = 80,
            missionId = "gd_l2_m1"
        ),
        DailyChallengeDef(
            id = "daily_english_words",
            skillId = SkillId.ENGLISH,
            titleEn = "Street Slang & Idioms",
            titleFa = "اصطلاحات کاربردی انگلیسی",
            objectiveEn = "Match 4 energetic English expressions with their meanings.",
            objectiveFa = "۴ اصطلاح پرانرژی انگلیسی رو به معنیشون وصل کن.",
            areQuoteEn = "Got 5 minutes? Prove your English flow.",
            areQuoteFa = "۵ دقیقه وقت داری؟ روانی انگلیسیت رو نشون بده.",
            durationMinutes = 5,
            xpReward = 85,
            missionId = "en_l1_m2"
        ),
        DailyChallengeDef(
            id = "daily_code_logic",
            skillId = SkillId.CODING,
            titleEn = "Bug Hunt Warmup",
            titleFa = "گرم‌کردن شکار باگ",
            objectiveEn = "Arrange a clean algorithm sequence in the right order.",
            objectiveFa = "مراحل یک الگوریتم تمیز رو به ترتیب درست بچین.",
            areQuoteEn = "Time to flex that cyber brain. No bugs allowed!",
            areQuoteFa = "وقتشه مغز دیجیتالت رو به کار بندازی. بدون باگ!",
            durationMinutes = 4,
            xpReward = 90,
            missionId = "cd_l1_m2"
        ),
        DailyChallengeDef(
            id = "daily_photo_frame",
            skillId = SkillId.PHOTOGRAPHY,
            titleEn = "Golden Hour Frame",
            titleFa = "کادر ساعت طلایی",
            objectiveEn = "Master the Rule of Thirds in 1 quick interactive round.",
            objectiveFa = "قانون یک‌سوم رو در یک مرحله سریع یاد بگیر.",
            areQuoteEn = "Snap the shot, steal the spotlight!",
            areQuoteFa = "کادر رو ببند و نور صحنه رو بدزد!",
            durationMinutes = 3,
            xpReward = 75,
            missionId = "ph_l1_m1"
        )
    )

    fun dailyChallengeForEpochDay(epochDay: Long, selectedSkills: Set<SkillId>): DailyChallengeDef {
        val matching = dailyChallenges.filter { it.skillId in selectedSkills }
        val pool = if (matching.isNotEmpty()) matching else dailyChallenges
        val idx = ((epochDay % pool.size) + pool.size).toInt() % pool.size
        return pool[idx]
    }
}
