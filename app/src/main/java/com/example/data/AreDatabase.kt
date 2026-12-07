package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val nickname: String = "PlayerOne",
    val totalXp: Int = 0,
    val streakDays: Int = 0,
    val lastActiveEpochDay: Long = 0L,
    val dailyGoalMinutes: Int = 10,
    val hasSeenIntro: Boolean = false,
    val hasCompletedOnboarding: Boolean = false,
    val isPersian: Boolean = false,
    val isDarkTheme: Boolean = true,
    val soundEnabled: Boolean = true,
    val musicEnabled: Boolean = false,
    val selectedEvolutionId: String = "rookie_hoodie",
    val selectedAccessoryId: String = "none",
    val dailyChallengesCompletedCount: Int = 0
)

@Entity(tableName = "selected_skills")
data class SelectedSkillEntity(
    @PrimaryKey val skillId: String,
    val addedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "mission_completions")
data class MissionCompletionEntity(
    @PrimaryKey val missionId: String,
    val skillId: String,
    val stars: Int,
    val completedAtMillis: Long = System.currentTimeMillis(),
    val reflectionNote: String = ""
)

@Entity(tableName = "achievement_unlocks")
data class AchievementUnlockEntity(
    @PrimaryKey val achievementId: String,
    val unlockedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "daily_challenge_records")
data class DailyChallengeRecordEntity(
    @PrimaryKey val epochDay: Long,
    val challengeId: String,
    val completedAtMillis: Long = System.currentTimeMillis()
)

@Dao
interface AreDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getProfileOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: UserProfileEntity)

    @Query("SELECT * FROM selected_skills ORDER BY addedAtMillis ASC")
    fun observeSelectedSkills(): Flow<List<SelectedSkillEntity>>

    @Query("SELECT * FROM selected_skills ORDER BY addedAtMillis ASC")
    suspend fun getSelectedSkillsOnce(): List<SelectedSkillEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSelectedSkill(entity: SelectedSkillEntity)

    @Query("DELETE FROM selected_skills WHERE skillId = :skillId")
    suspend fun deleteSelectedSkill(skillId: String)

    @Query("DELETE FROM selected_skills")
    suspend fun clearSelectedSkills()

    @Query("SELECT * FROM mission_completions")
    fun observeMissionCompletions(): Flow<List<MissionCompletionEntity>>

    @Query("SELECT * FROM mission_completions")
    suspend fun getMissionCompletionsOnce(): List<MissionCompletionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMissionCompletion(entity: MissionCompletionEntity)

    @Query("DELETE FROM mission_completions")
    suspend fun clearMissionCompletions()

    @Query("SELECT * FROM achievement_unlocks")
    fun observeAchievements(): Flow<List<AchievementUnlockEntity>>

    @Query("SELECT * FROM achievement_unlocks")
    suspend fun getAchievementsOnce(): List<AchievementUnlockEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAchievement(entity: AchievementUnlockEntity)

    @Query("DELETE FROM achievement_unlocks")
    suspend fun clearAchievements()

    @Query("SELECT * FROM daily_challenge_records")
    fun observeDailyRecords(): Flow<List<DailyChallengeRecordEntity>>

    @Query("SELECT * FROM daily_challenge_records")
    suspend fun getDailyRecordsOnce(): List<DailyChallengeRecordEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyRecord(entity: DailyChallengeRecordEntity)

    @Query("DELETE FROM daily_challenge_records")
    suspend fun clearDailyRecords()
}

@Database(
    entities = [
        UserProfileEntity::class,
        SelectedSkillEntity::class,
        MissionCompletionEntity::class,
        AchievementUnlockEntity::class,
        DailyChallengeRecordEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AreDatabase : RoomDatabase() {
    abstract fun areDao(): AreDao

    companion object {
        @Volatile
        private var INSTANCE: AreDatabase? = null

        fun getInstance(context: Context): AreDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AreDatabase::class.java,
                    "are_game_universe.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
