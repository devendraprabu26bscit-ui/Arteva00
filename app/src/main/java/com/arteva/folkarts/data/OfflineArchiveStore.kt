package com.arteva.folkarts.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class OfflineCacheStatus(
    val traditionCount: Int,
    val savedSnapshotCount: Int,
    val sizeKilobytes: Long,
    val isReady: Boolean
)

/**
 * Local offline file cache storing essential folk art descriptions and the user's saved collection
 * as JSON files in app-internal storage (works 100% offline with zero external dependencies).
 */
class OfflineArchiveStore(context: Context) {

    private val appContext = context.applicationContext
    private val archiveFile = File(appContext.filesDir, ARCHIVE_FILE_NAME)
    private val savedSnapshotFile = File(appContext.filesDir, SAVED_SNAPSHOT_FILE_NAME)

    fun ensureSynced(traditions: List<FolkArtTradition>) {
        if (archiveFile.exists()) {
            val cachedCount = runCatching {
                JSONObject(archiveFile.readText()).optJSONArray("traditions")?.length() ?: 0
            }.getOrDefault(0)
            if (cachedCount == traditions.size) return
        }
        writeJsonList(archiveFile, traditions)
    }

    fun saveCollectionSnapshot(savedIds: Collection<String>, allTraditions: List<FolkArtTradition>) {
        val savedItems = allTraditions.filter { savedIds.contains(it.id) }
        writeJsonList(savedSnapshotFile, savedItems)
    }

    fun clearSavedSnapshot() {
        writeJsonList(savedSnapshotFile, emptyList())
    }

    fun readCacheStatus(): OfflineCacheStatus {
        val traditionCount = readCount(archiveFile)
        val savedCount = readCount(savedSnapshotFile)
        val totalBytes = (if (archiveFile.exists()) archiveFile.length() else 0L) +
            (if (savedSnapshotFile.exists()) savedSnapshotFile.length() else 0L)
        return OfflineCacheStatus(
            traditionCount = traditionCount,
            savedSnapshotCount = savedCount,
            sizeKilobytes = (totalBytes / 1024L).coerceAtLeast(if (totalBytes > 0L) 1L else 0L),
            isReady = archiveFile.exists() && traditionCount > 0
        )
    }

    private fun readCount(file: File): Int {
        if (!file.exists()) return 0
        return runCatching {
            JSONObject(file.readText()).optJSONArray("traditions")?.length() ?: 0
        }.getOrDefault(0)
    }

    private fun writeJsonList(target: File, traditions: List<FolkArtTradition>) {
        runCatching {
            val array = JSONArray()
            traditions.forEach { item ->
                val obj = JSONObject().apply {
                    put("id", item.id)
                    put("title", item.title)
                    put("origin", item.origin)
                    put("category", item.category)
                    put("filterTags", JSONArray(item.filterTags))
                    put("description", item.description)
                    put("history", item.history)
                    put("materials", JSONArray(item.materials))
                    put("techniques", item.techniques)
                    put("culturalImportance", item.culturalImportance)
                }
                array.put(obj)
            }
            val root = JSONObject().apply {
                put("version", ARCHIVE_SCHEMA_VERSION)
                put("updatedAtMillis", System.currentTimeMillis())
                put("traditions", array)
            }
            target.writeText(root.toString())
        }
    }

    companion object {
        private const val ARCHIVE_SCHEMA_VERSION = 1
        private const val ARCHIVE_FILE_NAME = "arteva_offline_archive.json"
        private const val SAVED_SNAPSHOT_FILE_NAME = "arteva_saved_collection.json"
    }
}
