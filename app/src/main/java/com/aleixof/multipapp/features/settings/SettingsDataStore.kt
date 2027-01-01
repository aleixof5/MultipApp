package com.aleixof.multipapp.features.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.aleixof.multipapp.features.settings.PreferencesKey.NOTIFICATIONS
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


val Context.datastore by preferencesDataStore("settings")

private object PreferencesKey{
    val NOTIFICATIONS = booleanPreferencesKey("notifications")
}

class SettingsDataStore(private val context: Context){

    val notificationsEnabled: Flow<Boolean> = context.datastore.data.map { preferences ->
        preferences[NOTIFICATIONS] ?: true
    }

    suspend fun setNotificationsEnabled(enabled: Boolean){
        context.datastore.edit { preferences ->
            preferences[NOTIFICATIONS] = enabled
        }
    }
}


