package com.example.data.local

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class UpdateManifest(
    val versionName: String,
    val versionCode: Int,
    val releaseId: String,
    val releaseNotes: List<String>,
    val downloadUrl: String
)

sealed interface UpdateStatus {
    data object Idle : UpdateStatus
    data object Checking : UpdateStatus
    data object NotConfigured : UpdateStatus
    data class UpToDate(
        val currentVersionName: String,
        val currentVersionCode: Int,
        val latestVersionName: String,
        val latestVersionCode: Int
    ) : UpdateStatus
    data class UpdateAvailable(
        val currentVersionName: String,
        val latestVersionName: String,
        val latestVersionCode: Int,
        val releaseId: String,
        val releaseNotes: List<String>,
        val downloadUrl: String
    ) : UpdateStatus
    data class Error(val messageBn: String) : UpdateStatus
}

/**
 * Lightweight, zero-Firebase HTTPS JSON manifest update checker for AR.6.0.6 (versionCode 606, releaseId AR606).
 * Compares versionCode numerically. Never invents a download URL.
 */
object UpdateChecker {

    const val CURRENT_VERSION = "AR.6.0.6"
    const val CURRENT_VERSION_NAME = "AR.6.0.6"
    const val CURRENT_VERSION_CODE = 606
    const val CURRENT_RELEASE_ID = "AR606"
    private const val TIMEOUT_MS = 5_000

    suspend fun checkForUpdates(manifestUrl: String): UpdateStatus = withContext(Dispatchers.IO) {
        val cleanUrl = manifestUrl.trim()
        if (cleanUrl.isEmpty()) {
            return@withContext UpdateStatus.NotConfigured
        }
        if (!cleanUrl.startsWith("https://", ignoreCase = true)) {
            return@withContext UpdateStatus.Error("শুধু নিরাপদ https:// লিংক ব্যবহার করো।")
        }

        var conn: HttpURLConnection? = null
        try {
            val url = URL(cleanUrl)
            conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = TIMEOUT_MS
                readTimeout = TIMEOUT_MS
                useCaches = false
                setRequestProperty("Accept", "application/json")
            }

            val code = conn.responseCode
            if (code !in 200..299) {
                return@withContext UpdateStatus.Error("সার্ভার থেকে সাড়া মেলেনি (HTTP $code)।")
            }

            val body = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val json = JSONObject(body)
            val latestName = json.optString("versionName", json.optString("version", "")).trim()
            val latestCode = json.optInt("versionCode", -1)
            val releaseId = json.optString("releaseId", "").trim()

            if (latestName.isEmpty() && latestCode <= 0) {
                return@withContext UpdateStatus.Error("আপডেট ফাইলে versionName বা versionCode পাওয়া যায়নি।")
            }

            val notesArray = json.optJSONArray("releaseNotes")
            val notes = buildList {
                if (notesArray != null) {
                    for (i in 0 until notesArray.length()) {
                        val line = notesArray.optString(i, "").trim()
                        if (line.isNotEmpty()) add(line)
                    }
                }
            }

            val rawDownload = json.optString("downloadUrl", "").trim()
            val validDownload = if (
                rawDownload.startsWith("https://", ignoreCase = true) &&
                !rawDownload.contains("YOUR_REAL_RELEASE_URL", ignoreCase = true)
            ) rawDownload else ""

            val displayLatestName = latestName.ifEmpty { "Build $latestCode" }
            val isNewer = if (latestCode > 0) {
                latestCode > CURRENT_VERSION_CODE
            } else {
                isNewerVersion(displayLatestName, CURRENT_VERSION_NAME)
            }

            if (isNewer) {
                UpdateStatus.UpdateAvailable(
                    currentVersionName = CURRENT_VERSION_NAME,
                    latestVersionName = displayLatestName,
                    latestVersionCode = if (latestCode > 0) latestCode else CURRENT_VERSION_CODE + 1,
                    releaseId = releaseId.ifEmpty { "NEW" },
                    releaseNotes = notes,
                    downloadUrl = validDownload
                )
            } else {
                UpdateStatus.UpToDate(
                    currentVersionName = CURRENT_VERSION_NAME,
                    currentVersionCode = CURRENT_VERSION_CODE,
                    latestVersionName = displayLatestName,
                    latestVersionCode = if (latestCode > 0) latestCode else CURRENT_VERSION_CODE
                )
            }
        } catch (_: java.net.SocketTimeoutException) {
            UpdateStatus.Error("সময় শেষ হয়েছে। ইন্টারনেট সংযোগ দেখে আবার চেষ্টা করো।")
        } catch (_: java.net.UnknownHostException) {
            UpdateStatus.Error("ইন্টারনেট সংযোগ নেই (অফলাইন)। পরে আবার চেষ্টা করো।")
        } catch (_: Exception) {
            UpdateStatus.Error("আপডেট চেক করা যায়নি। ইন্টারনেট বা ম্যানিফেস্ট লিংক যাচাই করো।")
        } finally {
            conn?.disconnect()
        }
    }

    fun isNewerVersionCode(candidateCode: Int, currentCode: Int = CURRENT_VERSION_CODE): Boolean {
        return candidateCode > currentCode
    }

    fun isNewerVersion(candidate: String, current: String): Boolean {
        val cParts = extractNumbers(candidate)
        val curParts = extractNumbers(current)
        val maxLen = maxOf(cParts.size, curParts.size)
        for (i in 0 until maxLen) {
            val a = cParts.getOrElse(i) { 0 }
            val b = curParts.getOrElse(i) { 0 }
            if (a != b) return a > b
        }
        return false
    }

    private fun extractNumbers(version: String): List<Int> {
        return Regex("\\d+").findAll(version).mapNotNull { it.value.toIntOrNull() }.toList()
    }
}
