package com.duoc.ocularis.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "accessibility_preferences")

class AccessibilityPreferencesManager(private val context: Context) {

    companion object {
        val HIGH_CONTRAST_KEY = booleanPreferencesKey("high_contrast_mode")
        val TEXT_SCALE_KEY = floatPreferencesKey("text_scale_factor")
        val COLOR_BLINDNESS_KEY = booleanPreferencesKey("color_blindness_mode")
    }

    val highContrastFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[HIGH_CONTRAST_KEY] ?: false
    }

    val textScaleFlow: Flow<Float> = context.dataStore.data.map { preferences ->
        preferences[TEXT_SCALE_KEY] ?: 1.0f
    }

    val colorBlindnessFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[COLOR_BLINDNESS_KEY] ?: false
    }

    suspend fun setHighContrast(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[HIGH_CONTRAST_KEY] = enabled
        }
    }

    suspend fun setTextScale(scale: Float) {
        context.dataStore.edit { preferences ->
            preferences[TEXT_SCALE_KEY] = scale
        }
    }

    suspend fun setColorBlindness(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[COLOR_BLINDNESS_KEY] = enabled
        }
    }
}
