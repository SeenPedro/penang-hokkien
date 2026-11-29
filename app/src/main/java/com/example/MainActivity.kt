package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ai.configureAppCheck
import com.example.data.PenangCurriculumRepository
import com.example.ui.SpeechHelper
import com.example.ui.screens.CommonPhrasesScreen
import com.example.ui.screens.DailyQuizScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.screens.TranslatorScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.theme.PenangHokkienTheme
import com.example.viewmodel.PenangViewModel
import kotlinx.coroutines.launch

private enum class MainTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    LEARN("learn", "Learn", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    PHRASES("phrases", "Phrases", Icons.Filled.RecordVoiceOver, Icons.Outlined.RecordVoiceOver),
    TRANSLATE("translate", "Translate", Icons.Filled.Translate, Icons.Outlined.Translate),
    TUTOR("tutor", "Tutor", Icons.AutoMirrored.Filled.Chat, Icons.AutoMirrored.Outlined.Chat),
    FAVORITES("favorites", "Favorites", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder)
}

private const val ROUTE_TOPIC_DETAIL = "topic_detail/{topicId}"
private const val ROUTE_FLASHCARDS = "flashcards?topicId={topicId}&favorites={favorites}"
private const val ROUTE_STUDIO = "studio"
private const val ROUTE_DAILY_QUIZ = "daily_quiz"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI or ViewModel creation.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            PenangHokkienTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PenangHokkienApp()
                }
            }
        }
    }
}

@Composable
fun PenangHokkienApp(
    viewModel: PenangViewModel = viewModel()
) {
    val context = LocalContext.current
    val speechHelper = remember(context) { SpeechHelper(context) }
    val playingUtteranceId by speechHelper.playingUtteranceId.collectAsStateWithLifecycle()
    DisposableEffect(speechHelper) {
        onDispose { speechHelper.shutdown() }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showMainNav = MainTab.entries.any { it.route == currentRoute }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedGroup by viewModel.selectedGroup.collectAsStateWithLifecycle()
    val filteredTopics by viewModel.filteredTopics.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedPhraseIds.collectAsStateWithLifecycle()
    val completedTopicIds by viewModel.completedTopicIds.collectAsStateWithLifecycle()
    val quizCorrectCount by viewModel.quizCorrectCount.collectAsStateWithLifecycle()
    val dailyQuizStats by viewModel.dailyQuizStats.collectAsStateWithLifecycle()
    val savedCustomPhrases by viewModel.savedCustomPhrases.collectAsStateWithLifecycle()
    val topicDeepDiveState by viewModel.topicDeepDiveState.collectAsStateWithLifecycle()

    val direction by viewModel.direction.collectAsStateWithLifecycle()
    val translatorInput by viewModel.translatorInput.collectAsStateWithLifecycle()
    val translationState by viewModel.translationState.collectAsStateWithLifecycle()
    val deepExplainState by viewModel.deepExplainState.collectAsStateWithLifecycle()
    val isRecording by viewModel.isRecording.collectAsStateWithLifecycle()
    val recordingSeconds by viewModel.recordingSeconds.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val selectedPhoto by viewModel.selectedPhoto.collectAsStateWithLifecycle()
    val photoState by viewModel.photoState.collectAsStateWithLifecycle()

    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val useLiveGrounding by viewModel.useLiveGrounding.collectAsStateWithLifecycle()
    val isChatStreaming by viewModel.isChatStreaming.collectAsStateWithLifecycle()
    val chatError by viewModel.chatError.collectAsStateWithLifecycle()

    val imageResolution by viewModel.imageResolution.collectAsStateWithLifecycle()
    val imageGenState by viewModel.imageGenState.collectAsStateWithLifecycle()

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(MainTab.LEARN.route) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showMainNav && !useRail) {
                    NavigationBar {
                        MainTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("nav_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showMainNav && useRail) {
                    NavigationRail {
                        MainTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("rail_${tab.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = MainTab.LEARN.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(MainTab.LEARN.route) {
                        LearnScreen(
                            topics = filteredTopics,
                            searchQuery = searchQuery,
                            selectedGroup = selectedGroup,
                            completedTopicIds = completedTopicIds,
                            quizCorrectCount = quizCorrectCount,
                            dailyQuizStats = dailyQuizStats,
                            onSearchQueryChange = viewModel::onSearchQueryChanged,
                            onGroupSelected = viewModel::onGroupSelected,
                            onTopicClick = { id ->
                                viewModel.clearTopicDeepDive()
                                navController.navigate("topic_detail/$id")
                            },
                            onOpenTranslator = { navigateToTab(MainTab.TRANSLATE.route) },
                            onOpenFlashcards = { navController.navigate("flashcards?topicId=-1&favorites=false") },
                            onOpenDailyQuiz = { navController.navigate(ROUTE_DAILY_QUIZ) },
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) }
                        )
                    }

                    composable(MainTab.PHRASES.route) {
                        CommonPhrasesScreen(
                            bookmarkedIds = bookmarkedIds,
                            playingUtteranceId = playingUtteranceId,
                            onPlayAudio = { cue, id -> speechHelper.speakPhonetic(cue, id) },
                            onStopAudio = { speechHelper.stop() },
                            onToggleBookmark = viewModel::togglePhraseBookmark
                        )
                    }

                    composable(
                        route = ROUTE_TOPIC_DETAIL,
                        arguments = listOf(navArgument("topicId") { type = NavType.IntType })
                    ) { entry ->
                        val topicId = entry.arguments?.getInt("topicId") ?: 1
                        val topic = PenangCurriculumRepository.getTopicById(topicId)
                            ?: PenangCurriculumRepository.allTopics.first()

                        TopicDetailScreen(
                            topic = topic,
                            bookmarkedIds = bookmarkedIds,
                            deepDiveState = topicDeepDiveState,
                            onBack = { navController.popBackStack() },
                            onToggleBookmark = viewModel::togglePhraseBookmark,
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) },
                            onQuizAnswered = { isCorrect ->
                                viewModel.recordTopicQuizResult(topic.id, isCorrect)
                            },
                            onRequestDeepDive = { viewModel.requestTopicDeepDive(topic) },
                            onAskInTutor = { prompt ->
                                navigateToTab(MainTab.TUTOR.route)
                                viewModel.sendTutorMessage(prompt)
                            },
                            onPracticeFlashcards = {
                                navController.navigate("flashcards?topicId=${topic.id}&favorites=false")
                            }
                        )
                    }

                    composable(
                        route = ROUTE_FLASHCARDS,
                        arguments = listOf(
                            navArgument("topicId") {
                                type = NavType.IntType
                                defaultValue = -1
                            },
                            navArgument("favorites") {
                                type = NavType.BoolType
                                defaultValue = false
                            }
                        )
                    ) { entry ->
                        val argTopicId = entry.arguments?.getInt("topicId") ?: -1
                        val startFav = entry.arguments?.getBoolean("favorites") ?: false
                        FlashcardsScreen(
                            initialTopicId = argTopicId.takeIf { it > 0 },
                            startWithFavorites = startFav,
                            favoriteIds = bookmarkedIds,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = viewModel::togglePhraseBookmark,
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) }
                        )
                    }

                    composable(MainTab.TRANSLATE.route) {
                        TranslatorScreen(
                            direction = direction,
                            inputText = translatorInput,
                            translationState = translationState,
                            deepExplainState = deepExplainState,
                            isRecording = isRecording,
                            recordingSeconds = recordingSeconds,
                            audioState = audioState,
                            selectedPhoto = selectedPhoto,
                            photoState = photoState,
                            onDirectionChange = viewModel::setDirection,
                            onInputChange = viewModel::updateTranslatorInput,
                            onTranslateClick = { viewModel.translateText() },
                            onQuickPhraseClick = viewModel::translateQuickPhrase,
                            onDeepExplainClick = viewModel::explainCurrentTranslationDeeply,
                            onSaveBookmark = { res ->
                                viewModel.saveTranslationBookmark(res)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Saved '${res.hokkienTaiji}' to Favorites")
                                }
                            },
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) },
                            onStartRecording = viewModel::startVoiceRecording,
                            onStopRecording = viewModel::stopVoiceRecordingAndTranslate,
                            onPhotoPicked = viewModel::analyzeSelectedPhoto
                        )
                    }

                    composable(MainTab.TUTOR.route) {
                        TutorScreen(
                            messages = chatMessages,
                            useLiveGrounding = useLiveGrounding,
                            isStreaming = isChatStreaming,
                            errorMessage = chatError,
                            onToggleGrounding = viewModel::toggleLiveGrounding,
                            onSendMessage = viewModel::sendTutorMessage,
                            onResetChat = viewModel::resetChat
                        )
                    }

                    composable(MainTab.FAVORITES.route) {
                        FavoritesScreen(
                            favoriteIds = bookmarkedIds,
                            savedCustomPhrases = savedCustomPhrases,
                            playingUtteranceId = playingUtteranceId,
                            onPlayAudio = { cue, id -> speechHelper.speakPhonetic(cue, id) },
                            onStopAudio = { speechHelper.stop() },
                            onToggleFavoriteId = viewModel::togglePhraseBookmark,
                            onRemoveCustomPhrase = viewModel::removeCustomPhrase,
                            onPracticeFavoritesFlashcards = {
                                navController.navigate("flashcards?topicId=-1&favorites=true")
                            },
                            onOpenVisualStudio = { navController.navigate(ROUTE_STUDIO) }
                        )
                    }

                    composable(ROUTE_STUDIO) {
                        ExploreScreen(
                            bookmarkedPhraseIds = bookmarkedIds,
                            savedCustomPhrases = savedCustomPhrases,
                            selectedResolution = imageResolution,
                            imageGenState = imageGenState,
                            onResolutionSelected = viewModel::setImageResolution,
                            onGenerateFlashcard = viewModel::generateFlashcardArt,
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) },
                            onToggleCurriculumBookmark = viewModel::togglePhraseBookmark,
                            onRemoveCustomPhrase = viewModel::removeCustomPhrase,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ROUTE_DAILY_QUIZ) {
                        DailyQuizScreen(
                            stats = dailyQuizStats,
                            onBack = { navController.popBackStack() },
                            onSpeakCue = { cue -> speechHelper.speakPhonetic(cue) },
                            onQuizRoundFinished = viewModel::recordDailyQuizRound
                        )
                    }
                }
            }
        }
    }
}
