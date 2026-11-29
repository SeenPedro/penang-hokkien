package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.PenangCurriculumRepository
import com.example.model.HokkienPhrase
import com.example.model.TopicGroup

enum class FlashcardDeck(val label: String) {
    STARTER("Starter Pack"),
    FOOD("Hawker & Food"),
    PLACES("Penang Places"),
    FAVORITES("My Favorites"),
    TOPIC("Current Topic")
}

private data class FlashcardEntry(
    val phrase: HokkienPhrase,
    val topicTitle: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardsScreen(
    initialTopicId: Int?,
    startWithFavorites: Boolean,
    favoriteIds: Set<String>,
    onBack: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSpeakCue: (String) -> Unit
) {
    BackHandler(onBack = onBack)

    var selectedDeck by remember(initialTopicId, startWithFavorites) {
        mutableStateOf(
            when {
                startWithFavorites -> FlashcardDeck.FAVORITES
                initialTopicId != null -> FlashcardDeck.TOPIC
                else -> FlashcardDeck.STARTER
            }
        )
    }

    var shuffleSeed by remember { mutableIntStateOf(0) }

    val cards = remember(selectedDeck, initialTopicId, favoriteIds, shuffleSeed) {
        val base = when (selectedDeck) {
            FlashcardDeck.TOPIC -> {
                val topic = initialTopicId?.let { PenangCurriculumRepository.getTopicById(it) }
                topic?.phrases?.map { FlashcardEntry(it, topic.title) }.orEmpty()
            }
            FlashcardDeck.STARTER -> {
                PenangCurriculumRepository.allTopics
                    .filter { it.id in listOf(65, 66, 67, 68, 22, 24, 47) }
                    .flatMap { t -> t.phrases.map { FlashcardEntry(it, t.title) } }
            }
            FlashcardDeck.FOOD -> {
                PenangCurriculumRepository.allTopics
                    .filter { it.group == TopicGroup.FOOD_MARKET }
                    .flatMap { t -> t.phrases.map { FlashcardEntry(it, t.title) } }
            }
            FlashcardDeck.PLACES -> {
                PenangCurriculumRepository.allTopics
                    .filter { it.group == TopicGroup.PENANG_PLACES }
                    .flatMap { t -> t.phrases.map { FlashcardEntry(it, t.title) } }
            }
            FlashcardDeck.FAVORITES -> {
                val fromCurriculum = PenangCurriculumRepository.allTopics
                    .flatMap { t -> t.phrases.map { FlashcardEntry(it, t.title) } }
                    .filter { favoriteIds.contains(it.phrase.id) }
                val fromCommon = commonPenangPhrases
                    .filter { favoriteIds.contains(it.id) }
                    .map {
                        FlashcardEntry(
                            HokkienPhrase(
                                id = it.id,
                                taiji = it.taiji,
                                phonetic = it.pronunciationGuide,
                                hanzi = it.hanzi,
                                english = it.english,
                                malay = it.malay,
                                exampleHokkien = it.toneBreakdown,
                                exampleEnglish = it.english
                            ),
                            topicTitle = it.category.label
                        )
                    }
                fromCurriculum + fromCommon
            }
        }
        if (shuffleSeed > 0) base.shuffled() else base
    }

    var currentIndex by remember(selectedDeck, shuffleSeed) { mutableIntStateOf(0) }
    var isFlipped by remember(selectedDeck, shuffleSeed) { mutableStateOf(false) }
    var masteredIds by remember(selectedDeck, shuffleSeed) { mutableStateOf(setOf<String>()) }
    var sessionCompleted by remember(selectedDeck, shuffleSeed) { mutableStateOf(false) }

    val safeIndex = currentIndex.coerceIn(0, (cards.size - 1).coerceAtLeast(0))
    val currentCard = cards.getOrNull(safeIndex)

    val availableDecks = remember(initialTopicId) {
        FlashcardDeck.entries.filter { it != FlashcardDeck.TOPIC || initialTopicId != null }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Vocabulary Flashcards", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("flashcards_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { shuffleSeed += 1 },
                        modifier = Modifier.testTag("flashcards_shuffle")
                    ) {
                        Icon(Icons.Default.Shuffle, contentDescription = "Shuffle deck")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(availableDecks) { deck ->
                        FilterChip(
                            selected = selectedDeck == deck,
                            onClick = { selectedDeck = deck },
                            label = { Text(deck.label) },
                            modifier = Modifier.testTag("deck_${deck.name.lowercase()}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }

                if (cards.isEmpty() || currentCard == null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "No cards in Favorites yet",
                                style = MaterialTheme.typography.titleLarge,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Tap the heart icon on any phrase or switch to Starter Pack to start practicing.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { selectedDeck = FlashcardDeck.STARTER }) {
                                Text("Practice Starter Pack")
                            }
                        }
                    }
                } else if (sessionCompleted) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Ho2 seh3! Deck Complete!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "You mastered ${masteredIds.size} of ${cards.size} Penang Hokkien cards.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Button(
                                onClick = {
                                    currentIndex = 0
                                    isFlipped = false
                                    masteredIds = emptySet()
                                    sessionCompleted = false
                                },
                                modifier = Modifier.testTag("flashcards_restart")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Practice Again")
                            }
                        }
                    }
                } else {
                    // Progress header
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Card ${safeIndex + 1} of ${cards.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${masteredIds.size} mastered",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { (safeIndex + 1).toFloat() / cards.size.toFloat() },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // 3D Flipping Flashcard
                    FlipVocabularyCard(
                        entry = currentCard,
                        isFlipped = isFlipped,
                        isFavorite = favoriteIds.contains(currentCard.phrase.id),
                        onFlip = { isFlipped = !isFlipped },
                        onToggleFavorite = { onToggleFavorite(currentCard.phrase.id) },
                        onSpeakCue = { onSpeakCue(currentCard.phrase.phonetic.lowercase()) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )

                    // Action Buttons
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    isFlipped = false
                                    if (safeIndex + 1 < cards.size) {
                                        currentIndex = safeIndex + 1
                                    } else {
                                        sessionCompleted = true
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("flashcard_still_learning")
                            ) {
                                Text("Still Learning")
                            }

                            Button(
                                onClick = {
                                    masteredIds = masteredIds + currentCard.phrase.id
                                    isFlipped = false
                                    if (safeIndex + 1 < cards.size) {
                                        currentIndex = safeIndex + 1
                                    } else {
                                        sessionCompleted = true
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("flashcard_got_it")
                            ) {
                                Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Got It!")
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = {
                                    if (safeIndex > 0) {
                                        currentIndex = safeIndex - 1
                                        isFlipped = false
                                    }
                                },
                                enabled = safeIndex > 0,
                                modifier = Modifier.testTag("flashcard_prev")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous card", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.size(4.dp))
                                Text("Prev")
                            }

                            OutlinedButton(
                                onClick = { isFlipped = !isFlipped },
                                modifier = Modifier.testTag("flashcard_flip_button")
                            ) {
                                Icon(Icons.Default.Flip, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(if (isFlipped) "Show Hokkien" else "Flip Card")
                            }

                            OutlinedButton(
                                onClick = {
                                    isFlipped = false
                                    if (safeIndex + 1 < cards.size) {
                                        currentIndex = safeIndex + 1
                                    } else {
                                        sessionCompleted = true
                                    }
                                },
                                modifier = Modifier.testTag("flashcard_next")
                            ) {
                                Text("Next")
                                Spacer(modifier = Modifier.size(4.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next card", modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlipVocabularyCard(
    entry: FlashcardEntry,
    isFlipped: Boolean,
    isFavorite: Boolean,
    onFlip: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSpeakCue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current.density
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 360f),
        label = "flashcard_flip_rotation"
    )
    val showBack = rotation > 90f

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (showBack) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.5.dp,
            if (showBack) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clickable(onClick = onFlip)
            .testTag("flashcard_surface")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    if (showBack) rotationY = 180f
                }
                .padding(22.dp)
        ) {
            if (!showBack) {
                // FRONT: Penang Hokkien
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = entry.topicTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                        Row {
                            IconButton(onClick = onSpeakCue, modifier = Modifier.testTag("flashcard_front_audio")) {
                                Icon(Icons.Default.VolumeUp, contentDescription = "Play audio", tint = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = onToggleFavorite, modifier = Modifier.testTag("flashcard_favorite")) {
                                Icon(
                                    if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Save to Favorites",
                                    tint = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = entry.phrase.taiji,
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = entry.phrase.hanzi,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.Flip, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text("Tap card to flip for meaning", style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }
            } else {
                // BACK: Meaning, Pronunciation Guide & Example
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "Meaning & Pronunciation",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                        FilledTonalIconButton(
                            onClick = onSpeakCue,
                            shape = CircleShape,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("flashcard_back_audio")
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = "Listen to pronunciation")
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = entry.phrase.english,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Bahasa Melayu: ${entry.phrase.malay}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                            textAlign = TextAlign.Center
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = "Say it: /${entry.phrase.phonetic}/",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = entry.phrase.exampleHokkien,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = entry.phrase.exampleEnglish,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
