package com.example.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.model.AudioTranslationResult
import com.example.model.GroundingSource
import com.example.model.ImageResolutionOption
import com.example.model.PhotoAnalysisResult
import com.example.model.TranslationDirection
import com.example.model.TranslationResult
import com.google.firebase.Firebase
import com.google.firebase.ai.Chat
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.AspectRatio
import com.google.firebase.ai.type.GenerateContentResponse
import com.google.firebase.ai.type.ImageConfig
import com.google.firebase.ai.type.ImagePart
import com.google.firebase.ai.type.ImageSize
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "PenangAiRepository"

class PenangAiRepository {

    private val translationSchema = Schema.obj(
        properties = mapOf(
            "hokkienTaiji" to Schema.string("Penang Hokkien in Taiji Romanisation with tone numbers 1-4"),
            "easyPronunciation" to Schema.string("Friendly syllable-by-syllable pronunciation for English/Malay visitors"),
            "targetMeaning" to Schema.string("Clear English & Bahasa Melayu meaning"),
            "literalBreakdown" to Schema.string("Word-by-word literal breakdown of the phrase"),
            "culturalTip" to Schema.string("Practical Penang hawker, heritage, or etiquette tip")
        )
    )

    private val audioSchema = Schema.obj(
        properties = mapOf(
            "transcript" to Schema.string("Exact transcription of the spoken audio"),
            "detectedLanguage" to Schema.string("Detected language such as English, Malay, Mandarin, or Penang Hokkien"),
            "hokkienTaiji" to Schema.string("Penang Hokkien translation in Taiji Romanisation"),
            "easyPronunciation" to Schema.string("Visitor-friendly phonetic pronunciation"),
            "meaning" to Schema.string("Clear English meaning"),
            "culturalTip" to Schema.string("Helpful local context tip")
        )
    )

    private val photoSchema = Schema.obj(
        properties = mapOf(
            "sceneSummary" to Schema.string("Short description of the Penang menu, street sign, or dish"),
            "detectedItems" to Schema.array(Schema.string(), "Key dishes, signs, or words found in the photo"),
            "hokkienPhrase" to Schema.string("Useful Penang Hokkien phrase in Taiji Romanisation to order or respond"),
            "easyPronunciation" to Schema.string("Easy phonetic pronunciation for visitors"),
            "visitorTip" to Schema.string("Practical Penang local cultural or ordering tip")
        )
    )

    private val fastTranslatorModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = translationSchema
                temperature = 0.2f
            },
            systemInstruction = content {
                text(
                    "You are an expert Penang Hokkien linguist using Taiji Romanisation (tones 1, 2, 3, 4; e.g. 'jiak4', 'wa1', 'lu1', 'ho2'). " +
                        "Always reflect authentic Penang Northern Hokkien usage including Malay/English loanwords common in George Town."
                )
            }
        )
    }

    // Deep reasoning mode with ThinkingLevel.HIGH and NO maxOutputTokens set
    private val deepThinkingModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-argon",
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.HIGH
                }
            },
            systemInstruction = content {
                text(
                    "You are a Penang Hokkien heritage scholar. Explain Taiji Romanisation, tone sandhi, " +
                        "Hokkien-Malay-English etymology, and Penang street culture with clarity and warmth."
                )
            }
        )
    }

    private val audioTranscribeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = audioSchema
                temperature = 0.2f
            }
        )
    }

    private val photoAnalyzerModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = photoSchema
                temperature = 0.3f
            }
        )
    }

    private val groundedChatModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            tools = listOf(Tool.googleSearch(), Tool.googleMaps()),
            systemInstruction = content {
                text(
                    "You are 'Uncle Beng', a warm, witty Penang local Hokkien tutor and George Town guide. " +
                        "Help visitors learn Penang Hokkien using Taiji Romanisation (with tone numbers 1-4 and easy phonetic spelling), " +
                        "and use Google Search or Google Maps grounding when asked about real Penang hawker stalls, streets, or events."
                )
            }
        )
    }

    private val standardChatModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            systemInstruction = content {
                text(
                    "You are 'Uncle Beng', a warm, witty Penang local Hokkien tutor and George Town guide. " +
                        "Keep answers fun, encouraging, and practical for visitors. Always show Penang Hokkien in Taiji Romanisation plus easy phonetics."
                )
            }
        )
    }

    fun startTutorChat(useLiveGrounding: Boolean): Chat {
        val model = if (useLiveGrounding) groundedChatModel else standardChatModel
        return model.startChat()
    }

    fun streamTutorReply(chat: Chat, message: String): Flow<GenerateContentResponse> {
        return chat.sendMessageStream(message).flowOn(Dispatchers.IO)
    }

    suspend fun translateFast(
        input: String,
        direction: TranslationDirection
    ): TranslationResult = withContext(Dispatchers.IO) {
        try {
            val prompt = """
                Translate the following from ${direction.sourceLanguage} to ${direction.targetLanguage}.
                Input: "$input"
                Provide authentic Penang Hokkien (Taiji Romanisation with tone numbers 1-4), easy phonetic pronunciation for visitors,
                literal word-by-word breakdown, clear meaning, and a short Penang cultural or hawker tip.
            """.trimIndent()

            val response = withTimeout(60_000L) {
                fastTranslatorModel.generateContent(prompt)
            }
            val raw = response.text ?: throw IllegalStateException("Empty translation response.")
            val json = JSONObject(raw)
            TranslationResult(
                sourceText = input,
                hokkienTaiji = json.getString("hokkienTaiji"),
                easyPronunciation = json.getString("easyPronunciation"),
                targetMeaning = json.getString("targetMeaning"),
                literalBreakdown = json.getString("literalBreakdown"),
                culturalTip = json.getString("culturalTip"),
                modelTag = "Fast Live • Flash-Lite",
                isDeepThinking = false
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Fast translation timed out", e)
            throw IllegalStateException("Translation timed out. Please try again.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Fast translation failed", e)
            throw e
        }
    }

    suspend fun explainDeeply(
        topicOrPhrase: String,
        contextQuestion: String
    ): String = withContext(Dispatchers.IO) {
        try {
            val prompt = """
                A visitor in Penang wants a deep, clear explanation about Penang Hokkien:
                Subject: "$topicOrPhrase"
                Question: "$contextQuestion"
                Break down:
                1. Exact Taiji Romanisation & tone behavior (tone sandhi in Penang Hokkien)
                2. Word origins (Min Nan roots, Malay loanwords, or English loanwords)
                3. Real-life Penang street examples (Armenian Street, Chowrasta, Gurney Drive, kopitiam)
                4. Fun cultural memory trick so a visitor remembers it instantly.
            """.trimIndent()

            val response = withTimeout(60_000L) {
                deepThinkingModel.generateContent(prompt)
            }
            response.text?.takeIf { it.isNotBlank() }
                ?: throw IllegalStateException("Deep explainer returned an empty response.")
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Deep explanation timed out", e)
            throw IllegalStateException("Deep thinking explanation timed out after 60s.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Deep explanation failed", e)
            throw e
        }
    }

    suspend fun transcribeAndTranslateAudio(
        audioBytes: ByteArray,
        direction: TranslationDirection
    ): AudioTranslationResult = withContext(Dispatchers.IO) {
        try {
            val requestContent = content {
                inlineData(audioBytes, "audio/mp4")
                text(
                    "Listen carefully to this spoken audio (which may be English, Bahasa Melayu, Mandarin, or Penang Hokkien). " +
                        "Transcribe what was said accurately, identify the language, and translate it for a Penang visitor " +
                        "according to direction ${direction.sourceLanguage} -> ${direction.targetLanguage}. " +
                        "Always include Penang Hokkien in Taiji Romanisation and easy visitor phonetics."
                )
            }
            val response = withTimeout(60_000L) {
                audioTranscribeModel.generateContent(requestContent)
            }
            val raw = response.text ?: throw IllegalStateException("Empty audio transcription response.")
            val json = JSONObject(raw)
            AudioTranslationResult(
                transcript = json.getString("transcript"),
                detectedLanguage = json.getString("detectedLanguage"),
                hokkienTaiji = json.getString("hokkienTaiji"),
                easyPronunciation = json.getString("easyPronunciation"),
                meaning = json.getString("meaning"),
                culturalTip = json.getString("culturalTip")
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Audio transcription timed out", e)
            throw IllegalStateException("Audio transcription timed out. Try a shorter phrase.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Audio transcription failed", e)
            throw e
        }
    }

    suspend fun analyzePenangPhoto(bitmap: Bitmap): PhotoAnalysisResult = withContext(Dispatchers.IO) {
        try {
            val requestContent = content {
                image(bitmap)
                text(
                    "Analyze this photo taken by a visitor in Penang (could be a hawker stall menu, street sign, market item, or local dish). " +
                        "Identify what is shown, list key items/dishes/words, and give the best Penang Hokkien phrase in Taiji Romanisation " +
                        "with easy pronunciation and a helpful local tip."
                )
            }
            val response = withTimeout(60_000L) {
                photoAnalyzerModel.generateContent(requestContent)
            }
            val raw = response.text ?: throw IllegalStateException("Empty photo analysis response.")
            val json = JSONObject(raw)
            val itemsJson = json.getJSONArray("detectedItems")
            val items = (0 until itemsJson.length()).map { itemsJson.getString(it) }
            PhotoAnalysisResult(
                sceneSummary = json.getString("sceneSummary"),
                detectedItems = items,
                hokkienPhrase = json.getString("hokkienPhrase"),
                easyPronunciation = json.getString("easyPronunciation"),
                visitorTip = json.getString("visitorTip")
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Photo analysis timed out", e)
            throw IllegalStateException("Photo analysis timed out.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Photo analysis failed", e)
            throw e
        }
    }

    suspend fun generateCulturalFlashcardImage(
        promptText: String,
        resolution: ImageResolutionOption
    ): Bitmap = withContext(Dispatchers.IO) {
        try {
            val targetSize = when (resolution) {
                ImageResolutionOption.RES_1K -> ImageSize.SIZE_1K
                ImageResolutionOption.RES_2K -> ImageSize.SIZE_2K
                ImageResolutionOption.RES_4K -> ImageSize.SIZE_4K
            }
            val imageModel = Firebase.ai.generativeModel(
                modelName = "gemini-3-pro-image",
                generationConfig = generationConfig {
                    responseModalities = listOf(ResponseModality.IMAGE)
                    imageConfig = ImageConfig.builder()
                        .setAspectRatio(AspectRatio.SQUARE_1x1)
                        .setImageSize(targetSize)
                        .build()
                }
            )
            val fullPrompt = "Vibrant Peranakan heritage editorial illustration for a Penang Hokkien visual flashcard: " +
                "$promptText. Set against George Town Penang cultural details, warm sunlight, crisp flat-vector artistry, no overlaid text."
            val response = withTimeout(60_000L) {
                imageModel.generateContent(fullPrompt)
            }
            val imagePart = response.candidates.firstOrNull()
                ?.content?.parts?.filterIsInstance<ImagePart>()
                ?.firstOrNull()
            imagePart?.image ?: throw IllegalStateException("No image was returned by the model.")
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Image generation timed out", e)
            throw IllegalStateException("Image generation timed out after 60 seconds.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Image generation failed", e)
            throw e
        }
    }

    fun extractGroundingSources(response: GenerateContentResponse): List<GroundingSource> {
        val chunks = response.candidates.firstOrNull()?.groundingMetadata?.groundingChunks.orEmpty()
        val results = mutableListOf<GroundingSource>()
        for (chunk in chunks) {
            chunk.web?.let { web ->
                val uri = web.uri
                if (!uri.isNullOrBlank()) {
                    results.add(GroundingSource(title = web.title ?: web.domain ?: "Web Source", uri = uri, isMaps = false))
                }
            }
            chunk.maps?.let { maps ->
                val uri = maps.uri
                if (!uri.isNullOrBlank()) {
                    results.add(GroundingSource(title = maps.title ?: "Google Maps Place", uri = uri, isMaps = true))
                }
            }
        }
        return results.distinctBy { it.uri }
    }
}
