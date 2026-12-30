package com.arteva.folkarts.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Persistent local storage for ARTEVA favourite folk arts using SharedPreferences.
 */
class FavoritesStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadSavedIds(): List<String> {
        if (!prefs.contains(KEY_SAVED_IDS)) {
            prefs.edit().putStringSet(KEY_SAVED_IDS, DEFAULT_FAVORITES.toSet()).apply()
            return DEFAULT_FAVORITES
        }
        return prefs.getStringSet(KEY_SAVED_IDS, emptySet())
            ?.toList()
            ?.sorted()
            ?: emptyList()
    }

    fun saveIds(ids: Collection<String>) {
        prefs.edit().putStringSet(KEY_SAVED_IDS, HashSet(ids)).apply()
    }

    fun clearAll() {
        prefs.edit().putStringSet(KEY_SAVED_IDS, emptySet()).apply()
    }

    companion object {
        private const val PREFS_NAME = "arteva_favorites_prefs"
        private const val KEY_SAVED_IDS = "saved_tradition_ids"
        private val DEFAULT_FAVORITES = listOf("madhubani", "pattachitra")
    }
}
