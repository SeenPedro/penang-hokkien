package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.DailyQuizStats
import com.example.data.PenangCurriculumRepository

private data class DailyQuizItem(
    val promptLabel: String,
    val promptMain: String,
    val promptSub: String,
    val audioCue: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val topicTitle: String
)

private fun buildRandomDailyQuiz(count: Int = 10): List<DailyQuizItem> {
    val allEntries = PenangCurriculumRepository.allTopics.flatMap { topic ->
        topic.phrases.map { topic.title to it }
    }
    val chosen = allEntries.shuffled().take(count)

    return chosen.mapIndexed { index, (topicTitle, target) ->
        val askHokkienToEnglish = index % 2 == 0
        val distractors = allEntries
            .asSequence()
            .filter { (_, p) -> p.id != target.id }
            .shuffled()
            .distinctBy { (_, p) -> if (askHokkienToEnglish) p.english else p.taiji }
            .take(3)
            .map { (_, p) -> p }
            .toList()

        if (askHokkienToEnglish) {
            val rawOptions = (distractors.map { it.english } + target.english).shuffled()
            DailyQuizItem(
                promptLabel = "What does this Penang Hokkien phrase mean?",
                promptMain = target.taiji,
                promptSub = "${target.hanzi}  •  /${target.phonetic}/",
                audioCue = target.phonetic,
                options = rawOptions,
                correctIndex = rawOptions.indexOf(target.english),
                explanation = "${target.taiji} (/${target.phonetic}/) means \"${target.english}\" • BM: ${target.malay}",
                topicTitle = topicTitle
            )
        } else {
            val rawOptions = (distractors.map { it.taiji } + target.taiji).shuffled()
            DailyQuizItem(
                promptLabel = "How do you say this in Penang Hokkien?",
                promptMain = target.english,
                promptSub = "Bahasa Melayu: ${target.malay}",
                audioCue = target.phonetic,
                options = rawOptions,
                correctIndex = rawOptions.indexOf(target.taiji),
                explanation = "\"${target.english}\" is ${target.taiji} (say /${target.phonetic}/)",
                topicTitle = topicTitle
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyQuizScreen(
    stats: DailyQuizStats,
    onBack: () -> Unit,
    onSpeakCue: (String) -> Unit,
    onQuizRoundFinished: (correctCount: Int, pointsEarned: Int) -> Unit
) {
    BackHandler(onBack = onBack)

    var roundSeed by remember { mutableIntStateOf(0) }
    val questions = remember(roundSeed) { buildRandomDailyQuiz(10) }

    var questionIndex by remember(roundSeed) { mutableIntStateOf(0) }
    var selectedOption by remember(roundSeed, questionIndex) { mutableIntStateOf(-1) }
    var answered by remember(roundSeed, questionIndex) { mutableStateOf(false) }

    var roundCorrect by remember(roundSeed) { mutableIntStateOf(0) }
    var roundPoints by remember(roundSeed) { mutableIntStateOf(0) }
    var consecutiveCorrect by remember(roundSeed) { mutableIntStateOf(0) }
    var isRoundFinished by remember(roundSeed) { mutableStateOf(false) }

    val currentQuestion = questions.getOrNull(questionIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Vocabulary Quiz", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("daily_quiz_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Score & Streak Progress Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatBadgeCard(
                        icon = Icons.Default.Star,
                        label = "Total Points",
                        value = "${stats.totalPoints} pts",
                        modifier = Modifier.weight(1f)
                    )
                    StatBadgeCard(
                        icon = Icons.Default.LocalFireDepartment,
                        label = "Daily Streak",
                        value = "${stats.dailyStreak}d",
                        modifier = Modifier.weight(1f)
                    )
                    StatBadgeCard(
                        icon = Icons.Default.EmojiEvents,
                        label = "Best Round",
                        value = "${stats.bestScore}/10",
                        modifier = Modifier.weight(1f)
                    )
                }

                if (isRoundFinished || currentQuestion == null) {
                    val accuracy = (roundCorrect * 100) / questions.size.coerceAtLeast(1)
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = if (roundCorrect >= 8) "Jin2 Ho2! Penang Pro!" else "Good Practice, Kawan!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "You scored $roundCorrect / ${questions.size} ($accuracy% accuracy) and earned +$roundPoints points!",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = "Rounds Completed: ${stats.roundsCompleted}  •  Lifetime Score: ${stats.totalPoints} pts",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onBack,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("daily_quiz_done_button")
                                ) {
                                    Text("Back to Learn")
                                }
                                Button(
                                    onClick = {
                                        roundSeed += 1
                                        questionIndex = 0
                                        roundCorrect = 0
                                        roundPoints = 0
                                        consecutiveCorrect = 0
                                        isRoundFinished = false
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("daily_quiz_play_again")
                                ) {
                                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text("Bonus Round")
                                }
                            }
                        }
                    }
                } else {
                    // Progress & Live Round Points
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Question ${questionIndex + 1} of ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Round Score: $roundPoints pts  •  Streak x$consecutiveCorrect",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { (questionIndex + 1).toFloat() / questions.size.toFloat() },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Question Card
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = currentQuestion.topicTitle,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                FilledTonalIconButton(
                                    onClick = { onSpeakCue(currentQuestion.audioCue) },
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .testTag("daily_quiz_audio")
                                ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = "Play pronunciation audio")
                                }
                            }

                            Text(
                                text = currentQuestion.promptLabel,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = currentQuestion.promptMain,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = currentQuestion.promptSub,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    // Multiple-choice Options
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        currentQuestion.options.forEachIndexed { idx, option ->
                            val isSelected = selectedOption == idx
                            val isCorrect = idx == currentQuestion.correctIndex

                            val containerColor = when {
                                answered && isCorrect -> MaterialTheme.colorScheme.primaryContainer
                                answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val borderColor = when {
                                answered && isCorrect -> MaterialTheme.colorScheme.primary
                                answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }

                            Surface(
                                onClick = {
                                    if (!answered) {
                                        selectedOption = idx
                                        answered = true
                                        if (isCorrect) {
                                            roundCorrect += 1
                                            val bonus = consecutiveCorrect * 5
                                            roundPoints += 10 + bonus
                                            consecutiveCorrect += 1
                                        } else {
                                            consecutiveCorrect = 0
                                        }
                                    }
                                },
                                shape = RoundedCornerShape(16.dp),
                                color = containerColor,
                                border = BorderStroke(1.5.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("daily_quiz_option_$idx")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = option,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = if (answered && isCorrect) FontWeight.Bold else FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (answered && isCorrect) {
                                        Icon(
                                            Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    } else if (answered && isSelected && !isCorrect) {
                                        Icon(
                                            Icons.Default.Close,
                                            contentDescription = "Incorrect",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (answered) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = currentQuestion.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        Button(
                            onClick = {
                                if (questionIndex + 1 < questions.size) {
                                    questionIndex += 1
                                } else {
                                    isRoundFinished = true
                                    onQuizRoundFinished(roundCorrect, roundPoints)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("daily_quiz_next")
                        ) {
                            Text(if (questionIndex + 1 < questions.size) "Next Question" else "Finish & Save Score")
                            Spacer(modifier = Modifier.size(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBadgeCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
            Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
