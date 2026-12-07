package com.example.data

import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.MissionDef
import com.example.model.SkillId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate

data class MissionCompletionResult(
    val xpGained: Int,
    val oldLevel: Int,
    val newLevel: Int,
    val newlyUnlockedBadges: List<String>,
    val isFirstTime: Boolean
)

class AreRepository(private val dao: AreDao) {

    val profileFlow: Flow<UserProfileEntity> = dao.observeProfile().map { it ?: UserProfileEntity() }
    val selectedSkillsFlow: Flow<List<SkillId>> = dao.observeSelectedSkills().map { list ->
        list.map { SkillId.fromId(it.skillId) }
    }
    val missionCompletionsFlow: Flow<Map<String, MissionCompletionEntity>> =
        dao.observeMissionCompletions().map { list -> list.associateBy { it.missionId } }
    val unlockedAchievementsFlow: Flow<Set<String>> =
        dao.observeAchievements().map { list -> list.map { it.achievementId }.toSet() }
    val dailyRecordsFlow: Flow<Set<Long>> =
        dao.observeDailyRecords().map { list -> list.map { it.epochDay }.toSet() }

    suspend fun ensureInitialized() {
        if (dao.getProfileOnce() == null) {
            dao.upsertProfile(UserProfileEntity())
        }
    }

    suspend fun updateProfile(transform: (UserProfileEntity) -> UserProfileEntity) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(transform(current))
    }

    suspend fun toggleSkillSelection(skillId: SkillId) {
        val current = dao.getSelectedSkillsOnce().map { it.skillId }.toSet()
        if (skillId.id in current) {
            dao.deleteSelectedSkill(skillId.id)
        } else {
            dao.insertSelectedSkill(SelectedSkillEntity(skillId = skillId.id))
            evaluateExplorerBadge()
        }
    }

    suspend fun setSelectedSkills(skills: Set<SkillId>) {
        dao.clearSelectedSkills()
        skills.forEachIndexed { index, skill ->
            dao.insertSelectedSkill(
                SelectedSkillEntity(
                    skillId = skill.id,
                    addedAtMillis = System.currentTimeMillis() + index
                )
            )
        }
        evaluateExplorerBadge()
    }

    private suspend fun evaluateExplorerBadge() {
        val count = dao.getSelectedSkillsOnce().size
        if (count >= 3) {
            unlockAchievementWithBonus("skill_explorer")
        }
    }

    private suspend fun unlockAchievementWithBonus(achievementId: String): Boolean {
        val existing = dao.getAchievementsOnce().any { it.achievementId == achievementId }
        if (existing) return false
        dao.insertAchievement(AchievementUnlockEntity(achievementId = achievementId))
        val bonus = AreCatalog.achievements.firstOrNull { it.id == achievementId }?.xpBonus ?: 0
        if (bonus > 0) {
            val prof = dao.getProfileOnce() ?: UserProfileEntity()
            dao.upsertProfile(prof.copy(totalXp = prof.totalXp + bonus))
        }
        return true
    }

    suspend fun completeMission(
        mission: MissionDef,
        stars: Int,
        reflectionNote: String = "",
        todayChallengeIdIfMatched: String? = null
    ): MissionCompletionResult {
        val profileBefore = dao.getProfileOnce() ?: UserProfileEntity()
        val oldLevel = levelForXp(profileBefore.totalXp)
        val existingMission = dao.getMissionCompletionsOnce().firstOrNull { it.missionId == mission.id }
        val isFirstTime = existingMission == null

        val baseXp = if (isFirstTime) mission.xpReward else 20
        val bestStars = maxOf(existingMission?.stars ?: 0, stars.coerceIn(1, 3))
        dao.insertMissionCompletion(
            MissionCompletionEntity(
                missionId = mission.id,
                skillId = mission.skillId.id,
                stars = bestStars,
                reflectionNote = reflectionNote.ifBlank { existingMission?.reflectionNote ?: "" }
            )
        )

        val today = LocalDate.now().toEpochDay()
        val updatedStreak = when {
            profileBefore.lastActiveEpochDay == today -> maxOf(1, profileBefore.streakDays)
            profileBefore.lastActiveEpochDay == today - 1L -> profileBefore.streakDays + 1
            else -> 1
        }

        var dailyCount = profileBefore.dailyChallengesCompletedCount
        if (todayChallengeIdIfMatched != null) {
            val alreadyDoneToday = dao.getDailyRecordsOnce().any { it.epochDay == today }
            if (!alreadyDoneToday) {
                dao.insertDailyRecord(DailyChallengeRecordEntity(epochDay = today, challengeId = todayChallengeIdIfMatched))
                dailyCount += 1
            }
        }

        var updatedXp = profileBefore.totalXp + baseXp
        val unlockedNow = mutableListOf<String>()

        // Evaluate achievements
        val allDone = dao.getMissionCompletionsOnce()
        val candidates = buildList {
            if (allDone.isNotEmpty()) add("first_mission")
            if (dao.getSelectedSkillsOnce().size >= 3) add("skill_explorer")
            if (mission.id == "gd_l2_m1") add("color_bandit")
            if (updatedStreak >= 5) add("streak_5")
            if (dailyCount >= 3) add("challenge_crusher")
            if (mission.isBoss) add("creative_beast")
            if (allDone.size >= 12) add("are_legend")
        }

        for (badgeId in candidates) {
            val already = dao.getAchievementsOnce().any { it.achievementId == badgeId }
            if (!already) {
                dao.insertAchievement(AchievementUnlockEntity(achievementId = badgeId))
                val bonus = AreCatalog.achievements.firstOrNull { it.id == badgeId }?.xpBonus ?: 0
                updatedXp += bonus
                unlockedNow.add(badgeId)
            }
        }

        val newLevel = levelForXp(updatedXp)
        val highestEvo = AreEvolutionStage.highestUnlockedForLevel(newLevel)
        val currentEvo = AreEvolutionStage.fromId(profileBefore.selectedEvolutionId)
        val finalEvo = if (newLevel > oldLevel && highestEvo.requiredLevel > currentEvo.requiredLevel) {
            highestEvo.id
        } else {
            profileBefore.selectedEvolutionId
        }

        dao.upsertProfile(
            profileBefore.copy(
                totalXp = updatedXp,
                streakDays = updatedStreak,
                lastActiveEpochDay = today,
                dailyChallengesCompletedCount = dailyCount,
                selectedEvolutionId = finalEvo
            )
        )

        return MissionCompletionResult(
            xpGained = updatedXp - profileBefore.totalXp,
            oldLevel = oldLevel,
            newLevel = newLevel,
            newlyUnlockedBadges = unlockedNow,
            isFirstTime = isFirstTime
        )
    }

    suspend fun exportBackupJson(): String {
        val profile = dao.getProfileOnce() ?: UserProfileEntity()
        val skills = dao.getSelectedSkillsOnce()
        val missions = dao.getMissionCompletionsOnce()
        val badges = dao.getAchievementsOnce()
        val dailies = dao.getDailyRecordsOnce()

        return JSONObject().apply {
            put("version", 1)
            put("profile", JSONObject().apply {
                put("nickname", profile.nickname)
                put("totalXp", profile.totalXp)
                put("streakDays", profile.streakDays)
                put("lastActiveEpochDay", profile.lastActiveEpochDay)
                put("dailyGoalMinutes", profile.dailyGoalMinutes)
                put("hasSeenIntro", profile.hasSeenIntro)
                put("hasCompletedOnboarding", profile.hasCompletedOnboarding)
                put("isPersian", profile.isPersian)
                put("isDarkTheme", profile.isDarkTheme)
                put("soundEnabled", profile.soundEnabled)
                put("musicEnabled", profile.musicEnabled)
                put("selectedEvolutionId", profile.selectedEvolutionId)
                put("selectedAccessoryId", profile.selectedAccessoryId)
                put("dailyChallengesCompletedCount", profile.dailyChallengesCompletedCount)
            })
            put("skills", JSONArray(skills.map { it.skillId }))
            put("missions", JSONArray().apply {
                missions.forEach { m ->
                    put(JSONObject().apply {
                        put("missionId", m.missionId)
                        put("skillId", m.skillId)
                        put("stars", m.stars)
                        put("completedAtMillis", m.completedAtMillis)
                        put("reflectionNote", m.reflectionNote)
                    })
                }
            })
            put("badges", JSONArray(badges.map { it.achievementId }))
            put("dailies", JSONArray().apply {
                dailies.forEach { d ->
                    put(JSONObject().apply {
                        put("epochDay", d.epochDay)
                        put("challengeId", d.challengeId)
                    })
                }
            })
        }.toString(2)
    }

    suspend fun importBackupJson(rawJson: String): Boolean {
        return try {
            val root = JSONObject(rawJson)
            val p = root.getJSONObject("profile")
            val newProfile = UserProfileEntity(
                id = 1,
                nickname = p.optString("nickname", "PlayerOne").take(24).ifBlank { "PlayerOne" },
                totalXp = p.optInt("totalXp", 0).coerceAtLeast(0),
                streakDays = p.optInt("streakDays", 0).coerceAtLeast(0),
                lastActiveEpochDay = p.optLong("lastActiveEpochDay", 0L),
                dailyGoalMinutes = p.optInt("dailyGoalMinutes", 10),
                hasSeenIntro = p.optBoolean("hasSeenIntro", true),
                hasCompletedOnboarding = p.optBoolean("hasCompletedOnboarding", true),
                isPersian = p.optBoolean("isPersian", false),
                isDarkTheme = p.optBoolean("isDarkTheme", true),
                soundEnabled = p.optBoolean("soundEnabled", true),
                musicEnabled = p.optBoolean("musicEnabled", false),
                selectedEvolutionId = AreEvolutionStage.fromId(p.optString("selectedEvolutionId")).id,
                selectedAccessoryId = AreAccessory.fromId(p.optString("selectedAccessoryId")).id,
                dailyChallengesCompletedCount = p.optInt("dailyChallengesCompletedCount", 0)
            )
            dao.upsertProfile(newProfile)

            dao.clearSelectedSkills()
            val skillsArr = root.optJSONArray("skills") ?: JSONArray()
            for (i in 0 until skillsArr.length()) {
                val sid = SkillId.fromId(skillsArr.getString(i))
                dao.insertSelectedSkill(SelectedSkillEntity(sid.id))
            }

            dao.clearMissionCompletions()
            val missionsArr = root.optJSONArray("missions") ?: JSONArray()
            for (i in 0 until missionsArr.length()) {
                val mo = missionsArr.getJSONObject(i)
                dao.insertMissionCompletion(
                    MissionCompletionEntity(
                        missionId = mo.getString("missionId"),
                        skillId = mo.optString("skillId", SkillId.OTHER_SKILLS.id),
                        stars = mo.optInt("stars", 3).coerceIn(1, 3),
                        completedAtMillis = mo.optLong("completedAtMillis", System.currentTimeMillis()),
                        reflectionNote = mo.optString("reflectionNote", "")
                    )
                )
            }

            dao.clearAchievements()
            val badgesArr = root.optJSONArray("badges") ?: JSONArray()
            for (i in 0 until badgesArr.length()) {
                dao.insertAchievement(AchievementUnlockEntity(badgesArr.getString(i)))
            }

            dao.clearDailyRecords()
            val dailiesArr = root.optJSONArray("dailies") ?: JSONArray()
            for (i in 0 until dailiesArr.length()) {
                val d = dailiesArr.getJSONObject(i)
                dao.insertDailyRecord(DailyChallengeRecordEntity(d.getLong("epochDay"), d.getString("challengeId")))
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    suspend fun resetAllProgress() {
        val existing = dao.getProfileOnce()
        dao.clearSelectedSkills()
        dao.clearMissionCompletions()
        dao.clearAchievements()
        dao.clearDailyRecords()
        dao.upsertProfile(
            UserProfileEntity(
                isPersian = existing?.isPersian ?: false,
                isDarkTheme = existing?.isDarkTheme ?: true,
                soundEnabled = existing?.soundEnabled ?: true,
                musicEnabled = false
            )
        )
    }

    companion object {
        fun xpThresholdForLevel(level: Int): Int {
            if (level <= 1) return 0
            val n = level - 1
            return n * 100 + (n * (n - 1)) * 12
        }

        fun levelForXp(xp: Int): Int {
            var level = 1
            while (level < 99 && xp >= xpThresholdForLevel(level + 1)) {
                level++
            }
            return level
        }

        fun progressWithinLevel(xp: Int): Float {
            val lvl = levelForXp(xp)
            val start = xpThresholdForLevel(lvl)
            val end = xpThresholdForLevel(lvl + 1)
            val span = (end - start).coerceAtLeast(1)
            return ((xp - start).toFloat() / span).coerceIn(0f, 1f)
        }
    }
}
