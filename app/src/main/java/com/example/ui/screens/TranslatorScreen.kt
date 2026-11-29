package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.PenangCurriculumRepository
import com.example.model.AudioTranslationResult
import com.example.model.PhotoAnalysisResult
import com.example.model.TranslationDirection
import com.example.model.TranslationResult
import com.example.viewmodel.AiTaskState

@Composable
fun TranslatorScreen(
    direction: TranslationDirection,
    inputText: String,
    translationState: AiTaskState<TranslationResult>,
    deepExplainState: AiTaskState<String>,
    isRecording: Boolean,
    recordingSeconds: Int,
    audioState: AiTaskState<AudioTranslationResult>,
    selectedPhoto: Bitmap?,
    photoState: AiTaskState<PhotoAnalysisResult>,
    onDirectionChange: (TranslationDirection) -> Unit,
    onInputChange: (String) -> Unit,
    onTranslateClick: () -> Unit,
    onQuickPhraseClick: (String) -> Unit,
    onDeepExplainClick: () -> Unit,
    onSaveBookmark: (TranslationResult) -> Unit,
    onSpeakCue: (String) -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onPhotoPicked: (Bitmap) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var micPermissionError by remember { mutableStateOf(false) }

    val audioPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micPermissionError = false
            onStartRecording()
        } else {
            micPermissionError = true
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            val bitmap = loadScaledBitmap(context, it)
            if (bitmap != null) {
                onPhotoPicked(bitmap)
            }
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Live Penang Translator", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "Instant text, voice microphone transcription, and menu/street-sign photo translation.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(TranslationDirection.entries) { dir ->
                        FilterChip(
                            selected = direction == dir,
                            onClick = { onDirectionChange(dir) },
                            label = { Text(dir.label) },
                            modifier = Modifier.testTag("dir_${dir.name.lowercase()}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = onInputChange,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("translator_text_input"),
                            label = { Text("Enter text to translate (${direction.sourceLanguage})") },
                            placeholder = { Text(direction.hint) },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(14.dp)
                        )

                        Button(
                            onClick = onTranslateClick,
                            enabled = inputText.isNotBlank() && translationState !is AiTaskState.Loading,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("translate_button")
                        ) {
                            Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Translate")
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    if (isRecording) {
                                        onStopRecording()
                                    } else {
                                        val granted = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (granted) onStartRecording()
                                        else audioPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isRecording) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("mic_record_button")
                            ) {
                                Icon(
                                    if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                                    contentDescription = if (isRecording) "Stop recording" else "Speak to transcribe",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(if (isRecording) "Stop (${recordingSeconds}s)" else "Speak Mic")
                            }

                            OutlinedButton(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("pick_photo_button")
                            ) {
                                Icon(Icons.Default.PhotoCamera, contentDescription = "Translate menu or sign photo", modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Scan Menu")
                            }
                        }

                        if (micPermissionError) {
                            Text(
                                "Microphone permission is required for live voice transcription. You can still type or pick a photo.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        "Tap a Penang Visitor Phrase",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(PenangCurriculumRepository.quickVisitorPhrases) { (english, _) ->
                            AssistChip(
                                onClick = { onQuickPhraseClick(english) },
                                label = { Text(english) },
                                modifier = Modifier.testTag("quick_phrase_${english.take(10)}")
                            )
                        }
                    }
                }
            }

            // Text translation result
            item {
                when (translationState) {
                    is AiTaskState.Loading -> LoadingCard("Translating live into Penang Hokkien...")
                    is AiTaskState.Error -> ErrorCard(translationState.message)
                    is AiTaskState.Success -> {
                        val res = translationState.data
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp)) {
                                        Text(
                                            text = res.modelTag,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = { onSpeakCue(res.easyPronunciation) }) {
                                            Icon(Icons.Default.GraphicEq, contentDescription = "Hear pronunciation cue")
                                        }
                                        IconButton(onClick = { clipboard.setText(AnnotatedString(res.hokkienTaiji)) }) {
                                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy translation")
                                        }
                                        IconButton(onClick = { onSaveBookmark(res) }) {
                                            Icon(Icons.Default.BookmarkAdd, contentDescription = "Save to phrasebook")
                                        }
                                    }
                                }

                                Text(
                                    text = res.hokkienTaiji,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "Say it: /${res.easyPronunciation}/",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = res.targetMeaning,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "Breakdown: ${res.literalBreakdown}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = "Penang Tip: ${res.culturalTip}",
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }

                                OutlinedButton(
                                    onClick = onDeepExplainClick,
                                    enabled = deepExplainState !is AiTaskState.Loading,
                                    modifier = Modifier.testTag("deep_explain_translation_button")
                                ) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text("Deep Explain Tones & Origins")
                                }

                                when (deepExplainState) {
                                    is AiTaskState.Loading -> {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Text("Thinking deeply about Taiji tones & etymology...", style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                    is AiTaskState.Success -> {
                                        Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(12.dp)) {
                                            Text(
                                                text = deepExplainState.data,
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier.padding(12.dp)
                                            )
                                        }
                                    }
                                    is AiTaskState.Error -> ErrorCard(deepExplainState.message)
                                    AiTaskState.Idle -> Unit
                                }
                            }
                        }
                    }
                    AiTaskState.Idle -> Unit
                }
            }

            // Voice transcription result
            item {
                when (audioState) {
                    is AiTaskState.Loading -> LoadingCard("Transcribing speech & translating to Penang Hokkien...")
                    is AiTaskState.Error -> ErrorCard(audioState.message)
                    is AiTaskState.Success -> {
                        val audio = audioState.data
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Voice Transcript (${audio.detectedLanguage})",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text("\"${audio.transcript}\"", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                Text(audio.hokkienTaiji, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.secondary)
                                Text("Say it: /${audio.easyPronunciation}/", style = MaterialTheme.typography.labelMedium)
                                Text(audio.meaning, style = MaterialTheme.typography.bodyMedium)
                                Text("Tip: ${audio.culturalTip}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                    AiTaskState.Idle -> Unit
                }
            }

            // Photo menu/sign result
            item {
                if (selectedPhoto != null || photoState !is AiTaskState.Idle) {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Menu / Sign Photo Analyzer", style = MaterialTheme.typography.titleMedium)
                            selectedPhoto?.let { bmp ->
                                Image(
                                    bitmap = bmp.asImageBitmap(),
                                    contentDescription = "Selected Penang sign or menu",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(170.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                )
                            }
                            when (photoState) {
                                is AiTaskState.Loading -> LoadingCard("Reading menu & translating items...")
                                is AiTaskState.Error -> ErrorCard(photoState.message)
                                is AiTaskState.Success -> {
                                    val photo = photoState.data
                                    Text(photo.sceneSummary, style = MaterialTheme.typography.bodyMedium)
                                    if (photo.detectedItems.isNotEmpty()) {
                                        Text(
                                            text = "Spotted: ${photo.detectedItems.joinToString(" • ")}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(12.dp)) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text("Order / Say in Hokkien:", style = MaterialTheme.typography.labelSmall)
                                            Text(photo.hokkienPhrase, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                                            Text("/${photo.easyPronunciation}/", style = MaterialTheme.typography.labelMedium)
                                            Text(photo.visitorTip, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                                AiTaskState.Idle -> Unit
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun LoadingCard(message: String) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp)
            Text(message, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ErrorCard(message: String) {
    Surface(
        color = MaterialTheme.colorScheme.errorContainer,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onErrorContainer,
            modifier = Modifier.padding(14.dp)
        )
    }
}

private fun loadScaledBitmap(context: android.content.Context, uri: Uri): Bitmap? {
    return try {
        val raw = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val source = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                decoder.isMutableRequired = true
            }
        } else {
            @Suppress("DEPRECATION")
            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        }
        val maxDim = 1024f
        val scale = minOf(maxDim / raw.width, maxDim / raw.height, 1f)
        if (scale < 1f) {
            Bitmap.createScaledBitmap(raw, (raw.width * scale).toInt(), (raw.height * scale).toInt(), true)
        } else raw
    } catch (_: Exception) {
        null
    }
}
