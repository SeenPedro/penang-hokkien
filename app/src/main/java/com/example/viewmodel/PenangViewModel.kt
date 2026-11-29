package com.example.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AudioRecorderHelper
import com.example.ai.PenangAiRepository
import com.example.data.DailyQuizStats
import com.example.data.PenangCurriculumRepository
import com.example.data.UserProgressRepository
import com.example.model.AudioTranslationResult
import com.example.model.ChatMessage
import com.example.model.GroundingSource
import com.example.model.HokkienTopic
import com.example.model.ImageResolutionOption
import com.example.model.PhotoAnalysisResult
import com.example.model.SavedPhrase
import com.example.model.TopicGroup
import com.example.model.TranslationDirection
import com.example.model.TranslationResult
import com.google.firebase.ai.Chat
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "PenangViewModel"

sealed interface AiTaskState<out T> {
    data object Idle : AiTaskState<Nothing>
    data object Loading : AiTaskState<Nothing>
    data class Success<T>(val data: T) : AiTaskState<T>
    data class Error(val message: String) : AiTaskState<Nothing>
}

class PenangViewModel(application: Application) : AndroidViewModel(application) {

    private val aiRepository = PenangAiRepository()
    private val progressRepository = UserProgressRepository(application)
    private val audioRecorder = AudioRecorderHelper(application)

    // --- Learning & 77 Topics State ---
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedGroup = MutableStateFlow<TopicGroup?>(null)
    val selectedGroup: StateFlow<TopicGroup?> = _selectedGroup.asStateFlow()

    val filteredTopics: StateFlow<List<HokkienTopic>> = combine(
        _searchQuery,
        _selectedGroup
    ) { query, group ->
        PenangCurriculumRepository.filterTopics(query, group)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PenangCurriculumRepository.allTopics
    )

    val bookmarkedPhraseIds: StateFlow<Set<String>> = progressRepository.bookmarkedPhraseIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    val completedTopicIds: StateFlow<Set<Int>> = progressRepository.completedTopicIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    val quizCorrectCount: StateFlow<Int> = progressRepository.quizCorrectCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    val dailyQuizStats: StateFlow<DailyQuizStats> = progressRepository.dailyQuizStats
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DailyQuizStats())

    val savedCustomPhrases: StateFlow<List<SavedPhrase>> = progressRepository.savedCustomPhrases
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _topicDeepDiveState = MutableStateFlow<AiTaskState<String>>(AiTaskState.Idle)
    val topicDeepDiveState: StateFlow<AiTaskState<String>> = _topicDeepDiveState.asStateFlow()

    // --- Live Translator State ---
    private val _direction = MutableStateFlow(TranslationDirection.EN_TO_PH)
    val direction: StateFlow<TranslationDirection> = _direction.asStateFlow()

    private val _translatorInput = MutableStateFlow("")
    val translatorInput: StateFlow<String> = _translatorInput.asStateFlow()

    private val _translationState = MutableStateFlow<AiTaskState<TranslationResult>>(AiTaskState.Idle)
    val translationState: StateFlow<AiTaskState<TranslationResult>> = _translationState.asStateFlow()

    private val _deepExplainState = MutableStateFlow<AiTaskState<String>>(AiTaskState.Idle)
    val deepExplainState: StateFlow<AiTaskState<String>> = _deepExplainState.asStateFlow()

    private val _isRecording = MutableStateFlow(false)
    val isRecording: StateFlow<Boolean> = _isRecording.asStateFlow()

    private val _recordingSeconds = MutableStateFlow(0)
    val recordingSeconds: StateFlow<Int> = _recordingSeconds.asStateFlow()

    private val _audioState = MutableStateFlow<AiTaskState<AudioTranslationResult>>(AiTaskState.Idle)
    val audioState: StateFlow<AiTaskState<AudioTranslationResult>> = _audioState.asStateFlow()

    private val _selectedPhoto = MutableStateFlow<Bitmap?>(null)
    val selectedPhoto: StateFlow<Bitmap?> = _selectedPhoto.asStateFlow()

    private val _photoState = MutableStateFlow<AiTaskState<PhotoAnalysisResult>>(AiTaskState.Idle)
    val photoState: StateFlow<AiTaskState<PhotoAnalysisResult>> = _photoState.asStateFlow()

    // --- Multi-turn Tutor Chat State ---
    private val _useLiveGrounding = MutableStateFlow(true)
    val useLiveGrounding: StateFlow<Boolean> = _useLiveGrounding.asStateFlow()

    private var activeChat: Chat? = null

    private val _chatMessages = MutableStateFlow(
        listOf(
            ChatMessage(
                id = "welcome_1",
                text = "Ho2! Welcome to Penang! I'm Uncle Beng, your friendly George Town Hokkien guide. " +
                    "Ask me how to order at hawker stalls, practice Taiji tones, or toggle Live Search & Maps to find great Char Koay Teow nearby!",
                isUser = false
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isChatStreaming = MutableStateFlow(false)
    val isChatStreaming: StateFlow<Boolean> = _isChatStreaming.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    // --- Visual Flashcard Image Studio State ---
    private val _imageResolution = MutableStateFlow(ImageResolutionOption.RES_1K)
    val imageResolution: StateFlow<ImageResolutionOption> = _imageResolution.asStateFlow()

    private val _imageGenState = MutableStateFlow<AiTaskState<Bitmap>>(AiTaskState.Idle)
    val imageGenState: StateFlow<AiTaskState<Bitmap>> = _imageGenState.asStateFlow()

    private var recordingTimerJob: Job? = null

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onGroupSelected(group: TopicGroup?) {
        _selectedGroup.value = group
    }

    fun togglePhraseBookmark(phraseId: String) {
        viewModelScope.launch {
            progressRepository.togglePhraseBookmark(phraseId)
        }
    }

    fun saveTranslationBookmark(result: TranslationResult) {
        viewModelScope.launch {
            progressRepository.saveCustomTranslation(
                SavedPhrase(
                    id = "tr_${result.hokkienTaiji.hashCode()}",
                    taiji = result.hokkienTaiji,
                    phonetic = result.easyPronunciation,
                    english = result.sourceText,
                    note = result.culturalTip
                )
            )
        }
    }

    fun removeCustomPhrase(phraseId: String) {
        viewModelScope.launch {
            progressRepository.removeCustomTranslation(phraseId)
        }
    }

    fun recordTopicQuizResult(topicId: Int, isCorrect: Boolean) {
        viewModelScope.launch {
            progressRepository.markTopicCompleted(topicId, isCorrect)
        }
    }

    fun recordDailyQuizRound(correctCount: Int, pointsEarned: Int) {
        viewModelScope.launch {
            progressRepository.recordDailyQuizRound(correctCount, pointsEarned)
        }
    }

    fun clearTopicDeepDive() {
        _topicDeepDiveState.value = AiTaskState.Idle
    }

    fun requestTopicDeepDive(topic: HokkienTopic) {
        viewModelScope.launch {
            _topicDeepDiveState.value = AiTaskState.Loading
            try {
                val reply = aiRepository.explainDeeply(
                    topicOrPhrase = topic.title,
                    contextQuestion = "Give a Penang visitor 3 extra natural street sentences, Taiji tone notes, and cultural context for '${topic.title}'."
                )
                _topicDeepDiveState.value = AiTaskState.Success(reply)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Topic deep dive error", e)
                _topicDeepDiveState.value = AiTaskState.Error(e.localizedMessage ?: "Failed to generate deep dive.")
            }
        }
    }

    // --- Live Translator actions ---
    fun setDirection(direction: TranslationDirection) {
        _direction.value = direction
    }

    fun updateTranslatorInput(text: String) {
        _translatorInput.value = text
    }

    fun translateQuickPhrase(phrase: String) {
        _translatorInput.value = phrase
        translateText(phrase)
    }

    fun translateText(textOverride: String? = null) {
        val query = (textOverride ?: _translatorInput.value).trim()
        if (query.isEmpty()) return

        viewModelScope.launch {
            _translationState.value = AiTaskState.Loading
            _deepExplainState.value = AiTaskState.Idle
            try {
                val res = aiRepository.translateFast(query, _direction.value)
                _translationState.value = AiTaskState.Success(res)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Translate text failed", e)
                _translationState.value = AiTaskState.Error(e.localizedMessage ?: "Translation failed.")
            }
        }
    }

    fun explainCurrentTranslationDeeply() {
        val current = (_translationState.value as? AiTaskState.Success)?.data ?: return
        viewModelScope.launch {
            _deepExplainState.value = AiTaskState.Loading
            try {
                val detail = aiRepository.explainDeeply(
                    topicOrPhrase = current.hokkienTaiji,
                    contextQuestion = "Explain the tones, word origins, and local Penang usage of '${current.hokkienTaiji}' (meaning: '${current.sourceText}')."
                )
                _deepExplainState.value = AiTaskState.Success(detail)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Deep explanation failed", e)
                _deepExplainState.value = AiTaskState.Error(e.localizedMessage ?: "Deep explanation failed.")
            }
        }
    }

    fun startVoiceRecording() {
        try {
            audioRecorder.startRecording()
            _isRecording.value = true
            _recordingSeconds.value = 0
            _audioState.value = AiTaskState.Idle
            recordingTimerJob?.cancel()
            recordingTimerJob = viewModelScope.launch {
                while (_isRecording.value) {
                    delay(1_000L)
                    _recordingSeconds.value += 1
                    if (_recordingSeconds.value >= 25) {
                        stopVoiceRecordingAndTranslate()
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Start recording failed", e)
            _isRecording.value = false
            _audioState.value = AiTaskState.Error(e.localizedMessage ?: "Could not start microphone recording.")
        }
    }

    fun stopVoiceRecordingAndTranslate() {
        recordingTimerJob?.cancel()
        recordingTimerJob = null
        _isRecording.value = false
        val bytes = audioRecorder.stopRecordingAndReadBytes()
        if (bytes == null || bytes.size < 500) {
            _audioState.value = AiTaskState.Error("No clear audio captured. Hold or tap to speak for 1-2 seconds.")
            return
        }

        viewModelScope.launch {
            _audioState.value = AiTaskState.Loading
            try {
                val res = aiRepository.transcribeAndTranslateAudio(bytes, _direction.value)
                _audioState.value = AiTaskState.Success(res)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Audio transcription failed", e)
                _audioState.value = AiTaskState.Error(e.localizedMessage ?: "Audio transcription failed.")
            }
        }
    }

    fun analyzeSelectedPhoto(bitmap: Bitmap) {
        _selectedPhoto.value = bitmap
        viewModelScope.launch {
            _photoState.value = AiTaskState.Loading
            try {
                val res = aiRepository.analyzePenangPhoto(bitmap)
                _photoState.value = AiTaskState.Success(res)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Photo analysis failed", e)
                _photoState.value = AiTaskState.Error(e.localizedMessage ?: "Photo analysis failed.")
            }
        }
    }

    // --- Tutor Chat Actions ---
    fun toggleLiveGrounding(enabled: Boolean) {
        if (_useLiveGrounding.value != enabled) {
            _useLiveGrounding.value = enabled
            activeChat = null // Recreate chat session with updated tool config on next message
        }
    }

    fun resetChat() {
        activeChat = null
        _chatError.value = null
        _chatMessages.value = listOf(
            ChatMessage(
                id = "welcome_${System.currentTimeMillis()}",
                text = "Ho2! Ready for a fresh Penang Hokkien practice session. Where in George Town are you heading next?",
                isUser = false
            )
        )
    }

    fun sendTutorMessage(userInput: String) {
        val text = userInput.trim()
        if (text.isEmpty() || _isChatStreaming.value) return

        val userMsg = ChatMessage(id = "u_${System.currentTimeMillis()}", text = text, isUser = true)
        val botId = "m_${System.currentTimeMillis() + 1}"
        val placeholderBot = ChatMessage(id = botId, text = "", isUser = false, isStreaming = true)

        _chatMessages.value = _chatMessages.value + userMsg + placeholderBot
        _chatError.value = null
        _isChatStreaming.value = true

        viewModelScope.launch {
            val chatSession = activeChat ?: aiRepository.startTutorChat(_useLiveGrounding.value).also {
                activeChat = it
            }
            val buffer = StringBuilder()
            val collectedSources = mutableListOf<GroundingSource>()
            try {
                withTimeout(60_000L) {
                    aiRepository.streamTutorReply(chatSession, text).collect { chunk ->
                        chunk.text?.let { buffer.append(it) }
                        val newSources = aiRepository.extractGroundingSources(chunk)
                        for (src in newSources) {
                            if (collectedSources.none { it.uri == src.uri }) {
                                collectedSources.add(src)
                            }
                        }
                        val currentText = buffer.toString()
                        _chatMessages.value = _chatMessages.value.map { msg ->
                            if (msg.id == botId) {
                                msg.copy(text = currentText, sources = collectedSources.toList(), isStreaming = true)
                            } else msg
                        }
                    }
                }
                val finalText = buffer.toString().ifBlank { "Pai4 seh3, I didn't catch that. Try asking again!" }
                _chatMessages.value = _chatMessages.value.map { msg ->
                    if (msg.id == botId) {
                        msg.copy(text = finalText, sources = collectedSources.toList(), isStreaming = false)
                    } else msg
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor chat failed", e)
                _chatMessages.value = _chatMessages.value.filterNot { it.id == botId && it.text.isBlank() }
                    .map { if (it.id == botId) it.copy(isStreaming = false) else it }
                _chatError.value = e.localizedMessage ?: "Tutor response failed."
            } finally {
                _isChatStreaming.value = false
            }
        }
    }

    // --- Visual Flashcard Studio Actions ---
    fun setImageResolution(option: ImageResolutionOption) {
        _imageResolution.value = option
    }

    fun generateFlashcardArt(prompt: String) {
        val clean = prompt.trim()
        if (clean.isEmpty()) return
        viewModelScope.launch {
            _imageGenState.value = AiTaskState.Loading
            try {
                val bitmap = aiRepository.generateCulturalFlashcardImage(clean, _imageResolution.value)
                _imageGenState.value = AiTaskState.Success(bitmap)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Image generation failed", e)
                _imageGenState.value = AiTaskState.Error(e.localizedMessage ?: "Image generation failed.")
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioRecorder.stopAndRelease()
    }
}
