package com.example.explorelk.data

import android.content.Context
import android.content.SharedPreferences

class FavoritesManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("explorelk_favorites", Context.MODE_PRIVATE)

    fun isFavorite(id: String): Boolean {
        return prefs.getBoolean(id, false)
    }

    fun toggleFavorite(id: String): Boolean {
        val current = isFavorite(id)
        val newState = !current
        prefs.edit().putBoolean(id, newState).apply()
        return newState
    }

    fun setFavorite(id: String, favorite: Boolean) {
        prefs.edit().putBoolean(id, favorite).apply()
    }

    fun getFavoriteIds(): Set<String> {
        return prefs.all.filterValues { it == true }.keys
    }
}