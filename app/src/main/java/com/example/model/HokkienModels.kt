package com.example.model

enum class TopicGroup(val label: String, val badge: String) {
    ESSENTIALS("Lessons & Romanisation", "Start Here"),
    FOOD_MARKET("Food, Durian & Markets", "Hawker"),
    PENANG_PLACES("Penang Places & Streets", "Explore"),
    HOME_LIFE("Home & Everyday Life", "Daily"),
    PEOPLE_CULTURE("People, Idioms & Wit", "Culture"),
    NATURE_WORLD("Nature, Animals & World", "World")
}

data class HokkienPhrase(
    val id: String,
    val taiji: String,
    val phonetic: String,
    val hanzi: String,
    val english: String,
    val malay: String,
    val exampleHokkien: String,
    val exampleEnglish: String,
    val toneNote: String = "Tones 1-4 follow Taiji Romanisation"
)

data class QuizQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class HokkienTopic(
    val id: Int,
    val title: String,
    val subtitle: String,
    val group: TopicGroup,
    val isLessonPath: Boolean = false,
    val culturalTip: String,
    val phrases: List<HokkienPhrase>,
    val quiz: QuizQuestion
)

enum class TranslationDirection(
    val label: String,
    val sourceLanguage: String,
    val targetLanguage: String,
    val hint: String
) {
    EN_TO_PH(
        label = "English → Hokkien",
        sourceLanguage = "English",
        targetLanguage = "Penang Hokkien (Taiji Romanisation)",
        hint = "e.g., How much is one plate of Char Koay Teow?"
    ),
    BM_TO_PH(
        label = "Melayu → Hokkien",
        sourceLanguage = "Bahasa Melayu",
        targetLanguage = "Penang Hokkien (Taiji Romanisation)",
        hint = "e.g., Boleh kurangkan pedas sikit?"
    ),
    ZH_TO_PH(
        label = "Mandarin → Hokkien",
        sourceLanguage = "Mandarin Chinese",
        targetLanguage = "Penang Hokkien (Taiji Romanisation)",
        hint = "e.g., 请问洗手间在哪里？"
    ),
    PH_TO_EN(
        label = "Hokkien → English",
        sourceLanguage = "Penang Hokkien",
        targetLanguage = "English & Bahasa Melayu",
        hint = "e.g., Lu jiak4 pah3 boey2?"
    )
}

data class TranslationResult(
    val sourceText: String,
    val hokkienTaiji: String,
    val easyPronunciation: String,
    val targetMeaning: String,
    val literalBreakdown: String,
    val culturalTip: String,
    val modelTag: String,
    val isDeepThinking: Boolean = false
)

data class AudioTranslationResult(
    val transcript: String,
    val detectedLanguage: String,
    val hokkienTaiji: String,
    val easyPronunciation: String,
    val meaning: String,
    val culturalTip: String
)

data class PhotoAnalysisResult(
    val sceneSummary: String,
    val detectedItems: List<String>,
    val hokkienPhrase: String,
    val easyPronunciation: String,
    val visitorTip: String
)

data class GroundingSource(
    val title: String,
    val uri: String,
    val isMaps: Boolean = false
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val isStreaming: Boolean = false,
    val sources: List<GroundingSource> = emptyList()
)

enum class ImageResolutionOption(val label: String, val detail: String) {
    RES_1K("1K", "1024px • Fast"),
    RES_2K("2K", "2048px • Crisp"),
    RES_4K("4K", "4096px • Ultra")
}

data class SavedPhrase(
    val id: String,
    val taiji: String,
    val phonetic: String,
    val english: String,
    val note: String
)
