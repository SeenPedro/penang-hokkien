package com.example.ui

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class SpeechHelper(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false

    private val _playingUtteranceId = MutableStateFlow<String?>(null)
    val playingUtteranceId: StateFlow<String?> = _playingUtteranceId.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("en", "MY"))
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.US)
                }
                tts?.setSpeechRate(0.82f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _playingUtteranceId.value = utteranceId
                    }

                    override fun onDone(utteranceId: String?) {
                        if (_playingUtteranceId.value == utteranceId) {
                            _playingUtteranceId.value = null
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        if (_playingUtteranceId.value == utteranceId) {
                            _playingUtteranceId.value = null
                        }
                    }
                })
                isReady = true
            }
        }
    }

    fun speakPhonetic(text: String, utteranceKey: String = "cue_${System.currentTimeMillis()}") {
        if (!isReady) return
        _playingUtteranceId.value = utteranceKey
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceKey)
    }

    fun stop() {
        tts?.stop()
        _playingUtteranceId.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isReady = false
        _playingUtteranceId.value = null
    }
}
