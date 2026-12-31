package com.example.data.model

data class VocabItem(
    val id: String,
    val english: String,
    val banglaMeaning: String,
    val banglaPronunciation: String,
    val exampleEn: String,
    val exampleBn: String,
    val category: String,
    val difficulty: String = "Beginner"
)

data class MistakeRecord(
    val questionNumber: Int,
    val prompt: String,
    val correctAnswer: String,
    val explanationBn: String
)

data class ModuleInfo(
    val id: Int,
    val titleEn: String,
    val titleBn: String,
    val descriptionBn: String,
    val levelTag: String,
    val skillArea: String,
    val lessons: List<LessonInfo>
)

data class LessonInfo(
    val id: String,
    val moduleId: Int,
    val titleEn: String,
    val titleBn: String,
    val durationMin: Int,
    val xpReward: Int,
    val isReview: Boolean = false,
    val teachingCards: List<VocabItem>,
    val tipBn: String,
    val exercises: List<Exercise>
)

sealed interface Exercise {
    val id: String
    val instructionBn: String
    val explanationBn: String
    val skillTag: String
    val vocabWord: VocabItem? get() = null

    data class ChooseTranslation(
        override val id: String,
        override val instructionBn: String,
        val promptText: String,
        val pronunciationHint: String = "",
        val speakText: String? = null,
        val options: List<String>,
        val correctIndex: Int,
        override val explanationBn: String,
        override val skillTag: String = "Vocabulary",
        override val vocabWord: VocabItem? = null
    ) : Exercise

    data class MatchPairs(
        override val id: String,
        override val instructionBn: String,
        val pairs: List<Pair<String, String>>,
        override val explanationBn: String,
        override val skillTag: String = "Vocabulary"
    ) : Exercise

    data class ArrangeWords(
        override val id: String,
        override val instructionBn: String,
        val promptBn: String,
        val wordBank: List<String>,
        val correctSentence: String,
        override val explanationBn: String,
        override val skillTag: String = "Sentence"
    ) : Exercise

    data class FillBlank(
        override val id: String,
        override val instructionBn: String,
        val sentenceWithBlank: String,
        val sentenceBn: String,
        val options: List<String>,
        val correctOption: String,
        override val explanationBn: String,
        override val skillTag: String = "Grammar"
    ) : Exercise

    data class IdentifySpelling(
        override val id: String,
        override val instructionBn: String,
        val meaningBn: String,
        val options: List<String>,
        val correctIndex: Int,
        override val explanationBn: String,
        override val skillTag: String = "Reading"
    ) : Exercise

    data class ListenAndChoose(
        override val id: String,
        override val instructionBn: String,
        val audioText: String,
        val options: List<String>,
        val correctIndex: Int,
        override val explanationBn: String,
        override val skillTag: String = "Listening"
    ) : Exercise

    data class TranslateBnToEn(
        override val id: String,
        override val instructionBn: String,
        val banglaSentence: String,
        val acceptedAnswers: List<String>,
        val hintWords: List<String>,
        override val explanationBn: String,
        override val skillTag: String = "Translation"
    ) : Exercise

    data class FixGrammar(
        override val id: String,
        override val instructionBn: String,
        val wrongSentence: String,
        val options: List<String>,
        val correctIndex: Int,
        override val explanationBn: String,
        override val skillTag: String = "Grammar"
    ) : Exercise

    data class ReadAndAnswer(
        override val id: String,
        override val instructionBn: String,
        val passageEn: String,
        val passageBn: String,
        val questionBn: String,
        val options: List<String>,
        val correctIndex: Int,
        override val explanationBn: String,
        override val skillTag: String = "Reading"
    ) : Exercise

    data class SpeakPhrase(
        override val id: String,
        override val instructionBn: String,
        val phraseEn: String,
        val phraseBn: String,
        val pronunciationBn: String,
        override val explanationBn: String,
        override val skillTag: String = "Speaking"
    ) : Exercise
}

data class DialogueLine(
    val speakerEn: String,
    val isLearner: Boolean,
    val textEn: String,
    val textBn: String,
    val pronunciationBn: String
)

data class RoleplayScenario(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val category: String,
    val contextBn: String,
    val lines: List<DialogueLine>
)

data class WorkplacePath(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val subtitleBn: String,
    val phrases: List<VocabItem>,
    val roleplay: RoleplayScenario
)

data class GrammarRule(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val formulaEn: String,
    val explanationBn: String,
    val examples: List<Pair<String, String>>,
    val commonMistake: Pair<String, String>
)

data class AchievementBadge(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val descriptionBn: String,
    val unlocked: Boolean,
    val iconKey: String
)

data class DailyMission(
    val id: String,
    val titleBn: String,
    val progress: Int,
    val target: Int,
    val xpBonus: Int,
    val coinBonus: Int = 15,
    val isWeekly: Boolean = false,
    val claimed: Boolean = false,
    val claimKey: String = ""
)

sealed interface ShopPurchaseResult {
    data class Success(val messageBn: String) : ShopPurchaseResult
    data class InsufficientCoins(val needed: Int) : ShopPurchaseResult
    data class AlreadyOwned(val messageBn: String) : ShopPurchaseResult
    data class Failed(val messageBn: String) : ShopPurchaseResult
}

data class PlacementQuestion(
    val id: String,
    val promptBn: String,
    val englishSnippet: String,
    val options: List<String>,
    val correctIndex: Int,
    val weight: Int
)

data class ChatUiMessage(
    val id: Long = 0,
    val role: String, // "user" or "model"
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isStreaming: Boolean = false
)
