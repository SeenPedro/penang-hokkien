package com.example.data

import com.example.model.HokkienTopic
import com.example.model.TopicGroup

object PenangCurriculumRepository {

    val allTopics: List<HokkienTopic> by lazy {
        (curriculumTopicsPart1() + curriculumTopicsPart2() + curriculumTopicsPart3())
            .sortedBy { it.id }
    }

    val featuredLessonPaths: List<HokkienTopic> by lazy {
        allTopics.filter { it.isLessonPath }
    }

    fun getTopicById(id: Int): HokkienTopic? = allTopics.find { it.id == id }

    fun filterTopics(query: String, group: TopicGroup?): List<HokkienTopic> {
        val trimmed = query.trim().lowercase()
        return allTopics.filter { topic ->
            val matchesGroup = group == null || topic.group == group
            val matchesQuery = trimmed.isEmpty() ||
                topic.title.lowercase().contains(trimmed) ||
                topic.subtitle.lowercase().contains(trimmed) ||
                topic.phrases.any {
                    it.taiji.lowercase().contains(trimmed) ||
                        it.english.lowercase().contains(trimmed) ||
                        it.malay.lowercase().contains(trimmed)
                }
            matchesGroup && matchesQuery
        }
    }

    val quickVisitorPhrases: List<Pair<String, String>> = listOf(
        "How much is this?" to "Cit1 eh2 kui4 lui1?",
        "Delicious!" to "Jin2 ho2 jiak4!",
        "Less spicy please" to "Sio1 siok3 hiam1, m1 goi1",
        "Takeaway please" to "Wa1 ai3 ta1 pau1",
        "Where is the toilet?" to "Jam1 ban1 ti3 toh4 lok3?",
        "Thank you!" to "M1 goi1 / Kam4 sia3!"
    )

    val taijiToneCards: List<Triple<String, String, String>> = listOf(
        Triple("Tone 1", "High & steady", "wa1 (I) • kopi1 (coffee)"),
        Triple("Tone 2", "Low / gentle rise", "ho2 (good) • lang2 (person)"),
        Triple("Tone 3", "Mid / falling", "khee3 (go) • char3 (fried)"),
        Triple("Tone 4", "Short & crisp", "jiak4 (eat) • pah4 (hit)")
    )
}
