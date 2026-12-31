package com.example.data.local

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

data class BackupPayload(
    val stats: LearnerStatsEntity?,
    val progress: List<LessonProgressEntity>,
    val savedWords: List<SavedWordEntity>,
    val notes: List<NoteEntity>,
    val dailyActivity: List<DailyActivityEntity>,
    val skills: List<SkillStatEntity>
)

object BackupManager {

    suspend fun writeBackupToUri(context: Context, uri: Uri, payload: BackupPayload): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                val root = JSONObject().apply {
                    put("app", "English Shikhi")
                    put("version", UpdateChecker.CURRENT_VERSION_NAME)
                    put("versionName", UpdateChecker.CURRENT_VERSION_NAME)
                    put("versionCode", UpdateChecker.CURRENT_VERSION_CODE)
                    put("releaseId", UpdateChecker.CURRENT_RELEASE_ID)
                    put("learner", "Robin")
                    put("exportedAt", System.currentTimeMillis())

                    payload.stats?.let { s ->
                        put("stats", JSONObject().apply {
                            put("totalXp", s.totalXp)
                            put("coins", s.coins)
                            put("starsTotal", s.starsTotal)
                            put("streakDays", s.streakDays)
                            put("hearts", s.hearts)
                            put("maxHearts", s.maxHearts)
                            put("lastActiveDate", s.lastActiveDate)
                            put("dailyRewardClaimedDate", s.dailyRewardClaimedDate)
                            put("lastLessonId", s.lastLessonId)
                            put("speakingCompletedCount", s.speakingCompletedCount)
                            put("listeningCompletedCount", s.listeningCompletedCount)
                            put("gamesPlayedCount", s.gamesPlayedCount)
                            put("lessonsCompletedToday", s.lessonsCompletedToday)
                            put("xpToday", s.xpToday)
                            put("correctAnswersTotal", s.correctAnswersTotal)
                            put("wrongAnswersTotal", s.wrongAnswersTotal)
                        })
                    }

                    put("progress", JSONArray().apply {
                        payload.progress.forEach { p ->
                            put(JSONObject().apply {
                                put("lessonId", p.lessonId)
                                put("moduleId", p.moduleId)
                                put("completed", p.completed)
                                put("bestScorePercent", p.bestScorePercent)
                                put("starsEarned", p.starsEarned)
                                put("xpEarned", p.xpEarned)
                                put("attempts", p.attempts)
                                put("completedAt", p.completedAt)
                            })
                        }
                    })

                    put("savedWords", JSONArray().apply {
                        payload.savedWords.forEach { w ->
                            put(JSONObject().apply {
                                put("wordId", w.wordId)
                                put("english", w.english)
                                put("banglaMeaning", w.banglaMeaning)
                                put("banglaPronunciation", w.banglaPronunciation)
                                put("exampleEn", w.exampleEn)
                                put("exampleBn", w.exampleBn)
                                put("category", w.category)
                                put("isDifficult", w.isDifficult)
                                put("reviewStage", w.reviewStage)
                                put("nextReviewAt", w.nextReviewAt)
                                put("savedAt", w.savedAt)
                            })
                        }
                    })

                    put("notes", JSONArray().apply {
                        payload.notes.forEach { n ->
                            put(JSONObject().apply {
                                put("title", n.title)
                                put("content", n.content)
                                put("updatedAt", n.updatedAt)
                            })
                        }
                    })

                    put("dailyActivity", JSONArray().apply {
                        payload.dailyActivity.forEach { d ->
                            put(JSONObject().apply {
                                put("dateKey", d.dateKey)
                                put("xpEarned", d.xpEarned)
                                put("lessonsCount", d.lessonsCount)
                            })
                        }
                    })

                    put("skills", JSONArray().apply {
                        payload.skills.forEach { sk ->
                            put(JSONObject().apply {
                                put("skillTag", sk.skillTag)
                                put("correctCount", sk.correctCount)
                                put("wrongCount", sk.wrongCount)
                            })
                        }
                    })
                }

                val out = context.contentResolver.openOutputStream(uri)
                    ?: error("ব্যাকআপ ফাইল তৈরি করা যায়নি।")
                out.use { it.write(root.toString(2).toByteArray(Charsets.UTF_8)) }
            }
        }

    suspend fun readBackupFromUri(context: Context, uri: Uri): Result<BackupPayload> =
        withContext(Dispatchers.IO) {
            runCatching {
                val input = context.contentResolver.openInputStream(uri)
                    ?: error("ফাইল খোলা যায়নি।")
                val text = input.use { it.bufferedReader(Charsets.UTF_8).readText() }
                val root = JSONObject(text)

                val statsObj = root.optJSONObject("stats")
                val stats = statsObj?.let { s ->
                    LearnerStatsEntity(
                        id = 1,
                        totalXp = s.optInt("totalXp", 0),
                        coins = s.optInt("coins", 0),
                        starsTotal = s.optInt("starsTotal", 0),
                        streakDays = s.optInt("streakDays", 0),
                        hearts = s.optInt("hearts", 100).coerceIn(0, 100),
                        maxHearts = s.optInt("maxHearts", 100).coerceAtLeast(100),
                        lastActiveDate = s.optString("lastActiveDate", ""),
                        dailyRewardClaimedDate = s.optString("dailyRewardClaimedDate", ""),
                        lastLessonId = s.optString("lastLessonId", "m1_l1"),
                        speakingCompletedCount = s.optInt("speakingCompletedCount", 0),
                        listeningCompletedCount = s.optInt("listeningCompletedCount", 0),
                        gamesPlayedCount = s.optInt("gamesPlayedCount", 0),
                        lessonsCompletedToday = s.optInt("lessonsCompletedToday", 0),
                        xpToday = s.optInt("xpToday", 0),
                        correctAnswersTotal = s.optInt("correctAnswersTotal", 0),
                        wrongAnswersTotal = s.optInt("wrongAnswersTotal", 0)
                    )
                }

                val progress = buildList {
                    val arr = root.optJSONArray("progress") ?: JSONArray()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        add(
                            LessonProgressEntity(
                                lessonId = o.getString("lessonId"),
                                moduleId = o.getInt("moduleId"),
                                completed = o.optBoolean("completed", true),
                                bestScorePercent = o.optInt("bestScorePercent", 100),
                                starsEarned = o.optInt("starsEarned", 3),
                                xpEarned = o.optInt("xpEarned", 0),
                                attempts = o.optInt("attempts", 1),
                                completedAt = o.optLong("completedAt", System.currentTimeMillis())
                            )
                        )
                    }
                }

                val savedWords = buildList {
                    val arr = root.optJSONArray("savedWords") ?: JSONArray()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        add(
                            SavedWordEntity(
                                wordId = o.getString("wordId"),
                                english = o.getString("english"),
                                banglaMeaning = o.getString("banglaMeaning"),
                                banglaPronunciation = o.optString("banglaPronunciation", ""),
                                exampleEn = o.optString("exampleEn", ""),
                                exampleBn = o.optString("exampleBn", ""),
                                category = o.optString("category", "Everyday"),
                                isDifficult = o.optBoolean("isDifficult", false),
                                reviewStage = o.optInt("reviewStage", 0),
                                nextReviewAt = o.optLong("nextReviewAt", System.currentTimeMillis()),
                                savedAt = o.optLong("savedAt", System.currentTimeMillis())
                            )
                        )
                    }
                }

                val notes = buildList {
                    val arr = root.optJSONArray("notes") ?: JSONArray()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        add(
                            NoteEntity(
                                title = o.optString("title", ""),
                                content = o.optString("content", ""),
                                updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                            )
                        )
                    }
                }

                val daily = buildList {
                    val arr = root.optJSONArray("dailyActivity") ?: JSONArray()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        add(
                            DailyActivityEntity(
                                dateKey = o.getString("dateKey"),
                                xpEarned = o.optInt("xpEarned", 0),
                                lessonsCount = o.optInt("lessonsCount", 0)
                            )
                        )
                    }
                }

                val skills = buildList {
                    val arr = root.optJSONArray("skills") ?: JSONArray()
                    for (i in 0 until arr.length()) {
                        val o = arr.getJSONObject(i)
                        add(
                            SkillStatEntity(
                                skillTag = o.getString("skillTag"),
                                correctCount = o.optInt("correctCount", 0),
                                wrongCount = o.optInt("wrongCount", 0)
                            )
                        )
                    }
                }

                BackupPayload(stats, progress, savedWords, notes, daily, skills)
            }
        }
}
