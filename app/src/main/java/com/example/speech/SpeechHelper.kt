package com.example.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

enum class SpeakingState(val labelBn: String) {
    READY("বলতে প্রস্তুত"),
    LISTENING("শুনছি... এখন বলো"),
    PROCESSING("যাচাই করছি..."),
    CORRECT("চমৎকার হয়েছে!"),
    TRY_AGAIN("আবার চেষ্টা করো"),
    MIC_UNAVAILABLE("মাইক্রোফোন সেবা পাওয়া যায়নি")
}

data class PronunciationResult(
    val spokenText: String,
    val expectedText: String,
    val scorePercent: Int,
    val matchedWords: Int,
    val totalWords: Int,
    val feedbackBn: String,
    val feedbackEn: String
)

/**
 * Hardened AR.6.0.6 SpeechHelper:
 * - Single SpeechRecognizer lifecycle guard (prevents concurrent recognizers & stuck listening screens)
 * - Runs recognizer creation/destroy strictly on the Android main thread
 * - Handles all SpeechRecognizer error codes, timeouts, empty results, and missing services gracefully
 * - Honest word-match feedback (does not falsely claim acoustic pronunciation grading)
 */
class SpeechHelper(private val context: Context) {

    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var sessionActive = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _speakingState = MutableStateFlow(SpeakingState.READY)
    val speakingState: StateFlow<SpeakingState> = _speakingState.asStateFlow()

    private val _recognizedText = MutableStateFlow("")
    val recognizedText: StateFlow<String> = _recognizedText.asStateFlow()

    private val _speechError = MutableStateFlow<String?>(null)
    val speechError: StateFlow<String?> = _speechError.asStateFlow()

    private val safetyTimeoutRunnable = Runnable {
        if (sessionActive) {
            destroyRecognizerInternal()
            _speakingState.value = SpeakingState.TRY_AGAIN
            _speechError.value = "সময় শেষ হয়েছে। আবার মাইকে ট্যাপ করো অথবা নিচে লিখে অনুশীলন করো।"
        }
    }

    val isRecognitionAvailable: Boolean
        get() = try {
            SpeechRecognizer.isRecognitionAvailable(context)
        } catch (e: Exception) {
            Log.w("SpeechHelper", "Unable to query SpeechRecognizer availability", e)
            false
        }

    init {
        if (!isRecognitionAvailable) {
            _speakingState.value = SpeakingState.MIC_UNAVAILABLE
        }
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val result = tts?.setLanguage(Locale.US)
                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        tts?.setLanguage(Locale.ENGLISH)
                    }
                    isTtsReady = true
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _isSpeaking.value = true
                        }

                        override fun onDone(utteranceId: String?) {
                            _isSpeaking.value = false
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _isSpeaking.value = false
                        }
                    })
                } else {
                    Log.w("SpeechHelper", "TTS initialization status: $status")
                }
            }
        } catch (e: Exception) {
            Log.e("SpeechHelper", "Failed to initialize TextToSpeech", e)
        }
    }

    fun speak(text: String, slow: Boolean = false, soundEnabled: Boolean = true) {
        if (!soundEnabled || text.isBlank()) return
        val engine = tts
        if (!isTtsReady || engine == null) {
            _speechError.value = "এই ডিভাইসে অডিও ভয়েস এখন প্রস্তুত নয়।"
            return
        }
        try {
            engine.setSpeechRate(if (slow) 0.64f else 0.96f)
            engine.setPitch(1.0f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "utter_${System.currentTimeMillis()}")
        } catch (e: Exception) {
            Log.e("SpeechHelper", "TTS speak failed", e)
            _isSpeaking.value = false
        }
    }

    fun stopSpeaking() {
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        _isSpeaking.value = false
    }

    fun resetState() {
        _speechError.value = null
        _recognizedText.value = ""
        _speakingState.value = if (isRecognitionAvailable) SpeakingState.READY else SpeakingState.MIC_UNAVAILABLE
    }

    fun markResultState(isGood: Boolean) {
        _speakingState.value = if (isGood) SpeakingState.CORRECT else SpeakingState.TRY_AGAIN
    }

    fun startListening(onResult: (String) -> Unit, onError: (String) -> Unit) {
        mainHandler.post {
            _speechError.value = null
            _recognizedText.value = ""

            if (!isRecognitionAvailable) {
                val msg = "এই ডিভাইসে ভয়েস রিকগনিশন সেবা পাওয়া যায়নি। নিচে লিখে বা শুনে অনুশীলন করো!"
                _speechError.value = msg
                _speakingState.value = SpeakingState.MIC_UNAVAILABLE
                onError(msg)
                return@post
            }

            // Always cleanly destroy any previous instance so two recognizers never collide
            destroyRecognizerInternal()
            stopSpeaking()

            try {
                val recognizer = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
                speechRecognizer = recognizer
                sessionActive = true
                _speakingState.value = SpeakingState.LISTENING
                _isListening.value = true

                // Prevent permanently stuck listening UI on buggy OEM recognizers
                mainHandler.removeCallbacks(safetyTimeoutRunnable)
                mainHandler.postDelayed(safetyTimeoutRunnable, 12_000L)

                recognizer.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _isListening.value = true
                        _speakingState.value = SpeakingState.LISTENING
                    }

                    override fun onBeginningOfSpeech() {
                        _speakingState.value = SpeakingState.LISTENING
                    }

                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}

                    override fun onEndOfSpeech() {
                        _isListening.value = false
                        if (sessionActive) {
                            _speakingState.value = SpeakingState.PROCESSING
                        }
                    }

                    override fun onError(error: Int) {
                        mainHandler.removeCallbacks(safetyTimeoutRunnable)
                        destroyRecognizerInternal()
                        val msg = when (error) {
                            SpeechRecognizer.ERROR_AUDIO -> "অডিও রেকর্ড করতে সমস্যা হয়েছে। আবার চেষ্টা করো।"
                            SpeechRecognizer.ERROR_NO_MATCH -> "ভালো করে শোনা যায়নি। আরেকটু ধীরে স্পষ্ট করে বলো।"
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "কোনো কথা শোনা যায়নি। মাইকে ট্যাপ করে আবার বলো।"
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "মাইক্রোফোন অনুমতি দেওয়া হয়নি। নিচে লিখে অনুশীলন করতে পারো।"
                            SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                "নেটওয়ার্ক সমস্যা হয়েছে। নিচে লিখে অথবা শুনে এগিয়ে যাও।"
                            SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "মাইক্রোফোন ব্যস্ত আছে। দুই সেকেন্ড পর আবার চেষ্টা করো।"
                            SpeechRecognizer.ERROR_CLIENT -> "ভয়েস সেশন বন্ধ হয়েছে। আবার ট্যাপ করো।"
                            SpeechRecognizer.ERROR_SERVER -> "ভয়েস সার্ভার এখন সাড়া দিচ্ছে না।"
                            else -> "ভয়েস ইনপুট এখন কাজ করেনি। নিচে লিখে অনুশীলন করতে পারো।"
                        }
                        _speechError.value = msg
                        _speakingState.value = if (error == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS) {
                            SpeakingState.MIC_UNAVAILABLE
                        } else {
                            SpeakingState.TRY_AGAIN
                        }
                        onError(msg)
                    }

                    override fun onResults(results: Bundle?) {
                        mainHandler.removeCallbacks(safetyTimeoutRunnable)
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val best = matches?.firstOrNull()?.trim().orEmpty()
                        destroyRecognizerInternal()
                        _recognizedText.value = best
                        if (best.isNotBlank()) {
                            onResult(best)
                        } else {
                            val msg = "কোনো শব্দ শনাক্ত হয়নি। আবার বলো অথবা লিখে দাও।"
                            _speechError.value = msg
                            _speakingState.value = SpeakingState.TRY_AGAIN
                            onError(msg)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            .orEmpty()
                        if (partial.isNotBlank()) {
                            _recognizedText.value = partial
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })

                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                    putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 1500L)
                }
                recognizer.startListening(intent)
            } catch (e: Exception) {
                Log.e("SpeechHelper", "SpeechRecognizer start failed", e)
                mainHandler.removeCallbacks(safetyTimeoutRunnable)
                destroyRecognizerInternal()
                val msg = "মাইক্রোফোন চালু করা যায়নি। নিচে লিখে অনুশীলন করো।"
                _speechError.value = msg
                _speakingState.value = SpeakingState.MIC_UNAVAILABLE
                onError(msg)
            }
        }
    }

    fun stopListening() {
        mainHandler.post {
            mainHandler.removeCallbacks(safetyTimeoutRunnable)
            destroyRecognizerInternal()
            if (_speakingState.value == SpeakingState.LISTENING || _speakingState.value == SpeakingState.PROCESSING) {
                _speakingState.value = SpeakingState.READY
            }
        }
    }

    private fun destroyRecognizerInternal() {
        sessionActive = false
        _isListening.value = false
        val current = speechRecognizer
        speechRecognizer = null
        if (current != null) {
            try {
                current.stopListening()
            } catch (_: Exception) {
            }
            try {
                current.cancel()
            } catch (_: Exception) {
            }
            try {
                current.destroy()
            } catch (_: Exception) {
            }
        }
    }

    /**
     * Compares recognized text (or typed fallback) against the expected English sentence.
     * Reports word-match progress honestly without claiming acoustic pronunciation grading.
     */
    fun evaluatePronunciation(spoken: String, expected: String): PronunciationResult {
        val cleanSpoken = normalize(spoken)
        val cleanExpected = normalize(expected)
        val expectedWords = cleanExpected.split(" ").filter { it.isNotBlank() }
        val spokenWords = cleanSpoken.split(" ").filter { it.isNotBlank() }
        val matched = if (expectedWords.isEmpty()) 0 else expectedWords.count { it in spokenWords }
        val score = if (expectedWords.isEmpty()) {
            0
        } else if (cleanSpoken == cleanExpected) {
            100
        } else {
            ((matched.toDouble() / expectedWords.size) * 100).toInt().coerceIn(0, 100)
        }

        val (bn, en) = when {
            score >= 85 -> "দারুণ হয়েছে রবিন ভাই! সব মূল শব্দ মিলে গেছে।" to "Great word match!"
            score >= 50 -> "ভালো চেষ্টা! (${matched}/${expectedWords.size} শব্দ মিলেছে) আরেকবার ধীরে চেষ্টা করো।" to "Good try! Repeat once more."
            else -> "কোনো সমস্যা নেই! অডিওটা আবার শুনে ধীরে বলো বা লিখে দাও।" to "Listen again and try slowly."
        }
        return PronunciationResult(spoken, expected, score, matched, expectedWords.size, bn, en)
    }

    fun release() {
        mainHandler.removeCallbacks(safetyTimeoutRunnable)
        destroyRecognizerInternal()
        stopSpeaking()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
        isTtsReady = false
    }

    private fun normalize(input: String): String =
        input.lowercase(Locale.ROOT)
            .replace(Regex("[^a-z0-9\\s]"), "")
            .replace(Regex("\\s+"), " ")
            .trim()
}
