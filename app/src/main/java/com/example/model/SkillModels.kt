package com.example.model

import androidx.compose.ui.graphics.Color

enum class SkillId(val id: String) {
    GRAPHIC_DESIGN("graphic_design"),
    CODING("coding"),
    PHOTOGRAPHY("photography"),
    VIDEO_EDITING("video_editing"),
    ENGLISH("english"),
    DRAWING("drawing"),
    MUSIC("music"),
    WRITING("writing"),
    PUBLIC_SPEAKING("public_speaking"),
    COOKING("cooking"),
    BUSINESS("business"),
    ENTREPRENEURSHIP("entrepreneurship"),
    PRODUCTIVITY("productivity"),
    OTHER_SKILLS("other_skills");

    companion object {
        fun fromId(id: String): SkillId = entries.find { it.id == id } ?: OTHER_SKILLS
    }
}

enum class AreExpression {
    IDLE,
    EXCITED,
    THINKING,
    CELEBRATING,
    SURPRISED,
    ENCOURAGING,
    LEVEL_UP,
    PEEKING,
    GAMING
}

enum class AreEvolutionStage(
    val id: String,
    val requiredLevel: Int,
    val titleEn: String,
    val titleFa: String,
    val subtitleEn: String,
    val subtitleFa: String
) {
    ROOKIE_HOODIE(
        id = "rookie_hoodie",
        requiredLevel = 1,
        titleEn = "Hoodie Rookie",
        titleFa = "تازه‌کار هودی‌پوش",
        subtitleEn = "Classic purple hoodie & mischievous grin",
        subtitleFa = "هودی بنفش کلاسیک و لبخند شیطون"
    ),
    STREET_SNEAKERS(
        id = "street_sneakers",
        requiredLevel = 5,
        titleEn = "Street Viper",
        titleFa = "افعی خیابونی",
        subtitleEn = "Chunky lime kicks & street cap",
        subtitleFa = "کتونی لیمویی و کلاه استریت"
    ),
    NEON_CYBER(
        id = "neon_cyber",
        requiredLevel = 10,
        titleEn = "Neon Phantom",
        titleFa = "شبح نئونی",
        subtitleEn = "Cyber shades & glowing neon hoodie",
        subtitleFa = "عینک سایبری و هودی درخشان نئونی"
    ),
    ROYAL_CREATOR(
        id = "royal_creator",
        requiredLevel = 20,
        titleEn = "Creative Beast",
        titleFa = "هیولای خلاق",
        subtitleEn = "Golden crown & electric aura",
        subtitleFa = "تاج طلایی و هاله الکتریکی"
    ),
    COSMIC_LEGEND(
        id = "cosmic_legend",
        requiredLevel = 50,
        titleEn = "ARE Legend",
        titleFa = "افسانه آره",
        subtitleEn = "Cosmic wings & legendary starlight",
        subtitleFa = "بال‌های کیهانی و درخشش افسانه‌ای"
    );

    companion object {
        fun highestUnlockedForLevel(level: Int): AreEvolutionStage {
            return entries.lastOrNull { level >= it.requiredLevel } ?: ROOKIE_HOODIE
        }

        fun fromId(id: String): AreEvolutionStage = entries.find { it.id == id } ?: ROOKIE_HOODIE
    }
}

enum class AreAccessory(
    val id: String,
    val requiredLevel: Int,
    val nameEn: String,
    val nameFa: String
) {
    NONE("none", 1, "Classic", "کلاسیک"),
    STREET_CAP("street_cap", 2, "Lime Cap", "کلاه لیمویی"),
    NEON_SHADES("neon_shades", 4, "Cyber Shades", "عینک نئونی"),
    STUDIO_HEADPHONES("headphones", 7, "Beat Cans", "هدفون استودیو"),
    CROWN("crown", 12, "Gold Crown", "تاج طلایی");

    companion object {
        fun fromId(id: String): AreAccessory = entries.find { it.id == id } ?: NONE
    }
}

enum class WorldBackdropType {
    DESIGN_STUDIO,
    CYBER_CODE,
    CREATIVE_STAGE
}

data class SkillWorld(
    val id: SkillId,
    val titleEn: String,
    val titleFa: String,
    val worldNameEn: String,
    val worldNameFa: String,
    val taglineEn: String,
    val taglineFa: String,
    val primaryAccent: Color,
    val secondaryAccent: Color,
    val backdropType: WorldBackdropType,
    val levels: List<SkillLevel>
)

data class SkillLevel(
    val levelNumber: Int,
    val code: String,
    val titleEn: String,
    val titleFa: String,
    val descriptionEn: String,
    val descriptionFa: String,
    val missions: List<MissionDef>
)

enum class MissionFormat {
    MULTIPLE_CHOICE,
    COLOR_BANDIT,
    PAIR_MATCH,
    SEQUENCE_ORDER,
    PRACTICAL_BOSS
}

data class MissionDef(
    val id: String,
    val skillId: SkillId,
    val levelNumber: Int,
    val orderIndex: Int,
    val titleEn: String,
    val titleFa: String,
    val xpReward: Int,
    val durationMinutes: Int,
    val isBoss: Boolean = false,
    val format: MissionFormat,
    val areIntroEn: String,
    val areIntroFa: String,
    val challenge: MissionChallenge
)

sealed interface MissionChallenge {
    data class MultipleChoice(
        val promptEn: String,
        val promptFa: String,
        val optionsEn: List<String>,
        val optionsFa: List<String>,
        val correctIndex: Int,
        val hintEn: String,
        val hintFa: String,
        val explanationEn: String,
        val explanationFa: String
    ) : MissionChallenge

    data class ColorBandit(
        val promptEn: String,
        val promptFa: String,
        val targetColorHex: Long,
        val targetColorNameEn: String,
        val targetColorNameFa: String,
        val paletteOptionsHex: List<Long>,
        val paletteNamesEn: List<String>,
        val paletteNamesFa: List<String>,
        val correctIndex: Int,
        val hintEn: String,
        val hintFa: String,
        val explanationEn: String,
        val explanationFa: String
    ) : MissionChallenge

    data class PairMatch(
        val promptEn: String,
        val promptFa: String,
        val pairs: List<PairItem>,
        val hintEn: String,
        val hintFa: String
    ) : MissionChallenge

    data class SequenceOrder(
        val promptEn: String,
        val promptFa: String,
        val stepsEn: List<String>,
        val stepsFa: List<String>,
        val hintEn: String,
        val hintFa: String
    ) : MissionChallenge

    data class PracticalBoss(
        val promptEn: String,
        val promptFa: String,
        val checklistEn: List<String>,
        val checklistFa: List<String>,
        val reflectionPromptEn: String,
        val reflectionPromptFa: String
    ) : MissionChallenge
}

data class PairItem(
    val id: String,
    val leftEn: String,
    val leftFa: String,
    val rightEn: String,
    val rightFa: String
)

data class AchievementDef(
    val id: String,
    val titleEn: String,
    val titleFa: String,
    val descriptionEn: String,
    val descriptionFa: String,
    val xpBonus: Int,
    val badgeColor: Color
)

data class DailyChallengeDef(
    val id: String,
    val skillId: SkillId,
    val titleEn: String,
    val titleFa: String,
    val objectiveEn: String,
    val objectiveFa: String,
    val areQuoteEn: String,
    val areQuoteFa: String,
    val durationMinutes: Int,
    val xpReward: Int,
    val missionId: String
)
