package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffects
import com.example.data.AreCatalog
import com.example.data.AreDatabase
import com.example.data.AreRepository
import com.example.data.MissionCompletionEntity
import com.example.data.MissionCompletionResult
import com.example.data.UserProfileEntity
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.DailyChallengeDef
import com.example.model.MissionDef
import com.example.model.SkillId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

data class AreUiState(
    val isLoaded: Boolean = false,
    val profile: UserProfileEntity = UserProfileEntity(),
    val level: Int = 1,
    val levelProgress: Float = 0f,
    val xpIntoLevel: Int = 0,
    val xpForLevelSpan: Int = 100,
    val selectedSkills: List<SkillId> = emptyList(),
    val missionCompletions: Map<String, MissionCompletionEntity> = emptyMap(),
    val unlockedAchievements: Set<String> = emptySet(),
    val todayChallenge: DailyChallengeDef = AreCatalog.dailyChallenges.first(),
    val isTodayChallengeDone: Boolean = false,
    val lastCompletionResult: MissionCompletionResult? = null,
    val transientToast: String? = null
)

class AreViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AreRepository(AreDatabase.getInstance(application).areDao())
    private val lastCompletion = MutableStateFlow<MissionCompletionResult?>(null)
    private val transientToast = MutableStateFlow<String?>(null)
    private val initialized = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            repository.ensureInitialized()
            initialized.value = true
        }
    }

    val uiState: StateFlow<AreUiState> = combine(
        repository.profileFlow,
        repository.selectedSkillsFlow,
        repository.missionCompletionsFlow,
        repository.unlockedAchievementsFlow,
        repository.dailyRecordsFlow,
        lastCompletion,
        transientToast,
        initialized
    ) { values ->
        val profile = values[0] as UserProfileEntity
        @Suppress("UNCHECKED_CAST")
        val selected = values[1] as List<SkillId>
        @Suppress("UNCHECKED_CAST")
        val completions = values[2] as Map<String, MissionCompletionEntity>
        @Suppress("UNCHECKED_CAST")
        val achievements = values[3] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val dailyDays = values[4] as Set<Long>
        val completionRes = values[5] as MissionCompletionResult?
        val toast = values[6] as String?
        val ready = values[7] as Boolean

        val level = AreRepository.levelForXp(profile.totalXp)
        val currThreshold = AreRepository.xpThresholdForLevel(level)
        val nextThreshold = AreRepository.xpThresholdForLevel(level + 1)
        val today = LocalDate.now().toEpochDay()
        val todayChallenge = AreCatalog.dailyChallengeForEpochDay(today, selected.toSet())

        SoundEffects.updateAmbientMusic(profile.musicEnabled)

        AreUiState(
            isLoaded = ready,
            profile = profile,
            level = level,
            levelProgress = AreRepository.progressWithinLevel(profile.totalXp),
            xpIntoLevel = (profile.totalXp - currThreshold).coerceAtLeast(0),
            xpForLevelSpan = (nextThreshold - currThreshold).coerceAtLeast(100),
            selectedSkills = selected,
            missionCompletions = completions,
            unlockedAchievements = achievements,
            todayChallenge = todayChallenge,
            isTodayChallengeDone = today in dailyDays,
            lastCompletionResult = completionRes,
            transientToast = toast
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AreUiState()
    )

    fun markIntroSeen() {
        viewModelScope.launch {
            repository.updateProfile { it.copy(hasSeenIntro = true) }
        }
    }

    fun replayIntro() {
        viewModelScope.launch {
            repository.updateProfile { it.copy(hasSeenIntro = false) }
        }
    }

    fun finishOnboarding(skills: Set<SkillId>, dailyMinutes: Int) {
        viewModelScope.launch {
            val finalSkills = skills.ifEmpty { setOf(SkillId.GRAPHIC_DESIGN, SkillId.CODING) }
            repository.setSelectedSkills(finalSkills)
            repository.updateProfile {
                it.copy(
                    hasSeenIntro = true,
                    hasCompletedOnboarding = true,
                    dailyGoalMinutes = dailyMinutes
                )
            }
        }
    }

    fun skipOnboarding() {
        viewModelScope.launch {
            if (uiState.value.selectedSkills.isEmpty()) {
                repository.setSelectedSkills(setOf(SkillId.GRAPHIC_DESIGN, SkillId.CODING, SkillId.ENGLISH))
            }
            repository.updateProfile {
                it.copy(hasSeenIntro = true, hasCompletedOnboarding = true)
            }
        }
    }

    fun toggleSkill(skillId: SkillId) {
        viewModelScope.launch {
            SoundEffects.playTap(uiState.value.profile.soundEnabled)
            repository.toggleSkillSelection(skillId)
        }
    }

    fun completeMission(mission: MissionDef, stars: Int, reflectionNote: String = "") {
        viewModelScope.launch {
            val todayChallenge = uiState.value.todayChallenge
            val matchedDailyId = if (mission.id == todayChallenge.missionId) todayChallenge.id else null
            val res = repository.completeMission(mission, stars, reflectionNote, matchedDailyId)
            lastCompletion.value = res
            if (res.newLevel > res.oldLevel) {
                SoundEffects.playLevelUp(uiState.value.profile.soundEnabled)
            } else {
                SoundEffects.playCorrect(uiState.value.profile.soundEnabled)
            }
        }
    }

    fun dismissCelebration() {
        lastCompletion.value = null
    }

    fun setNickname(nickname: String) {
        val clean = nickname.trim().take(24)
        if (clean.isEmpty()) return
        viewModelScope.launch {
            repository.updateProfile { it.copy(nickname = clean) }
        }
    }

    fun setLanguage(isPersian: Boolean) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(isPersian = isPersian) }
        }
    }

    fun setDarkTheme(isDark: Boolean) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(isDarkTheme = isDark) }
        }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(soundEnabled = enabled) }
        }
    }

    fun setMusicEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(musicEnabled = enabled) }
        }
    }

    fun setDailyGoal(minutes: Int) {
        viewModelScope.launch {
            repository.updateProfile { it.copy(dailyGoalMinutes = minutes) }
        }
    }

    fun selectEvolutionStage(stage: AreEvolutionStage) {
        if (uiState.value.level < stage.requiredLevel) return
        viewModelScope.launch {
            SoundEffects.playTap(uiState.value.profile.soundEnabled)
            repository.updateProfile { it.copy(selectedEvolutionId = stage.id) }
        }
    }

    fun selectAccessory(accessory: AreAccessory) {
        if (uiState.value.level < accessory.requiredLevel) return
        viewModelScope.launch {
            SoundEffects.playTap(uiState.value.profile.soundEnabled)
            repository.updateProfile { it.copy(selectedAccessoryId = accessory.id) }
        }
    }

    suspend fun exportBackup(): String = repository.exportBackupJson()

    fun importBackup(rawJson: String, successMsg: String, errorMsg: String) {
        viewModelScope.launch {
            val ok = repository.importBackupJson(rawJson)
            transientToast.value = if (ok) successMsg else errorMsg
        }
    }

    fun showMessage(message: String) {
        transientToast.value = message
    }

    fun clearMessage() {
        transientToast.value = null
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }

    override fun onCleared() {
        super.onCleared()
        SoundEffects.updateAmbientMusic(false)
    }
}
