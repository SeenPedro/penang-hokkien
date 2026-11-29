package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.SavedPhrase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "penang_hokkien_prefs")

data class DailyQuizStats(
    val totalPoints: Int = 0,
    val bestScore: Int = 0,
    val dailyStreak: Int = 0,
    val roundsCompleted: Int = 0,
    val completedToday: Boolean = false
)

class UserProgressRepository(private val context: Context) {

    private val bookmarkedIdsKey = stringSetPreferencesKey("bookmarked_phrase_ids")
    private val completedTopicsKey = stringSetPreferencesKey("completed_topic_ids")
    private val savedCustomJsonKey = stringSetPreferencesKey("saved_custom_phrases_json")
    private val quizCorrectCountKey = intPreferencesKey("quiz_correct_count")

    private val dailyTotalPointsKey = intPreferencesKey("daily_quiz_total_points")
    private val dailyBestScoreKey = intPreferencesKey("daily_quiz_best_score")
    private val dailyStreakKey = intPreferencesKey("daily_quiz_streak")
    private val dailyRoundsCompletedKey = intPreferencesKey("daily_quiz_rounds_completed")
    private val dailyLastDateKey = stringPreferencesKey("daily_quiz_last_date")

    val bookmarkedPhraseIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[bookmarkedIdsKey] ?: emptySet()
    }

    val completedTopicIds: Flow<Set<Int>> = context.dataStore.data.map { prefs ->
        (prefs[completedTopicsKey] ?: emptySet()).mapNotNull { it.toIntOrNull() }.toSet()
    }

    val quizCorrectCount: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[quizCorrectCountKey] ?: 0
    }

    val dailyQuizStats: Flow<DailyQuizStats> = context.dataStore.data.map { prefs ->
        val today = todayDateString()
        val lastDate = prefs[dailyLastDateKey].orEmpty()
        DailyQuizStats(
            totalPoints = prefs[dailyTotalPointsKey] ?: 0,
            bestScore = prefs[dailyBestScoreKey] ?: 0,
            dailyStreak = prefs[dailyStreakKey] ?: 0,
            roundsCompleted = prefs[dailyRoundsCompletedKey] ?: 0,
            completedToday = lastDate == today
        )
    }

    val savedCustomPhrases: Flow<List<SavedPhrase>> = context.dataStore.data.map { prefs ->
        (prefs[savedCustomJsonKey] ?: emptySet()).mapNotNull { raw ->
            runCatching {
                val obj = JSONObject(raw)
                SavedPhrase(
                    id = obj.getString("id"),
                    taiji = obj.getString("taiji"),
                    phonetic = obj.optString("phonetic"),
                    english = obj.getString("english"),
                    note = obj.optString("note")
                )
            }.getOrNull()
        }.sortedBy { it.taiji }
    }

    suspend fun togglePhraseBookmark(phraseId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[bookmarkedIdsKey]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(phraseId)) {
                current.remove(phraseId)
            }
            prefs[bookmarkedIdsKey] = current
        }
    }

    suspend fun saveCustomTranslation(phrase: SavedPhrase) {
        val json = JSONObject().apply {
            put("id", phrase.id)
            put("taiji", phrase.taiji)
            put("phonetic", phrase.phonetic)
            put("english", phrase.english)
            put("note", phrase.note)
        }.toString()

        context.dataStore.edit { prefs ->
            val current = prefs[savedCustomJsonKey]?.toMutableSet() ?: mutableSetOf()
            current.removeAll { existing ->
                runCatching { JSONObject(existing).optString("id") == phrase.id }.getOrDefault(false)
            }
            current.add(json)
            prefs[savedCustomJsonKey] = current
        }
    }

    suspend fun removeCustomTranslation(phraseId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[savedCustomJsonKey]?.toMutableSet() ?: mutableSetOf()
            current.removeAll { existing ->
                runCatching { JSONObject(existing).optString("id") == phraseId }.getOrDefault(false)
            }
            prefs[savedCustomJsonKey] = current
        }
    }

    suspend fun markTopicCompleted(topicId: Int, quizCorrect: Boolean) {
        context.dataStore.edit { prefs ->
            val completed = prefs[completedTopicsKey]?.toMutableSet() ?: mutableSetOf()
            completed.add(topicId.toString())
            prefs[completedTopicsKey] = completed
            if (quizCorrect) {
                prefs[quizCorrectCountKey] = (prefs[quizCorrectCountKey] ?: 0) + 1
            }
        }
    }

    suspend fun recordDailyQuizRound(correctCount: Int, pointsEarned: Int) {
        val today = todayDateString()
        val yesterday = yesterdayDateString()
        context.dataStore.edit { prefs ->
            prefs[dailyTotalPointsKey] = (prefs[dailyTotalPointsKey] ?: 0) + pointsEarned
            prefs[dailyBestScoreKey] = maxOf(prefs[dailyBestScoreKey] ?: 0, correctCount)
            prefs[dailyRoundsCompletedKey] = (prefs[dailyRoundsCompletedKey] ?: 0) + 1

            val lastDate = prefs[dailyLastDateKey].orEmpty()
            if (lastDate != today) {
                val previousStreak = prefs[dailyStreakKey] ?: 0
                prefs[dailyStreakKey] = if (lastDate == yesterday) previousStreak + 1 else 1
                prefs[dailyLastDateKey] = today
            }
        }
    }

    private fun todayDateString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    private fun yesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }
}
