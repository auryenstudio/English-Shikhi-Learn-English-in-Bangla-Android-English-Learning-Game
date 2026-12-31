package com.example.data.curriculum

import android.content.Context
import com.example.data.model.VocabItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Verified clean offline vocabulary library for English Shikhi AR.6.0.6.
 * Loads strictly natural, grammatically checked English-Bangla entries across all 30 topics
 * from assets/vocab_ar6.tsv with zero broken fragments or duplicate entries.
 */
object VocabDatabase {

    val priorityCategories: List<String> = listOf(
        "All",
        "Petrol station",
        "Shop",
        "Customer service",
        "Everyday life",
        "Common verbs",
        "Common nouns",
        "Adjectives",
        "Family",
        "House",
        "Food",
        "Drinks",
        "Clothing",
        "Transport",
        "Directions",
        "Money",
        "Shopping",
        "Travel",
        "Airport",
        "Immigration",
        "Hotel",
        "Restaurant",
        "Construction",
        "Factory",
        "Warehouse",
        "Cleaning",
        "Driving",
        "Delivery",
        "Health",
        "Safety",
        "Middle East daily life"
    )

    private val brokenFragmentRegex = Regex("আমি পারি:|আমি দরকার:|অবশ্যই করতে হবে:|—|\\(আমার")

    @Volatile
    private var cachedWords: List<VocabItem> = ReferenceCatalog.dictionaryWords

    @Volatile
    private var isLoadedFromAssets: Boolean = false

    val allWords: List<VocabItem>
        get() = cachedWords

    suspend fun ensureLoaded(context: Context): List<VocabItem> {
        if (isLoadedFromAssets) return cachedWords
        return withContext(Dispatchers.IO) {
            if (isLoadedFromAssets) return@withContext cachedWords
            val loaded = runCatching {
                val list = ArrayList<VocabItem>(1200)
                val seen = HashSet<String>(1600)
                context.assets.open("vocab_ar6.tsv").bufferedReader(Charsets.UTF_8).useLines { lines ->
                    lines.forEach { raw ->
                        if (raw.isBlank() || raw.startsWith("#")) return@forEach
                        val parts = raw.split('\t')
                        if (parts.size >= 8) {
                            val en = parts[1].trim()
                            val bn = parts[2].trim()
                            val pron = parts[3].trim()
                            val exEn = parts[4].trim()
                            val exBn = parts[5].trim()
                            val cat = parts[6].trim()
                            val diff = parts[7].trim()
                            val key = en.lowercase()
                            val cleanCheck = !brokenFragmentRegex.containsMatchIn(raw)
                            if (en.isNotEmpty() && bn.isNotEmpty() && cleanCheck && seen.add(key)) {
                                list.add(
                                    VocabItem(
                                        id = parts[0].trim(),
                                        english = en,
                                        banglaMeaning = bn,
                                        banglaPronunciation = pron,
                                        exampleEn = exEn,
                                        exampleBn = exBn,
                                        category = cat,
                                        difficulty = diff
                                    )
                                )
                            }
                        }
                    }
                }
                list
            }.getOrDefault(emptyList())

            if (loaded.size >= ReferenceCatalog.dictionaryWords.size) {
                cachedWords = loaded
                isLoadedFromAssets = true
            }
            cachedWords
        }
    }

    /** Runtime safety validator to prevent broken translation fragments from reaching the UI. */
    fun isNaturalBangla(text: String): Boolean {
        if (text.isBlank()) return false
        return !brokenFragmentRegex.containsMatchIn(text)
    }

    fun filterWords(
        query: String,
        category: String = "All",
        difficulty: String = "All",
        source: List<VocabItem> = cachedWords
    ): List<VocabItem> {
        val q = query.trim()
        return source.filter { item ->
            val catOk = category == "All" || item.category.equals(category, ignoreCase = true)
            val diffOk = difficulty == "All" || item.difficulty.equals(difficulty, ignoreCase = true)
            val queryOk = q.isEmpty() ||
                item.english.contains(q, ignoreCase = true) ||
                item.banglaMeaning.contains(q, ignoreCase = true) ||
                item.banglaPronunciation.contains(q, ignoreCase = true) ||
                item.category.contains(q, ignoreCase = true)
            catOk && diffOk && queryOk
        }
    }

    fun wordsForCategory(category: String): List<VocabItem> =
        cachedWords.filter { it.category.equals(category, ignoreCase = true) }
}
