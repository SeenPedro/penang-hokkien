package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class CommonPhraseCategory(val label: String) {
    GREETINGS("Greetings"),
    FOOD("Food & Hawker"),
    DIRECTIONS("Getting Around"),
    SHOPPING("Shopping & Polite")
}

data class CommonPenangPhrase(
    val id: String,
    val category: CommonPhraseCategory,
    val taiji: String,
    val hanzi: String,
    val pronunciationGuide: String,
    val toneBreakdown: String,
    val english: String,
    val malay: String
)

internal val commonPenangPhrases = listOf(
    CommonPenangPhrase(
        id = "cp_1",
        category = CommonPhraseCategory.GREETINGS,
        taiji = "Jiak4 pah3 boey2?",
        hanzi = "食飽未?",
        pronunciationGuide = "JYAHK  pah  BWAY?",
        toneBreakdown = "jiak4 (short drop) • pah3 (mid fall) • boey2 (gentle rise)",
        english = "Have you eaten yet? (Friendly Penang hello)",
        malay = "Sudah makan?"
    ),
    CommonPenangPhrase(
        id = "cp_2",
        category = CommonPhraseCategory.GREETINGS,
        taiji = "Lu1 ho2 boh2?",
        hanzi = "你好無?",
        pronunciationGuide = "LOO  hoh  BOH?",
        toneBreakdown = "lu1 (high steady) • ho2 (low rise) • boh2 (rising question)",
        english = "How are you?",
        malay = "Apa khabar?"
    ),
    CommonPenangPhrase(
        id = "cp_3",
        category = CommonPhraseCategory.GREETINGS,
        taiji = "Wa1 jin2 ho2, kam4 sia3!",
        hanzi = "我真好，感謝!",
        pronunciationGuide = "WAH  jeen  HOH,  kahm  SYAH!",
        toneBreakdown = "wa1 (high) • jin2 (rise) • kam4 sia3 (thank you)",
        english = "I'm very well, thank you!",
        malay = "Saya sihat, terima kasih!"
    ),
    CommonPenangPhrase(
        id = "cp_4",
        category = CommonPhraseCategory.SHOPPING,
        taiji = "M1 goi1 / Kam4 sia3",
        hanzi = "唔該 / 感謝",
        pronunciationGuide = "MM-goy  /  KAHM-syah",
        toneBreakdown = "m1 (high hum) • goi1 (high steady)",
        english = "Thank you / Excuse me",
        malay = "Terima kasih"
    ),
    CommonPenangPhrase(
        id = "cp_5",
        category = CommonPhraseCategory.SHOPPING,
        taiji = "Pai4 seh3!",
        hanzi = "歹勢!",
        pronunciationGuide = "PAI-say!",
        toneBreakdown = "pai4 (quick drop) • seh3 (mid fall)",
        english = "Excuse me / Sorry / Embarrassed",
        malay = "Maaf / Tumpang lalu"
    ),
    CommonPenangPhrase(
        id = "cp_6",
        category = CommonPhraseCategory.FOOD,
        taiji = "Jin2 ho2 jiak4!",
        hanzi = "真好食!",
        pronunciationGuide = "JEEN  hoh  JYAHK!",
        toneBreakdown = "jin2 (very) • ho2 (good) • jiak4 (eat — crisp stop)",
        english = "Very delicious!",
        malay = "Sangat sedap!"
    ),
    CommonPenangPhrase(
        id = "cp_7",
        category = CommonPhraseCategory.FOOD,
        taiji = "Wa1 ai3 cit1 pua2 Char3 Koay3 Teow2.",
        hanzi = "我愛一盤炒粿條。",
        pronunciationGuide = "WAH  ai  cheet  PWAH  chah  kway  TYOW.",
        toneBreakdown = "cit1 pua2 (one plate) • char3 (stir-fried)",
        english = "I would like one plate of Char Koay Teow.",
        malay = "Saya mahu sepinggan Char Koay Teow."
    ),
    CommonPenangPhrase(
        id = "cp_8",
        category = CommonPhraseCategory.FOOD,
        taiji = "Mai4 hiam1, m1 goi1.",
        hanzi = "莫薟，唔該。",
        pronunciationGuide = "MAI  hyahm,  MM-goy.",
        toneBreakdown = "mai4 (don't want) • hiam1 (spicy — high tone)",
        english = "Not spicy, please.",
        malay = "Tak mahu pedas, terima kasih."
    ),
    CommonPenangPhrase(
        id = "cp_9",
        category = CommonPhraseCategory.FOOD,
        taiji = "Wa1 ai3 ta1 pau1.",
        hanzi = "我愛打包。",
        pronunciationGuide = "WAH  ai  TAH-pow.",
        toneBreakdown = "ta1 pau1 (pack to go — both high steady)",
        english = "I want takeaway / pack to go.",
        malay = "Saya mahu bungkus."
    ),
    CommonPenangPhrase(
        id = "cp_10",
        category = CommonPhraseCategory.FOOD,
        taiji = "Cit1 puey1 Kopi1 Peng1, kiu1 siu1 thng2.",
        hanzi = "一杯咖啡冰，少糖。",
        pronunciationGuide = "Cheet  PWAY  koh-pee  PENG,  kyoo  syoo  TNG.",
        toneBreakdown = "peng1 (iced) • thng2 (sugar — nasal 'tng')",
        english = "One glass of iced coffee, less sugar.",
        malay = "Satu kopi ais, kurang manis."
    ),
    CommonPenangPhrase(
        id = "cp_11",
        category = CommonPhraseCategory.SHOPPING,
        taiji = "Cit1 eh2 kui4 lui1?",
        hanzi = "這个幾多錢?",
        pronunciationGuide = "Cheet  AY  kwee  LWEE?",
        toneBreakdown = "kui4 (how much) • lui1 (money — high tone)",
        english = "How much is this?",
        malay = "Ini berapa ringgit?"
    ),
    CommonPenangPhrase(
        id = "cp_12",
        category = CommonPhraseCategory.SHOPPING,
        taiji = "Eh3 sai4 siok3 tam3 por3 boh2?",
        hanzi = "會使便宜淡薄無?",
        pronunciationGuide = "Ay  SAI  syok  tahm-POH  boh?",
        toneBreakdown = "eh3 sai4 (can) • siok3 (cheap) • tam3 por3 (a little)",
        english = "Can you give a small discount?",
        malay = "Boleh kurang sikit?"
    ),
    CommonPenangPhrase(
        id = "cp_13",
        category = CommonPhraseCategory.DIRECTIONS,
        taiji = "Jam1 ban1 ti3 toh4 lok3?",
        hanzi = "廁所在佗落?",
        pronunciationGuide = "JAHM-bahn  tee  TOH-lok?",
        toneBreakdown = "jam1 ban1 (from Malay jamban) • toh4 lok3 (where)",
        english = "Where is the toilet?",
        malay = "Di mana tandas?"
    ),
    CommonPenangPhrase(
        id = "cp_14",
        category = CommonPhraseCategory.DIRECTIONS,
        taiji = "Wa1 ai3 khee3 Seng1 Kee2 Sua1.",
        hanzi = "我愛去升旗山。",
        pronunciationGuide = "WAH  ai  kee  SENG-kee-swah.",
        toneBreakdown = "khee3 (go) • Seng1 Kee2 Sua1 (Penang Hill)",
        english = "I want to go to Penang Hill.",
        malay = "Saya mahu pergi Bukit Bendera."
    ),
    CommonPenangPhrase(
        id = "cp_15",
        category = CommonPhraseCategory.DIRECTIONS,
        taiji = "Tui3 chia1 tit3 tit3 khee3.",
        hanzi = "對遮直直去。",
        pronunciationGuide = "Twee  CHYAH  teet-TEET  kee.",
        toneBreakdown = "chia1 (here) • tit3 tit3 (straight ahead)",
        english = "Go straight ahead from here.",
        malay = "Jalan terus dari sini."
    ),
    CommonPenangPhrase(
        id = "cp_16",
        category = CommonPhraseCategory.GREETINGS,
        taiji = "Kong4 ban3 tam3 por3, m1 goi1.",
        hanzi = "講慢淡薄，唔該。",
        pronunciationGuide = "KONG  bahn  tahm-POH,  MM-goy.",
        toneBreakdown = "kong4 (speak) • ban3 (slow) • tam3 por3 (a bit)",
        english = "Please speak a little slower.",
        malay = "Sila cakap perlahan sedikit."
    )
)

@Composable
fun CommonPhrasesScreen(
    bookmarkedIds: Set<String>,
    playingUtteranceId: String?,
    onPlayAudio: (textToSpeak: String, utteranceId: String) -> Unit,
    onStopAudio: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<CommonPhraseCategory?>(null) }

    val visiblePhrases = remember(selectedCategory) {
        if (selectedCategory == null) commonPenangPhrases
        else commonPenangPhrases.filter { it.category == selectedCategory }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Common Penang Hokkien Phrases",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "Tap any play button to hear the phrase, and follow the syllable-by-syllable pronunciation guide.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = "How to Read the Pronunciation Guide",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = "CAPITALS mark stressed syllables • Numbers 1–4 indicate Taiji pitch (1 high, 2 rise, 3 mid, 4 short stop).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("All (${commonPenangPhrases.size})") },
                            modifier = Modifier.testTag("common_filter_all"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                    items(CommonPhraseCategory.entries) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory = if (selectedCategory == category) null else category
                            },
                            label = { Text(category.label) },
                            modifier = Modifier.testTag("common_filter_${category.name.lowercase()}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            items(visiblePhrases, key = { it.id }) { phrase ->
                val isPlaying = playingUtteranceId == phrase.id
                val isBookmarked = bookmarkedIds.contains(phrase.id)

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        1.dp,
                        if (isPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("common_phrase_card_${phrase.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilledTonalIconButton(
                                onClick = {
                                    if (isPlaying) {
                                        onStopAudio()
                                    } else {
                                        onPlayAudio(phrase.pronunciationGuide.lowercase(), phrase.id)
                                    }
                                },
                                shape = CircleShape,
                                colors = IconButtonDefaults.filledTonalIconButtonColors(
                                    containerColor = if (isPlaying) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = if (isPlaying) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("play_audio_${phrase.id}")
                            ) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = if (isPlaying) "Stop audio for ${phrase.taiji}" else "Play audio for ${phrase.taiji}"
                                )
                            }

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = phrase.taiji,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${phrase.category.label}  •  ${phrase.hanzi}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            IconButton(
                                onClick = { onToggleBookmark(phrase.id) },
                                modifier = Modifier.testTag("bookmark_common_${phrase.id}")
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Save to Favorites",
                                    tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Text-Based Pronunciation Guide Box
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "Pronunciation Guide:  ${phrase.pronunciationGuide}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = phrase.toneBreakdown,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = phrase.english,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Bahasa Melayu: ${phrase.malay}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
