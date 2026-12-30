package com.arteva.folkarts.data

import android.content.Context
import android.content.SharedPreferences

/**
 * Persistent local tracker for learning progress: explored traditions, stories read, and best quiz score.
 */
class ProgressStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadExploredTraditions(): Set<String> =
        prefs.getStringSet(KEY_EXPLORED, emptySet())?.toSet() ?: emptySet()

    fun markTraditionExplored(id: String): Set<String> {
        val updated = HashSet(loadExploredTraditions()).apply { add(id) }
        prefs.edit().putStringSet(KEY_EXPLORED, updated).apply()
        return updated
    }

    fun loadReadStories(): Set<String> =
        prefs.getStringSet(KEY_STORIES_READ, emptySet())?.toSet() ?: emptySet()

    fun markStoryRead(id: String): Set<String> {
        val updated = HashSet(loadReadStories()).apply { add(id) }
        prefs.edit().putStringSet(KEY_STORIES_READ, updated).apply()
        return updated
    }

    fun loadBestQuizScore(): Int = prefs.getInt(KEY_BEST_QUIZ_SCORE, 0)

    fun recordQuizScore(score: Int): Int {
        val currentBest = loadBestQuizScore()
        val updated = maxOf(currentBest, score)
        if (updated > currentBest) {
            prefs.edit().putInt(KEY_BEST_QUIZ_SCORE, updated).apply()
        }
        return updated
    }

    fun clearAll() {
        prefs.edit()
            .remove(KEY_EXPLORED)
            .remove(KEY_STORIES_READ)
            .remove(KEY_BEST_QUIZ_SCORE)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "arteva_progress_prefs"
        private const val KEY_EXPLORED = "explored_tradition_ids"
        private const val KEY_STORIES_READ = "read_story_ids"
        private const val KEY_BEST_QUIZ_SCORE = "best_quiz_score"
    }
}
