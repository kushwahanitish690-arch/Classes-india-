package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studentDataStore by preferencesDataStore(name = "nitish_teaching_prefs")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val STATE_SCOPE = stringPreferencesKey("state_scope")
        val STUDENT_CLASS = stringPreferencesKey("student_class")
        val MEDIUM = stringPreferencesKey("medium")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val POINTS = intPreferencesKey("points")
        val COMPLETED_CLASSES = intPreferencesKey("completed_classes")
        val TESTS_TAKEN = intPreferencesKey("tests_taken")
        val AVERAGE_SCORE = intPreferencesKey("average_score")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val REMINDERS = stringSetPreferencesKey("reminders")
        val BOOKMARKS = stringSetPreferencesKey("bookmarks")
        val DOWNLOADS = stringSetPreferencesKey("downloads")
        val REGISTERED = stringSetPreferencesKey("registered_events")
    }

    val preferencesFlow: Flow<StudentPreferences> = context.studentDataStore.data.map { prefs ->
        StudentPreferences(
            stateScope = prefs[Keys.STATE_SCOPE] ?: "All India",
            studentClass = prefs[Keys.STUDENT_CLASS] ?: "कक्षा 10",
            medium = prefs[Keys.MEDIUM] ?: "हिंदी",
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: false,
            points = prefs[Keys.POINTS] ?: 350,
            completedClasses = prefs[Keys.COMPLETED_CLASSES] ?: 18,
            testsTaken = prefs[Keys.TESTS_TAKEN] ?: 24,
            averageScore = prefs[Keys.AVERAGE_SCORE] ?: 88,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
            reminders = prefs[Keys.REMINDERS] ?: emptySet(),
            bookmarkedVideos = prefs[Keys.BOOKMARKS] ?: setOf("live_phy_light_10"),
            downloadedNotes = prefs[Keys.DOWNLOADS] ?: setOf("note_phy_01", "note_math_01"),
            registeredEvents = prefs[Keys.REGISTERED] ?: emptySet()
        )
    }

    suspend fun saveSelection(stateScope: String, studentClass: String, medium: String, finishOnboarding: Boolean) {
        context.studentDataStore.edit { prefs ->
            prefs[Keys.STATE_SCOPE] = stateScope
            prefs[Keys.STUDENT_CLASS] = studentClass
            prefs[Keys.MEDIUM] = medium
            if (finishOnboarding) {
                prefs[Keys.ONBOARDING_DONE] = true
            }
        }
    }

    suspend fun toggleReminder(id: String) {
        context.studentDataStore.edit { prefs ->
            val current = prefs[Keys.REMINDERS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(id)) current.remove(id)
            prefs[Keys.REMINDERS] = current
        }
    }

    suspend fun toggleBookmark(videoId: String) {
        context.studentDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKS]?.toMutableSet() ?: mutableSetOf("live_phy_light_10")
            if (!current.add(videoId)) current.remove(videoId)
            prefs[Keys.BOOKMARKS] = current
        }
    }

    suspend fun toggleDownload(noteId: String) {
        context.studentDataStore.edit { prefs ->
            val current = prefs[Keys.DOWNLOADS]?.toMutableSet() ?: mutableSetOf("note_phy_01", "note_math_01")
            if (!current.add(noteId)) current.remove(noteId)
            prefs[Keys.DOWNLOADS] = current
        }
    }

    suspend fun markRegistered(eventId: String) {
        context.studentDataStore.edit { prefs ->
            val current = prefs[Keys.REGISTERED]?.toMutableSet() ?: mutableSetOf()
            current.add(eventId)
            prefs[Keys.REGISTERED] = current
        }
    }

    suspend fun recordQuizResult(earnedPoints: Int, scorePercent: Int) {
        context.studentDataStore.edit { prefs ->
            val oldPoints = prefs[Keys.POINTS] ?: 350
            val oldTests = prefs[Keys.TESTS_TAKEN] ?: 24
            val oldAvg = prefs[Keys.AVERAGE_SCORE] ?: 88
            val newTests = oldTests + 1
            val newAvg = ((oldAvg * oldTests) + scorePercent) / newTests
            prefs[Keys.POINTS] = oldPoints + earnedPoints
            prefs[Keys.TESTS_TAKEN] = newTests
            prefs[Keys.AVERAGE_SCORE] = newAvg.coerceIn(0, 100)
        }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.studentDataStore.edit { prefs ->
            prefs[Keys.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    suspend fun resetOnboarding() {
        context.studentDataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_DONE] = false
        }
    }
}
