package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ai.AriyanCoachEngine
import com.example.ai.GeneratedQuizQuestion
import com.example.data.model.ChatUiMessage
import com.example.data.repository.LearningRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

sealed interface QuizGenState {
    data object Idle : QuizGenState
    data object Loading : QuizGenState
    data class Success(val questions: List<GeneratedQuizQuestion>, val topic: String) : QuizGenState
    data class Error(val message: String) : QuizGenState
}

class AiTutorViewModel(
    private val coachEngine: AriyanCoachEngine,
    private val repository: LearningRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatUiMessage>>(emptyList())
    val messages: StateFlow<List<ChatUiMessage>> = _messages.asStateFlow()

    private val _isSending = MutableStateFlow(false)
    val isSending: StateFlow<Boolean> = _isSending.asStateFlow()

    private val _streamingText = MutableStateFlow<String?>(null)
    val streamingText: StateFlow<String?> = _streamingText.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _quizState = MutableStateFlow<QuizGenState>(QuizGenState.Idle)
    val quizState: StateFlow<QuizGenState> = _quizState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.chatMessagesFlow.collectLatest { entities ->
                _messages.value = entities.map {
                    ChatUiMessage(id = it.id, role = it.role, text = it.text, timestamp = it.timestamp)
                }
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun sendMessage(userText: String, learnerLevel: String, completedModules: Int) {
        val clean = userText.trim()
        if (clean.isEmpty() || _isSending.value) return
        _errorMessage.value = null
        _isSending.value = true

        viewModelScope.launch {
            try {
                repository.saveChatMessage("user", clean)
                val reply = coachEngine.replyToRobin(clean, learnerLevel, completedModules)
                repository.saveChatMessage("model", reply)
                repository.addBonusXp(5, "আরিয়ান গুরু প্র্যাকটিস")
            } finally {
                _streamingText.value = null
                _isSending.value = false
            }
        }
    }

    fun generateMiniQuiz(topic: String, learnerLevel: String, weakAreas: List<String>) {
        val questions = coachEngine.generateMiniQuiz(topic)
        _quizState.value = QuizGenState.Success(questions, topic)
    }

    fun rewardQuizCompletion(score: Int, total: Int) {
        viewModelScope.launch {
            repository.addBonusXp(15 + score * 5, "কুইজ সম্পন্ন ($score/$total)")
        }
    }

    fun resetQuiz() {
        _quizState.value = QuizGenState.Idle
    }

    fun clearChat() {
        viewModelScope.launch { repository.clearChatHistory() }
    }

    class Factory(
        private val coachEngine: AriyanCoachEngine,
        private val repository: LearningRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AiTutorViewModel(coachEngine, repository) as T
        }
    }
}
