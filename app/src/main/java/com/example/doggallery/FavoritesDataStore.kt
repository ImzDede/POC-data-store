package com.example.doggallery.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(name = "favorites")

object FavoritesDataStore {

    private val FAVORITES_KEY = stringSetPreferencesKey("images")

    suspend fun addFavorite(context: Context, url: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current + url
        }
    }

    suspend fun getFavorites(context: Context): Set<String> {
        val prefs = context.dataStore.data.first()
        return prefs[FAVORITES_KEY] ?: emptySet()
    }

    suspend fun removeFavorite(context: Context, url: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current - url
        }
    }
}
