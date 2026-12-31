package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "english_shikhi_prefs")

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

data class LearnerPreferences(
    val hasSeenWelcome: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val soundEnabled: Boolean = true,
    val defaultSlowAudio: Boolean = false,
    val dailyGoalXp: Int = 50,
    val placementCompleted: Boolean = false,
    val placementLevel: String = "Absolute Zero",
    val recommendedModuleId: Int = 1,
    val updateManifestUrl: String = "",
    val wrongHeartPenalty: Int = 1
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val HAS_SEEN_WELCOME = booleanPreferencesKey("has_seen_welcome")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val DEFAULT_SLOW_AUDIO = booleanPreferencesKey("default_slow_audio")
        val DAILY_GOAL_XP = intPreferencesKey("daily_goal_xp")
        val PLACEMENT_COMPLETED = booleanPreferencesKey("placement_completed")
        val PLACEMENT_LEVEL = stringPreferencesKey("placement_level")
        val RECOMMENDED_MODULE_ID = intPreferencesKey("recommended_module_id")
        val UPDATE_MANIFEST_URL = stringPreferencesKey("update_manifest_url")
        val WRONG_HEART_PENALTY = intPreferencesKey("wrong_heart_penalty")
    }

    val preferencesFlow: Flow<LearnerPreferences> = context.dataStore.data.map { prefs ->
        val themeStr = prefs[Keys.THEME_MODE] ?: ThemeMode.LIGHT.name
        val mode = runCatching { ThemeMode.valueOf(themeStr) }.getOrDefault(ThemeMode.LIGHT)
        LearnerPreferences(
            hasSeenWelcome = prefs[Keys.HAS_SEEN_WELCOME] ?: false,
            themeMode = mode,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            defaultSlowAudio = prefs[Keys.DEFAULT_SLOW_AUDIO] ?: false,
            dailyGoalXp = prefs[Keys.DAILY_GOAL_XP] ?: 50,
            placementCompleted = prefs[Keys.PLACEMENT_COMPLETED] ?: false,
            placementLevel = prefs[Keys.PLACEMENT_LEVEL] ?: "Absolute Zero",
            recommendedModuleId = prefs[Keys.RECOMMENDED_MODULE_ID] ?: 1,
            updateManifestUrl = prefs[Keys.UPDATE_MANIFEST_URL] ?: "",
            wrongHeartPenalty = (prefs[Keys.WRONG_HEART_PENALTY] ?: 1).coerceIn(0, 5)
        )
    }

    suspend fun setHasSeenWelcome(seen: Boolean) {
        context.dataStore.edit { it[Keys.HAS_SEEN_WELCOME] = seen }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
    }

    suspend fun setDefaultSlowAudio(slow: Boolean) {
        context.dataStore.edit { it[Keys.DEFAULT_SLOW_AUDIO] = slow }
    }

    suspend fun setDailyGoalXp(goal: Int) {
        context.dataStore.edit { it[Keys.DAILY_GOAL_XP] = goal.coerceIn(20, 200) }
    }

    suspend fun savePlacementResult(level: String, recommendedModuleId: Int) {
        context.dataStore.edit {
            it[Keys.PLACEMENT_COMPLETED] = true
            it[Keys.PLACEMENT_LEVEL] = level
            it[Keys.RECOMMENDED_MODULE_ID] = recommendedModuleId
        }
    }

    suspend fun setUpdateManifestUrl(url: String) {
        context.dataStore.edit { it[Keys.UPDATE_MANIFEST_URL] = url.trim() }
    }

    suspend fun setWrongHeartPenalty(penalty: Int) {
        context.dataStore.edit { it[Keys.WRONG_HEART_PENALTY] = penalty.coerceIn(0, 5) }
    }
}
