package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.DailyActivityEntity
import com.example.data.local.HistoryEntity
import com.example.data.local.LearnerPreferences
import com.example.data.local.LearnerStatsEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.NoteEntity
import com.example.data.local.PreferencesRepository
import com.example.data.local.SavedWordEntity
import com.example.data.local.SkillStatEntity
import com.example.data.local.ThemeMode
import com.example.data.model.AchievementBadge
import com.example.data.model.DailyMission
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.VocabItem
import com.example.data.repository.LearningRepository
import com.example.data.curriculum.VocabDatabase
import com.example.data.local.UpdateChecker
import com.example.data.local.UpdateStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val isReady: Boolean = false,
    val preferences: LearnerPreferences = LearnerPreferences(),
    val stats: LearnerStatsEntity = LearnerStatsEntity(),
    val lessonProgress: Map<String, LessonProgressEntity> = emptyMap(),
    val savedWords: List<SavedWordEntity> = emptyList(),
    val dueWords: List<SavedWordEntity> = emptyList(),
    val notes: List<NoteEntity> = emptyList(),
    val history: List<HistoryEntity> = emptyList(),
    val weeklyActivity: List<Pair<String, Int>> = emptyList(),
    val dailyActivityMap: Map<String, Int> = emptyMap(),
    val skillStats: List<SkillStatEntity> = emptyList(),
    val modules: List<ModuleInfo> = emptyList(),
    val completedLessonsCount: Int = 0,
    val completedModulesCount: Int = 0,
    val totalLessonsCount: Int = 0,
    val levelName: String = "Level 1 • Absolute Zero",
    val levelProgress: Float = 0f,
    val dailyWord: VocabItem? = null,
    val motivationBn: String = "",
    val badges: List<AchievementBadge> = emptyList(),
    val dailyMissions: List<DailyMission> = emptyList(),
    val strengths: List<String> = emptyList(),
    val weakAreas: List<String> = emptyList()
)

class MainViewModel(
    val repository: LearningRepository,
    val preferencesRepository: PreferencesRepository
) : ViewModel() {

    private val _vocabWords = MutableStateFlow<List<VocabItem>>(VocabDatabase.allWords)
    val vocabWords: StateFlow<List<VocabItem>> = _vocabWords.asStateFlow()

    private val _updateStatus = MutableStateFlow<UpdateStatus>(UpdateStatus.Idle)
    val updateStatus: StateFlow<UpdateStatus> = _updateStatus.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureInitialStatsAndGreeting()
            // Quiet one-shot update check only if a manifest URL is configured
            val manifestUrl = preferencesRepository.preferencesFlow.first().updateManifestUrl
            if (manifestUrl.isNotBlank()) {
                _updateStatus.value = UpdateStatus.Checking
                _updateStatus.value = UpdateChecker.checkForUpdates(manifestUrl)
            }
        }
    }

    fun ensureVocabLoaded(context: android.content.Context) {
        viewModelScope.launch {
            _vocabWords.value = VocabDatabase.ensureLoaded(context.applicationContext)
        }
    }

    fun checkForUpdates(manifestUrl: String? = null) {
        viewModelScope.launch {
            val url = manifestUrl ?: preferencesRepository.preferencesFlow.first().updateManifestUrl
            _updateStatus.value = UpdateStatus.Checking
            _updateStatus.value = UpdateChecker.checkForUpdates(url)
        }
    }

    fun saveUpdateManifestUrl(url: String) {
        viewModelScope.launch {
            preferencesRepository.setUpdateManifestUrl(url)
            if (url.isNotBlank()) {
                _updateStatus.value = UpdateStatus.Checking
                _updateStatus.value = UpdateChecker.checkForUpdates(url)
            } else {
                _updateStatus.value = UpdateStatus.NotConfigured
            }
        }
    }

    private data class PartA(
        val prefs: LearnerPreferences,
        val stats: LearnerStatsEntity,
        val progress: List<LessonProgressEntity>,
        val savedWords: List<SavedWordEntity>
    )

    private data class PartB(
        val notes: List<NoteEntity>,
        val history: List<HistoryEntity>,
        val daily: List<DailyActivityEntity>,
        val skills: List<SkillStatEntity>
    )

    val uiState: StateFlow<MainUiState> = combine(
        combine(
            preferencesRepository.preferencesFlow,
            repository.statsFlow,
            repository.lessonProgressFlow,
            repository.savedWordsFlow
        ) { p, s, prog, words -> PartA(p, s, prog, words) },
        combine(
            repository.notesFlow,
            repository.historyFlow,
            repository.dailyActivityFlow,
            repository.skillStatsFlow
        ) { n, h, d, sk -> PartB(n, h, d, sk) }
    ) { a, b ->
        val progressMap = a.progress.associateBy { it.lessonId }
        val modules = repository.allModules
        val completedModules = modules.count { mod ->
            mod.lessons.isNotEmpty() && mod.lessons.all { progressMap[it.id]?.completed == true }
        }
        val completedLessons = progressMap.values.count { it.completed }
        val dailyMap = b.daily.associate { it.dateKey to it.xpEarned }
        val last7 = repository.getLast7DaysKeys().map { (key, label) ->
            label to (dailyMap[key] ?: 0)
        }
        val now = System.currentTimeMillis()
        val due = a.savedWords.filter { it.nextReviewAt <= now }

        val rankedSkills = b.skills.mapNotNull { stat ->
            val total = stat.correctCount + stat.wrongCount
            if (total == 0) null else Triple(stat.skillTag, stat.correctCount.toFloat() / total, total)
        }
        val strengths = rankedSkills.filter { it.second >= 0.7f }.sortedByDescending { it.second }.map { it.first }
        val weak = rankedSkills.filter { it.second < 0.7f }.sortedBy { it.second }.map { it.first }

        MainUiState(
            isReady = true,
            preferences = a.prefs,
            stats = a.stats,
            lessonProgress = progressMap,
            savedWords = a.savedWords,
            dueWords = due,
            notes = b.notes,
            history = b.history,
            weeklyActivity = last7,
            dailyActivityMap = dailyMap,
            skillStats = b.skills,
            modules = modules,
            completedLessonsCount = completedLessons,
            completedModulesCount = completedModules,
            totalLessonsCount = repository.allLessons.size,
            levelName = repository.levelNameForXp(a.stats.totalXp),
            levelProgress = repository.levelProgressFraction(a.stats.totalXp),
            dailyWord = repository.getDailyWord(),
            motivationBn = repository.getMotivationMessage(),
            badges = repository.computeBadges(a.stats, completedLessons, a.savedWords.size, completedModules),
            dailyMissions = repository.computeDailyMissions(a.stats, a.prefs.dailyGoalXp),
            strengths = strengths,
            weakAreas = weak
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainUiState(
            modules = repository.allModules,
            totalLessonsCount = repository.allLessons.size,
            dailyWord = repository.getDailyWord(),
            motivationBn = repository.getMotivationMessage()
        )
    )

    fun finishWelcome() {
        viewModelScope.launch { preferencesRepository.setHasSeenWelcome(true) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { preferencesRepository.setThemeMode(mode) }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setSoundEnabled(enabled) }
    }

    fun setDefaultSlowAudio(slow: Boolean) {
        viewModelScope.launch { preferencesRepository.setDefaultSlowAudio(slow) }
    }

    fun setDailyGoalXp(goal: Int) {
        viewModelScope.launch { preferencesRepository.setDailyGoalXp(goal) }
    }

    fun setWrongHeartPenalty(penalty: Int) {
        viewModelScope.launch { preferencesRepository.setWrongHeartPenalty(penalty) }
    }

    fun claimDailyReward() {
        viewModelScope.launch { repository.claimDailyReward() }
    }

    fun savePlacement(scorePercent: Int) {
        val (level, recommendedModule) = when {
            scorePercent < 35 -> "Absolute Zero" to 1
            scorePercent < 60 -> "Beginner" to 3
            scorePercent < 85 -> "Elementary" to 7
            else -> "Workplace Ready" to 13
        }
        viewModelScope.launch {
            preferencesRepository.savePlacementResult(level, recommendedModule)
            preferencesRepository.setHasSeenWelcome(true)
            repository.addBonusXp(25, "প্লেসমেন্ট টেস্ট সম্পন্ন ($level)", coins = 20, heartEarn = 5)
        }
    }

    fun completeLesson(lesson: LessonInfo, scorePercent: Int, correct: Int, wrong: Int) {
        viewModelScope.launch { repository.completeLesson(lesson, scorePercent, correct, wrong) }
    }

    fun recordSkillAttempt(skillTag: String, isCorrect: Boolean) {
        val penalty = uiState.value.preferences.wrongHeartPenalty
        viewModelScope.launch { repository.recordSkillAttempt(skillTag, isCorrect, penalty) }
    }

    fun recordGameReward(gameTitleBn: String, scorePercent: Int, xpReward: Int, coinReward: Int, heartEarn: Int = 3) {
        viewModelScope.launch { repository.recordGameReward(gameTitleBn, scorePercent, xpReward, coinReward, heartEarn) }
    }

    fun recordSpeakingPractice(phraseEn: String, scorePercent: Int) {
        viewModelScope.launch { repository.recordSpeakingPractice(phraseEn, scorePercent) }
    }

    fun recordListeningPractice(phraseEn: String, isCorrect: Boolean) {
        viewModelScope.launch { repository.recordListeningPractice(phraseEn, isCorrect) }
    }

    fun refillHearts() {
        viewModelScope.launch { repository.refillHearts() }
    }

    fun toggleSaveWord(word: VocabItem, difficult: Boolean = true) {
        viewModelScope.launch { repository.toggleSaveWord(word, difficult) }
    }

    fun reviewWord(word: SavedWordEntity, quality: Int) {
        viewModelScope.launch { repository.reviewWord(word, quality) }
    }

    fun saveNote(id: Long, title: String, content: String) {
        if (title.isBlank() && content.isBlank()) return
        viewModelScope.launch { repository.saveNote(id, title, content) }
    }

    private val _backupMessage = kotlinx.coroutines.flow.MutableStateFlow<String?>(null)
    val backupMessage: StateFlow<String?> = _backupMessage

    fun clearBackupMessage() {
        _backupMessage.value = null
    }

    fun exportBackup(context: android.content.Context, uri: android.net.Uri) {
        viewModelScope.launch {
            val payload = repository.buildBackupPayload()
            val result = com.example.data.local.BackupManager.writeBackupToUri(context, uri, payload)
            _backupMessage.value = result.fold(
                onSuccess = { "ব্যাকআপ সেভ হয়েছে!" },
                onFailure = { "ব্যাকআপ হয়নি: ${it.localizedMessage ?: "সমস্যা"}" }
            )
        }
    }

    fun importBackup(context: android.content.Context, uri: android.net.Uri) {
        viewModelScope.launch {
            val result = com.example.data.local.BackupManager.readBackupFromUri(context, uri)
            result.fold(
                onSuccess = { payload ->
                    repository.restoreBackupPayload(payload)
                    _backupMessage.value = "রিস্টোর সফল হয়েছে!"
                },
                onFailure = {
                    _backupMessage.value = "রিস্টোর হয়নি: ফাইলটি সঠিক নয়।"
                }
            )
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch { repository.deleteNote(id) }
    }

    class Factory(
        private val repository: LearningRepository,
        private val preferencesRepository: PreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, preferencesRepository) as T
        }
    }
}
