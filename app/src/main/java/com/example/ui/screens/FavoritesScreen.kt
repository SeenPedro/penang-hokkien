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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.PenangCurriculumRepository
import com.example.model.SavedPhrase

private data class FavoriteDisplayItem(
    val id: String,
    val taiji: String,
    val pronunciationGuide: String,
    val meaning: String,
    val note: String,
    val sourceLabel: String,
    val isCustomTranslation: Boolean
)

@Composable
fun FavoritesScreen(
    favoriteIds: Set<String>,
    savedCustomPhrases: List<SavedPhrase>,
    playingUtteranceId: String?,
    onPlayAudio: (textToSpeak: String, utteranceId: String) -> Unit,
    onStopAudio: () -> Unit,
    onToggleFavoriteId: (String) -> Unit,
    onRemoveCustomPhrase: (String) -> Unit,
    onPracticeFavoritesFlashcards: () -> Unit,
    onOpenVisualStudio: () -> Unit,
    modifier: Modifier = Modifier
) {
    var filterQuery by remember { mutableStateOf("") }

    val allFavorites = remember(favoriteIds, savedCustomPhrases) {
        val customItems = savedCustomPhrases.map {
            FavoriteDisplayItem(
                id = it.id,
                taiji = it.taiji,
                pronunciationGuide = it.phonetic,
                meaning = it.english,
                note = it.note,
                sourceLabel = "Saved Translation",
                isCustomTranslation = true
            )
        }
        val commonItems = commonPenangPhrases
            .filter { favoriteIds.contains(it.id) }
            .map {
                FavoriteDisplayItem(
                    id = it.id,
                    taiji = it.taiji,
                    pronunciationGuide = it.pronunciationGuide,
                    meaning = "${it.english} (${it.malay})",
                    note = it.toneBreakdown,
                    sourceLabel = "Common Phrase",
                    isCustomTranslation = false
                )
            }
        val topicItems = PenangCurriculumRepository.allTopics
            .flatMap { topic -> topic.phrases.map { topic.title to it } }
            .filter { (_, phrase) -> favoriteIds.contains(phrase.id) }
            .map { (topicTitle, phrase) ->
                FavoriteDisplayItem(
                    id = phrase.id,
                    taiji = phrase.taiji,
                    pronunciationGuide = phrase.phonetic,
                    meaning = "${phrase.english} (${phrase.malay})",
                    note = phrase.exampleHokkien,
                    sourceLabel = topicTitle,
                    isCustomTranslation = false
                )
            }
        customItems + commonItems + topicItems
    }

    val filteredFavorites = remember(allFavorites, filterQuery) {
        val q = filterQuery.trim().lowercase()
        if (q.isEmpty()) allFavorites
        else allFavorites.filter {
            it.taiji.lowercase().contains(q) ||
                it.meaning.lowercase().contains(q) ||
                it.pronunciationGuide.lowercase().contains(q)
        }
    }

    val hasFlashcardEligibleFavorites = favoriteIds.isNotEmpty()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Favorite Phrases", style = MaterialTheme.typography.headlineMedium)
                        Text(
                            "Quick access to your most-used Penang Hokkien expressions.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = "${allFavorites.size} saved",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onPracticeFavoritesFlashcards,
                        enabled = hasFlashcardEligibleFavorites,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("favorites_practice_flashcards")
                    ) {
                        Icon(Icons.Default.Flip, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Flashcard Drill")
                    }

                    OutlinedButton(
                        onClick = onOpenVisualStudio,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("open_visual_studio_button")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Visual Studio")
                    }
                }
            }

            if (allFavorites.isNotEmpty()) {
                item {
                    OutlinedTextField(
                        value = filterQuery,
                        onValueChange = { filterQuery = it },
                        placeholder = { Text("Filter your saved favorites...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Filter favorites") },
                        trailingIcon = {
                            if (filterQuery.isNotEmpty()) {
                                IconButton(onClick = { filterQuery = "" }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear filter")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("favorites_search_input")
                    )
                }
            }

            if (filteredFavorites.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(40.dp)
                            )
                            Text(
                                text = if (allFavorites.isEmpty()) "No Favorites Saved Yet" else "No matching favorites",
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Tap the heart icon on any phrase in Learn, Phrases, Flashcards, or save a live translation to pin it here for instant access.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(filteredFavorites, key = { "${it.isCustomTranslation}_${it.id}" }) { item ->
                    val isPlaying = playingUtteranceId == "fav_${item.id}"
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            1.dp,
                            if (isPlaying) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("favorite_card_${item.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            FilledTonalIconButton(
                                onClick = {
                                    if (isPlaying) {
                                        onStopAudio()
                                    } else {
                                        onPlayAudio(
                                            item.pronunciationGuide.ifBlank { item.taiji }.lowercase(),
                                            "fav_${item.id}"
                                        )
                                    }
                                },
                                shape = CircleShape,
                                colors = IconButtonDefaults.filledTonalIconButtonColors(
                                    containerColor = if (isPlaying) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = if (isPlaying) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.primary
                                ),
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("favorite_play_${item.id}")
                            ) {
                                Icon(
                                    if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = if (isPlaying) "Stop audio" else "Play audio"
                                )
                            }

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = item.sourceLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = item.taiji,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold
                                )
                                if (item.pronunciationGuide.isNotBlank()) {
                                    Text(
                                        text = "Say: ${item.pronunciationGuide}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                Text(
                                    text = item.meaning,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                if (item.note.isNotBlank()) {
                                    Text(
                                        text = item.note,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            IconButton(
                                onClick = {
                                    if (item.isCustomTranslation) {
                                        onRemoveCustomPhrase(item.id)
                                    } else {
                                        onToggleFavoriteId(item.id)
                                    }
                                },
                                modifier = Modifier.testTag("favorite_remove_${item.id}")
                            ) {
                                Icon(
                                    if (item.isCustomTranslation) Icons.Default.Delete else Icons.Default.Favorite,
                                    contentDescription = "Remove from Favorites",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
