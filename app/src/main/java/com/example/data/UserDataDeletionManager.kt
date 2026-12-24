package com.example.data

import android.content.Context
import com.example.util.AiUsageQuotaManager
import java.io.File

/**
 * Deletes all on-device user data (SRS history, comics & uploaded comic images,
 * YouTube subtitle cache, listening/speaking lessons & audio recordings,
 * writing/translation drills, practice weaknesses, daily XP/streak, and Anki exports).
 */
object UserDataDeletionManager {

    fun clearAllLocalUserData(context: Context, userId: String) {
        val appContext = context.applicationContext
        val safeUid = userId.replace(Regex("[^a-zA-Z0-9_-]"), "_").ifBlank { "default" }

        // Delete any per-user JSON files in filesDir matching safeUid or raw userId
        appContext.filesDir?.listFiles()?.forEach { file ->
            if (file.name.contains(safeUid) || file.name.contains(userId)) {
                runCatching { file.deleteRecursively() }
            }
        }

        // Delete known per-user directories (comic images, audio recordings)
        val dirsToClean = listOf(
            File(appContext.filesDir, "comic_images/$safeUid"),
            File(appContext.filesDir, "comic_images/$userId"),
            File(appContext.cacheDir, "voice_recordings"),
            File(appContext.cacheDir, "exports")
        )
        dirsToClean.forEach { dir ->
            runCatching { if (dir.exists()) dir.deleteRecursively() }
        }

        // Clear local daily progress & AI quota counters
        runCatching { LocalDailyProgressStore(appContext).clearUser(userId) }
        runCatching { AiUsageQuotaManager.clearUser(appContext, userId) }
    }
}
