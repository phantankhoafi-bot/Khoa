package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.automirrored.outlined.Article
import androidx.compose.material.icons.automirrored.outlined.Logout
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Headphones
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.BuildConfig
import com.example.R
import com.example.data.AdaptiveGrammarService
import com.example.data.ComicStoryService
import com.example.data.DeepArticleAnalyzerService
import com.example.data.FirestoreRepository
import com.example.data.GeminiTutorService
import com.example.data.GrammarFormula
import com.example.data.ListenSpeakService
import com.example.data.LocalAdaptiveGrammarStore
import com.example.data.LocalComicStore
import com.example.data.LocalListenSpeakStore
import com.example.data.LocalPracticeStore
import com.example.data.LocalSrsStore
import com.example.data.LocalWriteTranslateStore
import com.example.data.LocalYouTubeCacheStore
import com.example.data.OpenRouterClient
import com.example.data.OpenRouterConfigStore
import com.example.data.SharedAiCacheRepository
import com.example.data.PracticeService
import com.example.data.UserDataDeletionManager
import com.example.data.WriteTranslateService
import com.example.data.YouTubeLearningService
import com.example.firebase.authStateFlow
import com.example.firebase.signOutUser
import com.example.model.CefrLevel
import com.example.model.DataUiState
import com.example.model.GeminiModelOption
import com.example.model.TodayPlanAction
import com.example.model.TodaySubTab
import com.example.ui.components.DeleteAllDataConfirmDialog
import com.example.ui.components.GrammarFormulaDetailSections
import com.example.ui.components.PrivacyPolicyModalSheet
import com.example.ui.screens.ArticleAnalysisScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LevelOnboardingScreen
import com.example.ui.screens.LevelOptionCard
import com.example.ui.screens.ListenSpeakHubScreen
import com.example.ui.screens.ListenSpeakScreen
import com.example.ui.screens.MyWordsScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.TodayScreen
import com.example.ui.screens.WriteTranslateScreen
import com.example.ui.screens.YouTubeStudyScreen
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiAmberContainer
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiRose
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.util.FinnishTtsManager
import com.example.viewmodel.AdaptiveGrammarViewModel
import com.example.viewmodel.ListenSpeakViewModel
import com.example.viewmodel.PracticeViewModel
import com.example.viewmodel.SuomiVietViewModel
import com.example.viewmodel.TodayViewModel
import com.example.viewmodel.WriteTranslateViewModel
import com.example.viewmodel.YouTubeViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private enum class SuomiProTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTagName: String
) {
    TODAY("Hôm nay", Icons.Filled.TrackChanges, Icons.Outlined.TrackChanges, "nav_tab_today"),
    LISTEN_SPEAK("Nghe/Nói", Icons.Filled.Headphones, Icons.Outlined.Headphones, "nav_tab_listen"),
    READ("Đọc", Icons.AutoMirrored.Filled.Article, Icons.AutoMirrored.Outlined.Article, "nav_tab_read"),
    WRITE_TRANSLATE("Viết/Dịch", Icons.Filled.EditNote, Icons.Outlined.EditNote, "nav_tab_write"),
    PRACTICE("Luyện tập", Icons.Filled.Bolt, Icons.Outlined.Bolt, "nav_tab_practice"),
    REVIEW_ANKI("Ôn & Anki", Icons.Filled.Psychology, Icons.Outlined.Psychology, "nav_tab_review")
}

@Composable
fun SuomiVietApp(auth: FirebaseAuth = Firebase.auth) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        val uid = user.uid
        val displayName = user.displayName.orEmpty()
        key(uid) {
            AuthenticatedSuomiProShell(
                currentUserId = uid,
                userDisplayName = displayName
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AuthenticatedSuomiProShell(
    currentUserId: String,
    userDisplayName: String
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val ttsManager = remember(context) { FinnishTtsManager(context) }
    DisposableEffect(ttsManager) {
        onDispose { ttsManager.shutdown() }
    }

    val todayViewModel: TodayViewModel = viewModel(key = "today_$currentUserId")
    val todayUiState by todayViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(currentUserId) {
        todayViewModel.bindUser(currentUserId)
    }

    val sharedAiCache = remember(currentUserId) {
        val db = FirebaseFirestore.getInstance(context.getString(R.string.firestore_database_id))
        SharedAiCacheRepository(db = db, currentUserId = currentUserId)
    }
    val savedAiCallsCount by sharedAiCache.savedApiCallsCount.collectAsStateWithLifecycle()

    val openRouterStore = remember(context) { OpenRouterConfigStore(context) }
    val openRouterConfig by openRouterStore.config.collectAsStateWithLifecycle()
    val openRouterClient = remember(openRouterStore) { OpenRouterClient { openRouterStore.config.value } }

    val viewModel: SuomiVietViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                SuomiVietViewModel(
                    firestoreRepository = FirestoreRepository(db),
                    geminiService = GeminiTutorService(openRouterClient),
                    deepArticleAnalyzer = DeepArticleAnalyzerService(sharedAiCache, openRouterClient),
                    comicStoryService = ComicStoryService(openRouterClient),
                    localSrsStore = LocalSrsStore(app.applicationContext, currentUserId),
                    localComicStore = LocalComicStore(app.applicationContext, currentUserId),
                    currentUserId = currentUserId,
                    userDisplayName = userDisplayName
                )
            }
        }
    )

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val activeLevel by viewModel.activeLevel.collectAsStateWithLifecycle()
    val savingProfile by viewModel.savingProfile.collectAsStateWithLifecycle()
    val wordsState by viewModel.wordsState.collectAsStateWithLifecycle()

    val selectedModel by viewModel.selectedModel.collectAsStateWithLifecycle()
    val batchAnalysisMode by viewModel.batchAnalysisMode.collectAsStateWithLifecycle()
    val articleUrl by viewModel.articleUrl.collectAsStateWithLifecycle()
    val fetchingUrl by viewModel.fetchingUrl.collectAsStateWithLifecycle()
    val urlFetchError by viewModel.urlFetchError.collectAsStateWithLifecycle()
    val articleTitle by viewModel.articleTitle.collectAsStateWithLifecycle()
    val articleText by viewModel.articleText.collectAsStateWithLifecycle()
    val sentenceSlots by viewModel.sentenceSlots.collectAsStateWithLifecycle()
    val analysisProgress by viewModel.analysisProgress.collectAsStateWithLifecycle()
    val sessionXp by viewModel.sessionXp.collectAsStateWithLifecycle()

    val srsSnapshot by viewModel.srsSnapshot.collectAsStateWithLifecycle()
    val dailySrsSummary by viewModel.dailySrsSummary.collectAsStateWithLifecycle()
    val flashcardInsights by viewModel.flashcardInsights.collectAsStateWithLifecycle()
    val loadingInsightWordId by viewModel.loadingInsightWordId.collectAsStateWithLifecycle()
    val insightError by viewModel.insightError.collectAsStateWithLifecycle()
    val weaknessOverview by viewModel.weaknessOverview.collectAsStateWithLifecycle()
    val isLoadingWeakness by viewModel.isLoadingWeakness.collectAsStateWithLifecycle()
    val weaknessError by viewModel.weaknessError.collectAsStateWithLifecycle()

    val selectedComicStyle by viewModel.selectedComicStyle.collectAsStateWithLifecycle()
    val comicChapters by viewModel.comicChapters.collectAsStateWithLifecycle()
    val isGeneratingComicScript by viewModel.isGeneratingComicScript.collectAsStateWithLifecycle()
    val comicError by viewModel.comicError.collectAsStateWithLifecycle()
    val vocabImportState by viewModel.vocabImportState.collectAsStateWithLifecycle()

    val youtubeViewModel: YouTubeViewModel = viewModel(
        key = "yt_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                YouTubeViewModel(
                    youtubeService = YouTubeLearningService(sharedAiCache, openRouterClient),
                    cacheStore = LocalYouTubeCacheStore(app.applicationContext, currentUserId)
                )
            }
        }
    )

    val ytUrlInput by youtubeViewModel.urlInput.collectAsStateWithLifecycle()
    val ytActiveVideo by youtubeViewModel.activeVideo.collectAsStateWithLifecycle()
    val ytCachedVideos by youtubeViewModel.cachedVideosList.collectAsStateWithLifecycle()
    val ytTranslating by youtubeViewModel.isTranslatingChunk.collectAsStateWithLifecycle()
    val ytTranslatingChunkIdx by youtubeViewModel.translatingChunkIndex.collectAsStateWithLifecycle()
    val ytError by youtubeViewModel.ytError.collectAsStateWithLifecycle()
    val ytWordLookup by youtubeViewModel.wordLookup.collectAsStateWithLifecycle()
    val ytLookingUpWord by youtubeViewModel.isLookingUpWord.collectAsStateWithLifecycle()
    val ytWordLookupError by youtubeViewModel.wordLookupError.collectAsStateWithLifecycle()

    val listenSpeakViewModel: ListenSpeakViewModel = viewModel(
        key = "ls_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                ListenSpeakViewModel(
                    listenSpeakService = ListenSpeakService(sharedAiCache, openRouterClient),
                    localStore = LocalListenSpeakStore(app.applicationContext, currentUserId),
                    initialLevelCode = activeLevel.code
                )
            }
        }
    )

    val lsSelectedLevel by listenSpeakViewModel.selectedLevelCode.collectAsStateWithLifecycle()
    val lsSelectedTopic by listenSpeakViewModel.selectedTopic.collectAsStateWithLifecycle()
    val lsCustomTopic by listenSpeakViewModel.customTopic.collectAsStateWithLifecycle()
    val lsLessons by listenSpeakViewModel.lessons.collectAsStateWithLifecycle()
    val lsActiveLesson by listenSpeakViewModel.activeLesson.collectAsStateWithLifecycle()
    val lsGenerating by listenSpeakViewModel.isGeneratingLesson.collectAsStateWithLifecycle()
    val lsLessonError by listenSpeakViewModel.lessonError.collectAsStateWithLifecycle()
    val lsSelectedAnswers by listenSpeakViewModel.selectedAnswers.collectAsStateWithLifecycle()
    val lsSpeakingTargetFi by listenSpeakViewModel.speakingTargetFi.collectAsStateWithLifecycle()
    val lsSpeakingTargetVi by listenSpeakViewModel.speakingTargetVi.collectAsStateWithLifecycle()
    val lsLastRecordedFile by listenSpeakViewModel.lastRecordedFile.collectAsStateWithLifecycle()
    val lsLastRecognizedText by listenSpeakViewModel.lastRecognizedText.collectAsStateWithLifecycle()
    val lsEvaluatingSpeech by listenSpeakViewModel.isEvaluatingSpeech.collectAsStateWithLifecycle()
    val lsSpeakingEvaluation by listenSpeakViewModel.speakingEvaluation.collectAsStateWithLifecycle()
    val lsSpeakingError by listenSpeakViewModel.speakingError.collectAsStateWithLifecycle()

    val writeTranslateViewModel: WriteTranslateViewModel = viewModel(
        key = "wt_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                WriteTranslateViewModel(
                    service = WriteTranslateService(sharedAiCache, openRouterClient),
                    localStore = LocalWriteTranslateStore(app.applicationContext, currentUserId),
                    initialLevelCode = activeLevel.code
                )
            }
        }
    )

    val wtSelectedLevel by writeTranslateViewModel.selectedLevelCode.collectAsStateWithLifecycle()
    val wtSelectedTopic by writeTranslateViewModel.selectedTopic.collectAsStateWithLifecycle()
    val wtCustomTopic by writeTranslateViewModel.customTopic.collectAsStateWithLifecycle()
    val wtSavedDrillSets by writeTranslateViewModel.savedDrillSets.collectAsStateWithLifecycle()
    val wtActiveDrillSet by writeTranslateViewModel.activeDrillSet.collectAsStateWithLifecycle()
    val wtGeneratingDrill by writeTranslateViewModel.isGeneratingDrill.collectAsStateWithLifecycle()
    val wtDrillError by writeTranslateViewModel.drillError.collectAsStateWithLifecycle()
    val wtBatchGrading by writeTranslateViewModel.isBatchGrading.collectAsStateWithLifecycle()
    val wtSelectedFormat by writeTranslateViewModel.selectedFormat.collectAsStateWithLifecycle()
    val wtActivePromptTask by writeTranslateViewModel.activePromptTask.collectAsStateWithLifecycle()
    val wtGeneratingPrompt by writeTranslateViewModel.isGeneratingPrompt.collectAsStateWithLifecycle()
    val wtPromptError by writeTranslateViewModel.promptError.collectAsStateWithLifecycle()
    val wtWritingDraft by writeTranslateViewModel.writingDraft.collectAsStateWithLifecycle()
    val wtGradingWriting by writeTranslateViewModel.isGradingWriting.collectAsStateWithLifecycle()
    val wtWritingGrade by writeTranslateViewModel.writingGrade.collectAsStateWithLifecycle()
    val wtWritingGradeError by writeTranslateViewModel.writingGradeError.collectAsStateWithLifecycle()
    val wtSavedWritingRecords by writeTranslateViewModel.savedWritingRecords.collectAsStateWithLifecycle()
    val wtMistakeCounts by writeTranslateViewModel.mistakeCounts.collectAsStateWithLifecycle()

    val practiceViewModel: PracticeViewModel = viewModel(
        key = "pr_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                PracticeViewModel(
                    service = PracticeService(sharedAiCache, openRouterClient),
                    localStore = LocalPracticeStore(app.applicationContext, currentUserId),
                    initialLevelCode = activeLevel.code
                )
            }
        }
    )

    val prSelectedLevel by practiceViewModel.selectedLevelCode.collectAsStateWithLifecycle()
    val prSelectedCategory by practiceViewModel.selectedCategory.collectAsStateWithLifecycle()
    val prSelectedMode by practiceViewModel.selectedMode.collectAsStateWithLifecycle()
    val prSelectedTimer by practiceViewModel.selectedTimer.collectAsStateWithLifecycle()
    val prActiveDrill by practiceViewModel.activeDrill.collectAsStateWithLifecycle()
    val prCurrentQuestionIndex by practiceViewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val prDrillAnswers by practiceViewModel.drillAnswers.collectAsStateWithLifecycle()
    val prFillDrafts by practiceViewModel.fillDrafts.collectAsStateWithLifecycle()
    val prRemainingSeconds by practiceViewModel.remainingSeconds.collectAsStateWithLifecycle()
    val prIsDrillFinished by practiceViewModel.isDrillFinished.collectAsStateWithLifecycle()
    val prTimedOut by practiceViewModel.timedOut.collectAsStateWithLifecycle()
    val prGeneratingDrill by practiceViewModel.isGeneratingDrill.collectAsStateWithLifecycle()
    val prDrillError by practiceViewModel.drillError.collectAsStateWithLifecycle()
    val prSelectedReadingTopic by practiceViewModel.selectedReadingTopic.collectAsStateWithLifecycle()
    val prCustomReadingTopic by practiceViewModel.customReadingTopic.collectAsStateWithLifecycle()
    val prReadingLessons by practiceViewModel.readingLessons.collectAsStateWithLifecycle()
    val prActiveReading by practiceViewModel.activeReading.collectAsStateWithLifecycle()
    val prReadingAnswers by practiceViewModel.readingAnswers.collectAsStateWithLifecycle()
    val prGeneratingReading by practiceViewModel.isGeneratingReading.collectAsStateWithLifecycle()
    val prReadingError by practiceViewModel.readingError.collectAsStateWithLifecycle()
    val prWeaknesses by practiceViewModel.weaknesses.collectAsStateWithLifecycle()

    val adaptiveGrammarViewModel: AdaptiveGrammarViewModel = viewModel(
        key = "ag_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                AdaptiveGrammarViewModel(
                    service = AdaptiveGrammarService(openRouterClient),
                    localStore = LocalAdaptiveGrammarStore(app.applicationContext, currentUserId),
                    initialLevelCode = activeLevel.code
                )
            }
        }
    )
    val adaptiveUiState by adaptiveGrammarViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(
        todayUiState.progress.studiedFormulaIds,
        prWeaknesses,
        wtMistakeCounts
    ) {
        adaptiveGrammarViewModel.syncExternalSignals(
            studiedFormulaIds = todayUiState.progress.studiedFormulaIds,
            weaknesses = prWeaknesses,
            writingMistakeCounts = wtMistakeCounts
        )
    }

    LaunchedEffect(currentUserId, adaptiveUiState.profile.placementCompleted) {
        if (adaptiveUiState.profile.placementCompleted) {
            adaptiveGrammarViewModel.ensureDailySetIfReady()
        }
    }

    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val chatSending by viewModel.chatSending.collectAsStateWithLifecycle()
    val chatError by viewModel.chatError.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var currentTab by rememberSaveable { mutableStateOf(SuomiProTab.TODAY) }
    var showLevelSheet by remember { mutableStateOf(false) }
    var showModelSheet by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var showOpenRouterSheet by remember { mutableStateOf(false) }
    var showCoachSheet by remember { mutableStateOf(false) }
    var showPrivacySheet by remember { mutableStateOf(false) }
    var showDeleteAllConfirm by remember { mutableStateOf(false) }
    var isDeletingAllData by remember { mutableStateOf(false) }
    var activeFormulaSheet by remember { mutableStateOf<GrammarFormula?>(null) }

    LaunchedEffect(viewModel) {
        viewModel.snackbarMessage.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    when (val pState = profileState) {
        is DataUiState.Loading -> {
            Surface(modifier = Modifier.fillMaxSize(), color = SuomiBgDeep) {
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = SuomiCyanPrimary)
                }
            }
            return
        }

        is DataUiState.Success -> {
            if (pState.data == null) {
                LevelOnboardingScreen(
                    isSaving = savingProfile,
                    initialSelection = CefrLevel.B1,
                    onConfirmLevel = { level -> viewModel.selectOrUpdateLevel(level) }
                )
                return
            }
        }

        is DataUiState.Error -> {
            LaunchedEffect(pState.message) {
                snackbarHostState.showSnackbar(pState.message)
            }
        }
    }

    if (currentTab != SuomiProTab.TODAY) {
        BackHandler { currentTab = SuomiProTab.TODAY }
    }

    val savedWordsList = (wordsState as? DataUiState.Success)?.data.orEmpty()
    val savedFinnishSet = remember(savedWordsList) {
        savedWordsList.map { it.finnish.trim().lowercase() }.toSet()
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 660.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = SuomiBgDeep,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            FinnishFlagBadge()
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f, fill = false)) {
                                Text(
                                    text = "SUOMI PRO",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "Tiếng Phần Lan",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    },
                    actions = {
                        // Streak Pill (🔥)
                        Surface(
                            onClick = { currentTab = SuomiProTab.TODAY },
                            shape = RoundedCornerShape(999.dp),
                            color = SuomiAmberContainer,
                            border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("header_streak_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = "Chuỗi ngày học",
                                    tint = SuomiAmber,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(
                                    text = "${todayUiState.progress.currentStreakDays}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiAmber
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        // Level Pill (🎓 B1)
                        Surface(
                            onClick = { showLevelSheet = true },
                            shape = RoundedCornerShape(999.dp),
                            color = SuomiEmeraldContainer,
                            border = BorderStroke(1.dp, SuomiEmerald.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("header_level_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.School,
                                    contentDescription = null,
                                    tint = SuomiEmerald,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = activeLevel.code,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiEmerald
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        // AI Model Pill (🤖 AI)
                        Surface(
                            onClick = { showModelSheet = true },
                            shape = RoundedCornerShape(999.dp),
                            color = SuomiVioletAi,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("header_ai_model_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SmartToy,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "AI",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                        IconButton(
                            onClick = { showSettingsSheet = true },
                            modifier = Modifier.testTag("header_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = "Cài đặt",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = SuomiSurfaceCard)
                )
            },
            floatingActionButton = {
                // Only show floating AI Coach button on Reading screen; all other screens keep bottom clear & use the top-bar AI pill
                if (currentTab == SuomiProTab.READ) {
                    FloatingActionButton(
                        onClick = { showCoachSheet = true },
                        shape = CircleShape,
                        containerColor = SuomiVioletAi,
                        contentColor = Color.White,
                        modifier = Modifier.testTag("floating_ai_coach_fab")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SmartToy,
                            contentDescription = "Mở AI Coach"
                        )
                    }
                }
            },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = SuomiSurfaceCard,
                        tonalElevation = 0.dp
                    ) {
                        SuomiProTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label,
                                        modifier = Modifier.size(20.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = SuomiTealBright,
                                    selectedTextColor = SuomiTealBright,
                                    indicatorColor = SuomiCyanPrimary.copy(alpha = 0.18f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(tab.testTagName)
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
                if (useNavRail) {
                    NavigationRail(
                        containerColor = SuomiSurfaceCard,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.height(8.dp))
                        SuomiProTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag(tab.testTagName)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    when (currentTab) {
                        SuomiProTab.READ -> ArticleAnalysisScreen(
                            levelCode = activeLevel.code,
                            totalWordsCount = savedWordsList.size,
                            sessionXp = todayUiState.progress.totalXp + sessionXp,
                            selectedModel = selectedModel,
                            activeEngineLabel = if (openRouterConfig.shouldUseForArticleAnalysis()) {
                                "🔑 OpenRouter · ${openRouterConfig.shortModelLabel}"
                            } else {
                                selectedModel.displayNameVi
                            },
                            batchMode = batchAnalysisMode,
                            articleUrl = articleUrl,
                            fetchingUrl = fetchingUrl,
                            urlFetchError = urlFetchError,
                            articleTitle = articleTitle,
                            articleText = articleText,
                            sentenceSlots = sentenceSlots,
                            progress = analysisProgress,
                            savedFinnishSet = savedFinnishSet,
                            onUrlChange = viewModel::updateArticleUrl,
                            onFetchUrl = viewModel::fetchArticleFromUrl,
                            onTextChange = viewModel::updateArticleText,
                            onLoadSample = viewModel::loadSampleArticle,
                            onClearInput = viewModel::clearArticleInput,
                            onSelectBatchMode = viewModel::setBatchAnalysisMode,
                            onAnalyzeArticle = {
                                viewModel.analyzeArticleSentenceBySentence()
                                todayViewModel.awardXp(10)
                            },
                            onCancelAnalysis = viewModel::cancelArticleAnalysis,
                            onRetrySentence = viewModel::retrySentence,
                            onRetryAllFailed = viewModel::retryAllFailedSentences,
                            onSaveWord = { w, sentence, title ->
                                viewModel.saveDeepWordToReview(w, sentence, title)
                                todayViewModel.awardXp(5)
                            },
                            onOpenFormula = { activeFormulaSheet = it },
                            onOpenModelPicker = { showModelSheet = true },
                            onOpenReadingPractice = { currentTab = SuomiProTab.PRACTICE },
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            }
                        )

                        SuomiProTab.REVIEW_ANKI -> MyWordsScreen(
                            wordsState = wordsState,
                            dailySrsSummary = dailySrsSummary,
                            srsRecords = srsSnapshot.records,
                            flashcardInsights = flashcardInsights,
                            loadingInsightWordId = loadingInsightWordId,
                            insightError = insightError,
                            weaknessOverview = weaknessOverview,
                            isLoadingWeakness = isLoadingWeakness,
                            weaknessError = weaknessError,
                            selectedComicStyle = selectedComicStyle,
                            comicChapters = comicChapters,
                            isGeneratingComicScript = isGeneratingComicScript,
                            comicError = comicError,
                            vocabImportState = vocabImportState,
                            onRateFlashcard = { word, rating ->
                                viewModel.rateFlashcard(word, rating)
                                todayViewModel.awardXp(5)
                            },
                            onRequestFlashcardAiHelp = viewModel::requestFlashcardAiHelp,
                            onRequestWeaknessOverview = viewModel::requestWeaknessOverview,
                            onSelectComicStyle = viewModel::setComicStyle,
                            onGenerateNextComicChapter = { ids, custom ->
                                viewModel.generateNextComicChapter(ids, custom)
                                todayViewModel.awardXp(10)
                            },
                            onAttachComicImage = viewModel::attachComicPageImage,
                            onAddWord = { fi, vi, type, forms, spoken, ex, notes ->
                                viewModel.saveWord(fi, vi, type, forms, spoken, ex, notes)
                                todayViewModel.awardXp(5)
                            },
                            onImportWordsWithAi = { rawText, onDone ->
                                viewModel.importWordsWithAi(rawText, onDone)
                                todayViewModel.awardXp(10)
                            },
                            onCancelVocabImport = viewModel::cancelVocabImport,
                            onAutoFillWordWithAi = viewModel::autoFillSingleWordWithAi,
                            onUpdateWord = { id, fi, vi, type, forms, spoken, ex, notes ->
                                viewModel.updateWord(id, fi, vi, type, forms, spoken, ex, notes)
                            },
                            onDeleteWord = { word ->
                                viewModel.deleteWord(word)
                            },
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            }
                        )

                        SuomiProTab.TODAY -> TodayScreen(
                            uiState = todayUiState,
                            userLevel = activeLevel,
                            userDisplayName = userDisplayName,
                            srsSummary = dailySrsSummary,
                            weaknesses = prWeaknesses,
                            savedWordCount = savedWordsList.size,
                            dailyGrammarSummary = adaptiveUiState.dailySummary,
                            onSelectSubTab = todayViewModel::selectSubTab,
                            onSelectDailyGoal = todayViewModel::setDailyGoalXp,
                            onPlanAction = { action ->
                                when (action) {
                                    TodayPlanAction.OPEN_DAILY_GRAMMAR -> {
                                        currentTab = SuomiProTab.PRACTICE
                                        adaptiveGrammarViewModel.ensureDailySetIfReady()
                                    }
                                    TodayPlanAction.OPEN_SRS_FLASHCARDS -> currentTab = SuomiProTab.REVIEW_ANKI
                                    TodayPlanAction.OPEN_WEAKNESS_PRACTICE -> currentTab = SuomiProTab.PRACTICE
                                    TodayPlanAction.OPEN_LISTEN_SPEAK -> currentTab = SuomiProTab.LISTEN_SPEAK
                                    TodayPlanAction.OPEN_WRITE_TRANSLATE -> currentTab = SuomiProTab.WRITE_TRANSLATE
                                    TodayPlanAction.OPEN_READ_ANALYZER -> currentTab = SuomiProTab.READ
                                    TodayPlanAction.OPEN_GRAMMAR_BANK -> todayViewModel.selectSubTab(TodaySubTab.FORMULAS)
                                }
                            },
                            onSearchQueryChange = todayViewModel::updateSearchQuery,
                            onSelectLevelFilter = todayViewModel::selectLevelFilter,
                            onSelectCategoryFilter = todayViewModel::selectCategoryFilter,
                            onClearFilters = todayViewModel::clearFilters,
                            onToggleFormulaExpanded = todayViewModel::toggleFormulaExpanded,
                            onToggleFormulaStudied = todayViewModel::toggleFormulaStudied,
                            onSpeakFinnish = { text ->
                                if (!ttsManager.speak(text, slow = false)) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
                                    }
                                }
                            }
                        )

                        SuomiProTab.LISTEN_SPEAK -> ListenSpeakHubScreen(
                            dialogueContent = {
                                ListenSpeakScreen(
                                    selectedLevelCode = lsSelectedLevel,
                                    selectedTopic = lsSelectedTopic,
                                    customTopic = lsCustomTopic,
                                    lessons = lsLessons,
                                    activeLesson = lsActiveLesson,
                                    isGeneratingLesson = lsGenerating,
                                    lessonError = lsLessonError,
                                    selectedAnswers = lsSelectedAnswers,
                                    speakingTargetFi = lsSpeakingTargetFi,
                                    speakingTargetVi = lsSpeakingTargetVi,
                                    lastRecordedFile = lsLastRecordedFile,
                                    lastRecognizedText = lsLastRecognizedText,
                                    isEvaluatingSpeech = lsEvaluatingSpeech,
                                    speakingEvaluation = lsSpeakingEvaluation,
                                    speakingError = lsSpeakingError,
                                    onSelectLevel = listenSpeakViewModel::selectLevel,
                                    onSelectTopic = listenSpeakViewModel::selectTopic,
                                    onCustomTopicChange = listenSpeakViewModel::updateCustomTopic,
                                    onGenerateLesson = listenSpeakViewModel::generateDialogueLesson,
                                    onSelectLesson = listenSpeakViewModel::selectLesson,
                                    onDeleteLesson = listenSpeakViewModel::deleteLesson,
                                    onSelectAnswer = listenSpeakViewModel::selectAnswer,
                                    onResetQuiz = listenSpeakViewModel::resetQuizAnswers,
                                    onSetSpeakingTarget = listenSpeakViewModel::setSpeakingTarget,
                                    onEvaluateAudioFile = listenSpeakViewModel::evaluateAudioFile,
                                    onLivePartialSpeech = listenSpeakViewModel::updateLiveRecognizedText,
                                    onEvaluateRecognizedSpeech = listenSpeakViewModel::evaluateRecognizedSpeech,
                                    onSpeechCaptureError = listenSpeakViewModel::setSpeakingError,
                                    onRetryEvaluation = listenSpeakViewModel::retryLastEvaluation,
                                    onShowMessage = { msg ->
                                        scope.launch { snackbarHostState.showSnackbar(msg) }
                                    }
                                )
                            },
                            youtubeContent = {
                                YouTubeStudyScreen(
                                    urlInput = ytUrlInput,
                                    activeVideo = ytActiveVideo,
                                    cachedVideos = ytCachedVideos,
                                    isTranslatingChunk = ytTranslating,
                                    translatingChunkIndex = ytTranslatingChunkIdx,
                                    ytError = ytError,
                                    wordLookup = ytWordLookup,
                                    isLookingUpWord = ytLookingUpWord,
                                    wordLookupError = ytWordLookupError,
                                    savedFinnishSet = savedFinnishSet,
                                    onUrlInputChange = youtubeViewModel::updateUrlInput,
                                    onLoadYouTubeUrl = {
                                        youtubeViewModel.loadYouTubeUrl(
                                            onCachedHit = {
                                                scope.launch {
                                                    snackbarHostState.showSnackbar("⚡ Đã mở phụ đề lưu trên máy (không gọi API).")
                                                }
                                            }
                                        )
                                    },
                                    onSelectCachedVideo = youtubeViewModel::selectCachedVideo,
                                    onDeleteCachedVideo = youtubeViewModel::deleteCachedVideo,
                                    onUpdateVideoDuration = youtubeViewModel::updateVideoDuration,
                                    onTranslateChunk = youtubeViewModel::translateChunk,
                                    onLookupWord = { word, fi, vi ->
                                        youtubeViewModel.lookupWord(word, fi, vi, activeLevel)
                                    },
                                    onRetryLookupWord = { youtubeViewModel.retryLookupWord(activeLevel) },
                                    onDismissWordLookup = youtubeViewModel::dismissWordLookup,
                                    onSaveLookupWord = { lookup ->
                                        viewModel.saveWord(
                                            finnish = lookup.baseForm,
                                            vietnamese = lookup.vietnameseMeaning,
                                            wordType = lookup.wordType,
                                            keyForms = "${lookup.wordInContext} · ${lookup.grammarForm}",
                                            exampleSentence = "${lookup.sentenceFi} (${lookup.sentenceVi})",
                                            notes = lookup.noteVi
                                        )
                                    },
                                    onShowMessage = { msg ->
                                        scope.launch { snackbarHostState.showSnackbar(msg) }
                                    }
                                )
                            }
                        )

                        SuomiProTab.WRITE_TRANSLATE -> WriteTranslateScreen(
                            selectedLevelCode = wtSelectedLevel,
                            selectedTopic = wtSelectedTopic,
                            customTopic = wtCustomTopic,
                            savedDrillSets = wtSavedDrillSets,
                            activeDrillSet = wtActiveDrillSet,
                            isGeneratingDrill = wtGeneratingDrill,
                            drillError = wtDrillError,
                            isBatchGrading = wtBatchGrading,
                            selectedFormat = wtSelectedFormat,
                            activePromptTask = wtActivePromptTask,
                            isGeneratingPrompt = wtGeneratingPrompt,
                            promptError = wtPromptError,
                            writingDraft = wtWritingDraft,
                            isGradingWriting = wtGradingWriting,
                            writingGrade = wtWritingGrade,
                            writingGradeError = wtWritingGradeError,
                            savedWritingRecords = wtSavedWritingRecords,
                            onSelectLevel = writeTranslateViewModel::selectLevel,
                            onSelectTopic = writeTranslateViewModel::selectTopic,
                            onCustomTopicChange = writeTranslateViewModel::updateCustomTopic,
                            onSelectSavedDrillSet = writeTranslateViewModel::selectSavedDrillSet,
                            onGenerate5SentenceDrill = writeTranslateViewModel::generate5SentenceDrill,
                            onUpdateSentenceAnswer = writeTranslateViewModel::updateSentenceAnswer,
                            onGradeSingleSentence = writeTranslateViewModel::gradeSingleSentence,
                            onGradeAllFilledSentences = writeTranslateViewModel::gradeAllFilledSentences,
                            onSelectFormat = writeTranslateViewModel::selectFormat,
                            onGenerateWritingPrompt = writeTranslateViewModel::generateWritingPrompt,
                            onClearPromptForFreeWrite = writeTranslateViewModel::clearWritingPromptForFreeWrite,
                            onWritingDraftChange = writeTranslateViewModel::updateWritingDraft,
                            onGradeWritingSubmission = writeTranslateViewModel::gradeWritingSubmission,
                            onSelectSavedWritingRecord = writeTranslateViewModel::selectSavedWritingRecord,
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            }
                        )

                        SuomiProTab.PRACTICE -> PracticeScreen(
                            selectedLevelCode = prSelectedLevel,
                            selectedCategory = prSelectedCategory,
                            selectedMode = prSelectedMode,
                            selectedTimer = prSelectedTimer,
                            activeDrill = prActiveDrill,
                            currentQuestionIndex = prCurrentQuestionIndex,
                            drillAnswers = prDrillAnswers,
                            fillDrafts = prFillDrafts,
                            remainingSeconds = prRemainingSeconds,
                            isDrillFinished = prIsDrillFinished,
                            timedOut = prTimedOut,
                            isGeneratingDrill = prGeneratingDrill,
                            drillError = prDrillError,
                            selectedReadingTopic = prSelectedReadingTopic,
                            customReadingTopic = prCustomReadingTopic,
                            readingLessons = prReadingLessons,
                            activeReading = prActiveReading,
                            readingAnswers = prReadingAnswers,
                            isGeneratingReading = prGeneratingReading,
                            readingError = prReadingError,
                            weaknesses = prWeaknesses,
                            writingMistakeCounts = wtMistakeCounts,
                            savedFinnishSet = savedFinnishSet,
                            onSelectLevel = practiceViewModel::selectLevel,
                            onSelectCategory = practiceViewModel::selectCategory,
                            onSelectMode = practiceViewModel::selectMode,
                            onSelectTimer = practiceViewModel::selectTimer,
                            onGenerateTimedDrill = practiceViewModel::generateTimedDrill,
                            onSelectQuestionIndex = practiceViewModel::selectQuestionIndex,
                            onUpdateFillDraft = practiceViewModel::updateFillDraft,
                            onAppendCharToFillDraft = practiceViewModel::appendCharToFillDraft,
                            onSubmitDrillAnswer = { qId, ans ->
                                practiceViewModel.submitDrillAnswer(qId, ans)
                                todayViewModel.awardXp(5)
                            },
                            onFinishDrillEarly = {
                                practiceViewModel.finishDrill(wasTimeout = false)
                                todayViewModel.awardXp(10)
                            },
                            onSelectReadingTopic = practiceViewModel::selectReadingTopic,
                            onCustomReadingTopicChange = practiceViewModel::updateCustomReadingTopic,
                            onGenerateReading = practiceViewModel::generateReadingPassage,
                            onSelectReading = practiceViewModel::selectReadingLesson,
                            onDeleteReading = practiceViewModel::deleteReadingLesson,
                            onAnswerReadingQuestion = { qId, optIdx ->
                                practiceViewModel.answerReadingQuestion(qId, optIdx)
                                todayViewModel.awardXp(5)
                            },
                            onResetReadingAnswers = practiceViewModel::resetReadingAnswers,
                            onSaveVocabToAnki = { vocab ->
                                viewModel.saveWord(
                                    finnish = vocab.finnishBase,
                                    vietnamese = vocab.vietnamese,
                                    notes = vocab.noteVi
                                )
                                todayViewModel.awardXp(5)
                            },
                            onMarkWeaknessMastered = practiceViewModel::markWeaknessMastered,
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            },
                            adaptiveUiState = adaptiveUiState,
                            activeAiLabel = if (openRouterConfig.shouldUseForOtherFeatures()) {
                                "🔑 OpenRouter · ${openRouterConfig.shortModelLabel}"
                            } else {
                                selectedModel.displayNameVi
                            },
                            onOpenModelPicker = { showModelSheet = true },
                            onOpenFormula = { activeFormulaSheet = it },
                            onStartPlacementTest = adaptiveGrammarViewModel::startPlacementTest,
                            onSkipPlacementWithLevel = adaptiveGrammarViewModel::skipPlacementAndUseLevel,
                            onOpenOrGenerateDailySet = adaptiveGrammarViewModel::openOrGenerateDailySet,
                            onGenerateExtraSet = adaptiveGrammarViewModel::generateExtraSet,
                            onCancelAdaptiveGen = adaptiveGrammarViewModel::cancelGeneration,
                            onRetryAdaptiveGen = adaptiveGrammarViewModel::retryLastGeneration,
                            onSelectAdaptiveQuestionIndex = adaptiveGrammarViewModel::selectQuestionIndex,
                            onUpdateAdaptiveFillDraft = adaptiveGrammarViewModel::updateFillDraft,
                            onAppendAdaptiveChar = adaptiveGrammarViewModel::appendCharToFillDraft,
                            onSubmitAdaptiveAnswer = { qId, ans ->
                                adaptiveGrammarViewModel.submitAnswer(
                                    questionId = qId,
                                    rawAnswer = ans,
                                    onAwardXp = { xp -> todayViewModel.awardXp(xp) },
                                    onRecordWrongToWeakness = { q, wrongAns ->
                                        practiceViewModel.recordExternalWeakness(
                                            formulaId = q.formulaId,
                                            promptFi = q.promptFi,
                                            userWrongAnswer = wrongAns,
                                            correctAnswer = q.correctAnswer,
                                            explanationVi = q.explanationVi
                                        )
                                    }
                                )
                            },
                            onReportFaultyAdaptiveQuestion = { qId ->
                                adaptiveGrammarViewModel.reportFaultyQuestion(
                                    questionId = qId,
                                    onAwardXp = { xp -> todayViewModel.awardXp(xp) }
                                )
                                scope.launch {
                                    snackbarHostState.showSnackbar("🚩 Đã loại câu AI bị lỗi và không trừ điểm của bạn.")
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    // --- Gemini Model Picker Sheet ---
    if (showModelSheet) {
        ModalBottomSheet(
            onDismissRequest = { showModelSheet = false },
            containerColor = SuomiSurfaceCard
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "🤖 Chọn mô hình AI phân tích",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
                Surface(
                    onClick = {
                        showModelSheet = false
                        showOpenRouterSheet = true
                    },
                    shape = RoundedCornerShape(14.dp),
                    color = if (openRouterConfig.hasKey) SuomiTealBright.copy(alpha = 0.16f) else SuomiSurfaceElevated,
                    border = BorderStroke(
                        1.5.dp,
                        if (openRouterConfig.hasKey) SuomiTealBright else SuomiVioletAi.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("model_sheet_openrouter_button")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(
                            text = if (openRouterConfig.hasKey) {
                                "🔑 OpenRouter (BYOK) đang bật · ${openRouterConfig.shortModelLabel}"
                            } else {
                                "🔑 Tự nhập API Key OpenRouter (không sợ giới hạn Gemini)"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright
                        )
                        Text(
                            text = if (openRouterConfig.hasKey) {
                                "Bấm để đổi model, đổi key hoặc bật/tắt OpenRouter cho từng tính năng."
                            } else {
                                "Dán key OpenRouter cho Mổ xẻ câu báo & các mục khác (Quét link báo vẫn dùng Gemini)."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = "Các câu chạy đồng loạt siêu nhanh, giữ gọn Dịch tự nhiên + Cấu trúc câu (Mục 2) + Phân tích từng từ (Mục 4).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                GeminiModelOption.entries.forEach { option ->
                    val isSelected = selectedModel == option
                    Surface(
                        onClick = {
                            viewModel.setSelectedModel(option)
                            showModelSheet = false
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) SuomiVioletAi.copy(alpha = 0.22f) else SuomiSurfaceElevated,
                        border = BorderStroke(
                            if (isSelected) 2.dp else 1.dp,
                            if (isSelected) SuomiVioletAi else SuomiBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("model_option_${option.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = option.displayNameVi,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color.White
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(999.dp),
                                        color = SuomiCyanPrimary.copy(alpha = 0.2f)
                                    ) {
                                        Text(
                                            text = option.badgeVi,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SuomiTealBright,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = option.descriptionVi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Đang chọn",
                                    tint = SuomiTealBright
                                )
                            }
                        }
                    }
                }
                Button(
                    onClick = {
                        showModelSheet = false
                        showCoachSheet = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.SmartToy, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Mở hộp thoại AI Coach", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // --- Level Switcher Sheet ---
    if (showLevelSheet) {
        ModalBottomSheet(
            onDismissRequest = { showLevelSheet = false },
            containerColor = SuomiSurfaceCard
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "🎓 Trình độ tiếng Phần Lan",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
                CefrLevel.entries.forEach { lvl ->
                    LevelOptionCard(
                        level = lvl,
                        selected = activeLevel == lvl,
                        onClick = {
                            viewModel.selectOrUpdateLevel(lvl)
                            showLevelSheet = false
                        }
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // --- Grammar Formula Detail Sheet (linked from Article Analysis grammar points) ---
    activeFormulaSheet?.let { formula ->
        ModalBottomSheet(
            onDismissRequest = { activeFormulaSheet = null },
            containerColor = SuomiSurfaceCard
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = SuomiVioletAi.copy(alpha = 0.28f)
                    ) {
                        Text(
                            text = formula.level,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = SuomiCyanPrimary.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = formula.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = SuomiTealBright,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Text(
                    text = formula.titleVi,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiBgDeep,
                    border = BorderStroke(1.dp, SuomiBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = formula.rulePattern,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                if (formula.detail != null) {
                    GrammarFormulaDetailSections(
                        detail = formula.detail,
                        onSpeakFinnish = { text ->
                            if (!ttsManager.speak(text, slow = false)) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Thiết bị chưa tải gói giọng đọc tiếng Phần Lan (fi-FI).")
                                }
                            }
                        }
                    )
                } else {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuomiAmberContainer,
                        border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "💡 Mẹo nhớ: ${formula.memoryTipVi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFDE68A),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    if (formula.commonMistakeVi.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SuomiRose.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, SuomiRose.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Lỗi hay gặp: ${formula.commonMistakeVi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFFE4E6),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    formula.examples.forEach { (fi, vi) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SuomiSurfaceElevated,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = fi, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = Color.White)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(text = vi, style = MaterialTheme.typography.bodySmall, color = SuomiTealBright)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // --- Settings Sheet ---
    if (showSettingsSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSettingsSheet = false },
            containerColor = SuomiSurfaceCard
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("⚙️ Cài đặt SUOMI PRO", style = MaterialTheme.typography.titleLarge, color = Color.White)
                Text(
                    text = "Tài khoản: ${userDisplayName.ifBlank { "Học viên SUOMI PRO" }} · Đồng bộ đám mây + bộ nhớ cục bộ ngoại tuyến.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiTealBright.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, SuomiTealBright.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_ai_savings_badge")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (openRouterConfig.hasKey) {
                                "🔑 OpenRouter BYOK · ${openRouterConfig.shortModelLabel}"
                            } else {
                                "⚡ Chế độ tiết kiệm AI đang bật"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = SuomiTealBright
                        )
                        Text(
                            text = if (openRouterConfig.hasKey) {
                                "Mổ xẻ bài báo: ${if (openRouterConfig.enabledForArticleAnalysis) "OpenRouter" else "Gemini"} · Phần khác: ${if (openRouterConfig.enabledForOtherFeatures) "OpenRouter" else "Gemini"} · Quét link báo: Gemini · Bộ nhớ chung đã tiết kiệm $savedAiCallsCount lượt AI."
                            } else {
                                "Mặc định dùng Gemini 3.5 Flash-Lite + Bộ nhớ đám mây dùng chung (đã tiết kiệm $savedAiCallsCount lượt gọi AI trong phiên này)."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }

                HorizontalDivider(color = SuomiBorder)
                Button(
                    onClick = {
                        showSettingsSheet = false
                        showOpenRouterSheet = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_openrouter_button")
                ) {
                    Text(
                        text = if (openRouterConfig.hasKey) {
                            "🔑 Cài đặt API OpenRouter (Đang bật)"
                        } else {
                            "🔑 Nhập API Key OpenRouter (BYOK)"
                        },
                        color = SuomiBgDeep,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(
                    onClick = {
                        showSettingsSheet = false
                        showModelSheet = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiSurfaceElevated),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Chọn mô hình Gemini (${selectedModel.displayNameVi})", color = Color.White)
                }
                Button(
                    onClick = {
                        showSettingsSheet = false
                        showLevelSheet = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiSurfaceElevated),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Đổi trình độ (Hiện tại: ${activeLevel.code})", color = Color.White)
                }

                Button(
                    onClick = {
                        showSettingsSheet = false
                        showPrivacySheet = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiSurfaceElevated),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_privacy_policy_button")
                ) {
                    Text("Chính sách quyền riêng tư & Điều khoản", color = SuomiTealBright)
                }

                Button(
                    onClick = {
                        showSettingsSheet = false
                        showDeleteAllConfirm = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiRose.copy(alpha = 0.22f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_delete_all_data_button")
                ) {
                    Text("Xóa toàn bộ dữ liệu của tôi", color = Color(0xFFFFE4E6), fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        showSettingsSheet = false
                        signOutUser(credentialManager = credentialManager, scope = scope)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_sign_out_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Logout,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Đăng xuất Google", color = MaterialTheme.colorScheme.onErrorContainer)
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showOpenRouterSheet) {
        OpenRouterSettingsSheet(
            currentConfig = openRouterConfig,
            openRouterClient = openRouterClient,
            onSave = { apiKey, modelId, useForArticle, useForOthers ->
                val saved = openRouterStore.save(
                    apiKey = apiKey,
                    modelId = modelId,
                    enabledForArticleAnalysis = useForArticle,
                    enabledForOtherFeatures = useForOthers
                )
                scope.launch {
                    val msg = if (saved.hasKey) {
                        "🔑 Đã lưu OpenRouter (${saved.shortModelLabel})."
                    } else {
                        "Đã lưu cấu hình — hiện chưa có key nên dùng Gemini."
                    }
                    snackbarHostState.showSnackbar(msg)
                }
            },
            onClear = {
                openRouterStore.clear()
                scope.launch {
                    snackbarHostState.showSnackbar("Đã xóa API key OpenRouter, quay lại dùng Gemini.")
                }
            },
            onDismiss = { showOpenRouterSheet = false }
        )
    }

    if (showPrivacySheet) {
        PrivacyPolicyModalSheet(onDismiss = { showPrivacySheet = false })
    }

    if (showDeleteAllConfirm) {
        DeleteAllDataConfirmDialog(
            isDeleting = isDeletingAllData,
            onDismiss = { showDeleteAllConfirm = false },
            onConfirmDelete = {
                if (!isDeletingAllData) {
                    isDeletingAllData = true
                    scope.launch {
                        val db = FirebaseFirestore.getInstance(context.getString(R.string.firestore_database_id))
                        val repo = FirestoreRepository(db)
                        val cloudResult = repo.deleteAllUserData(currentUserId)
                        withContext(Dispatchers.IO) {
                            UserDataDeletionManager.clearAllLocalUserData(context, currentUserId)
                        }
                        todayViewModel.resetInMemory()
                        isDeletingAllData = false
                        showDeleteAllConfirm = false
                        if (cloudResult.isFailure) {
                            snackbarHostState.showSnackbar("Đã xóa dữ liệu trên máy. Kiểm tra mạng để xóa hoàn tất dữ liệu đám mây.")
                        }
                        signOutUser(credentialManager = credentialManager, scope = scope)
                    }
                }
            }
        )
    }

    // --- AI Coach Quick Sheet ---
    if (showCoachSheet) {
        ModalBottomSheet(
            onDismissRequest = { showCoachSheet = false },
            containerColor = SuomiSurfaceCard
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.85f)
            ) {
                ChatScreen(
                    level = activeLevel,
                    messages = chatMessages,
                    isSending = chatSending,
                    errorMessage = chatError,
                    onSendMessage = { text, bmp ->
                        viewModel.sendChatMessage(text, bmp)
                        todayViewModel.awardXp(5)
                    },
                    onRetryLastMessage = { viewModel.retryLastChatMessage() },
                    onResetChat = { viewModel.resetChat() },
                    onShowMessage = { msg -> scope.launch { snackbarHostState.showSnackbar(msg) } }
                )
            }
        }
    }
}

@Composable
private fun FinnishFlagBadge() {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFF0E1D2F))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .align(Alignment.Center)
                .background(Color(0xFF0A4DA2))
        )
        Box(
            modifier = Modifier
                .padding(start = 9.dp)
                .fillMaxHeight()
                .width(8.dp)
                .background(Color(0xFF0A4DA2))
        )
    }
}
