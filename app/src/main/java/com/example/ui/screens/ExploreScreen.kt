package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PenangCurriculumRepository
import com.example.model.ImageResolutionOption
import com.example.model.SavedPhrase
import com.example.viewmodel.AiTaskState

private val flashcardIdeas = listOf(
    "Char Koay Teow hawker frying in a smoking wok",
    "Kek Lok Si pagoda glowing with red lanterns",
    "Balik Pulau Musang King durian stall",
    "Vintage trishaw passing George Town shophouses"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    bookmarkedPhraseIds: Set<String>,
    savedCustomPhrases: List<SavedPhrase>,
    selectedResolution: ImageResolutionOption,
    imageGenState: AiTaskState<Bitmap>,
    onResolutionSelected: (ImageResolutionOption) -> Unit,
    onGenerateFlashcard: (String) -> Unit,
    onSpeakCue: (String) -> Unit,
    onToggleCurriculumBookmark: (String) -> Unit,
    onRemoveCustomPhrase: (String) -> Unit,
    onBack: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    if (onBack != null) {
        BackHandler(onBack = onBack)
    }

    var artPrompt by remember { mutableStateOf("Char Koay Teow hawker frying in a smoking wok") }

    val bookmarkedCurriculumPhrases = remember(bookmarkedPhraseIds) {
        PenangCurriculumRepository.allTopics
            .flatMap { it.phrases }
            .filter { bookmarkedPhraseIds.contains(it.id) }
    }

    val bookmarkedCommonPhrases = remember(bookmarkedPhraseIds) {
        commonPenangPhrases.filter { bookmarkedPhraseIds.contains(it.id) }
    }

    Scaffold(
        topBar = {
            if (onBack != null) {
                TopAppBar(
                    title = { Text("Visual Flashcard Studio", style = MaterialTheme.typography.titleLarge) },
                    navigationIcon = {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("studio_back")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hawker_food),
                            contentDescription = "Penang hawker cuisine illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(165.dp)
                        )
                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("Penang Visual Studio & Phrasebook", style = MaterialTheme.typography.headlineSmall)
                            Text(
                                "Create custom illustrated cultural flashcards (1K, 2K, 4K) and review your saved phrases on the go.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Visual Flashcard Generator (1K / 2K / 4K)
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Image, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("AI Visual Flashcard Studio", style = MaterialTheme.typography.titleLarge)
                        }

                        OutlinedTextField(
                            value = artPrompt,
                            onValueChange = { artPrompt = it },
                            label = { Text("Describe a Penang scene or Hokkien word") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("flashcard_prompt_input"),
                            shape = RoundedCornerShape(14.dp)
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(flashcardIdeas) { idea ->
                                AssistChip(
                                    onClick = { artPrompt = idea },
                                    label = { Text(idea, maxLines = 1) }
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Select Image Resolution",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                ImageResolutionOption.entries.forEach { option ->
                                    FilterChip(
                                        selected = selectedResolution == option,
                                        onClick = { onResolutionSelected(option) },
                                        label = { Text("${option.label} (${option.detail})") },
                                        modifier = Modifier.testTag("resolution_${option.label.lowercase()}"),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        )
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = { onGenerateFlashcard(artPrompt) },
                            enabled = artPrompt.isNotBlank() && imageGenState !is AiTaskState.Loading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("generate_flashcard_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Generate ${selectedResolution.label} Cultural Card")
                        }

                        when (imageGenState) {
                            is AiTaskState.Loading -> {
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        CircularProgressIndicator()
                                        Text(
                                            "Synthesizing ${selectedResolution.label} artwork (may take 30-60s)...",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                            is AiTaskState.Success -> {
                                Image(
                                    bitmap = imageGenState.data.asImageBitmap(),
                                    contentDescription = "Generated Penang Hokkien flashcard artwork",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                )
                            }
                            is AiTaskState.Error -> {
                                Surface(
                                    color = MaterialTheme.colorScheme.errorContainer,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = imageGenState.message,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            AiTaskState.Idle -> Unit
                        }
                    }
                }
            }

            // Saved Phrasebook Section
            item {
                Text("My Saved Penang Phrasebook", style = MaterialTheme.typography.titleLarge)
            }

            if (bookmarkedCurriculumPhrases.isEmpty() && bookmarkedCommonPhrases.isEmpty() && savedCustomPhrases.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.Default.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("No saved phrases yet", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Bookmark phrases in Common Phrases or any of the 77 topics, or save live translations for quick access.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(savedCustomPhrases, key = { it.id }) { custom ->
                    SavedItemCard(
                        taiji = custom.taiji,
                        phonetic = custom.phonetic,
                        english = custom.english,
                        note = custom.note,
                        onSpeak = { onSpeakCue(custom.phonetic.ifBlank { custom.taiji }) },
                        onDelete = { onRemoveCustomPhrase(custom.id) }
                    )
                }
                items(bookmarkedCommonPhrases, key = { "common_${it.id}" }) { common ->
                    SavedItemCard(
                        taiji = common.taiji,
                        phonetic = common.pronunciationGuide,
                        english = "${common.english} (${common.malay})",
                        note = common.toneBreakdown,
                        onSpeak = { onSpeakCue(common.pronunciationGuide.lowercase()) },
                        onDelete = { onToggleCurriculumBookmark(common.id) }
                    )
                }
                items(bookmarkedCurriculumPhrases, key = { "bm_${it.id}" }) { phrase ->
                    SavedItemCard(
                        taiji = phrase.taiji,
                        phonetic = phrase.phonetic,
                        english = "${phrase.english} (${phrase.malay})",
                        note = phrase.exampleHokkien,
                        onSpeak = { onSpeakCue(phrase.phonetic) },
                        onDelete = { onToggleCurriculumBookmark(phrase.id) }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
    }
}

@Composable
private fun SavedItemCard(
    taiji: String,
    phonetic: String,
    english: String,
    note: String,
    onSpeak: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(taiji, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                if (phonetic.isNotBlank()) {
                    Text("/$phonetic/", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                }
                Text(english, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                if (note.isNotBlank()) {
                    Text(note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            IconButton(onClick = onSpeak) {
                Icon(Icons.Default.GraphicEq, contentDescription = "Speak phrase", tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Remove saved phrase", tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
