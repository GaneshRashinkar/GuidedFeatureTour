package com.ganeshrashinkar.guidedfeaturetour.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DataStoreRepository(private val context: Context) {
    val SHOW_BOTTOM_SHEET = booleanPreferencesKey("show_bottom_sheet")

    val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

    val showBottomSheetFlow: Flow<Boolean> = context.dataStore.data.map {
        preferences->
        preferences[SHOW_BOTTOM_SHEET]?:true
    }

    suspend fun updateStatus(value:Boolean){
        context.dataStore.updateData {
            it.toMutablePreferences().also {
                preferences->
                preferences[SHOW_BOTTOM_SHEET] = value
            }
        }
    }
}