package com.example.casopracticou2.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class PreferenceManager(
    private val context: Context
) {

    companion object {
        val SHOW_COMPLETED = booleanPreferencesKey("show_completed")
    }

    val showCompleted: Flow<Boolean> =
        context.dataStore.data.map { preferences ->
            preferences[SHOW_COMPLETED] ?: true
        }

    suspend fun setShowCompleted(show: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SHOW_COMPLETED] = show
        }
    }
}