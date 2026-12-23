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
import com.example.data.ComicStoryService
import com.example.data.DeepArticleAnalyzerService
import com.example.data.FirestoreRepository
import com.example.data.GeminiTutorService
import com.example.data.GrammarFormula
import com.example.firebase.authStateFlow
import com.example.firebase.getLocalAppCheckDebugToken
import com.example.firebase.signOutUser
import com.example.model.CefrLevel
import com.example.model.DataUiState
import com.example.model.GeminiModelOption
import com.example.ui.screens.ArticleAnalysisScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LevelOnboardingScreen
import com.example.ui.screens.LevelOptionCard
import com.example.ui.screens.MyWordsScreen
import com.example.ui.theme.SuomiAmber
import com.example.ui.theme.SuomiAmberContainer
import com.example.ui.theme.SuomiBgDeep
import com.example.ui.theme.SuomiBorder
import com.example.ui.theme.SuomiCyanPrimary
import com.example.ui.theme.SuomiEmerald
import com.example.ui.theme.SuomiEmeraldContainer
import com.example.ui.theme.SuomiSurfaceCard
import com.example.ui.theme.SuomiSurfaceElevated
import com.example.ui.theme.SuomiTealBright
import com.example.ui.theme.SuomiVioletAi
import com.example.viewmodel.SuomiVietViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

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
                    geminiService = GeminiTutorService(),
                    deepArticleAnalyzer = DeepArticleAnalyzerService(),
                    comicStoryService = ComicStoryService(),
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
    val articleUrl by viewModel.articleUrl.collectAsStateWithLifecycle()
    val fetchingUrl by viewModel.fetchingUrl.collectAsStateWithLifecycle()
    val urlFetchError by viewModel.urlFetchError.collectAsStateWithLifecycle()
    val articleTitle by viewModel.articleTitle.collectAsStateWithLifecycle()
    val articleText by viewModel.articleText.collectAsStateWithLifecycle()
    val sentenceSlots by viewModel.sentenceSlots.collectAsStateWithLifecycle()
    val analysisProgress by viewModel.analysisProgress.collectAsStateWithLifecycle()
    val sessionXp by viewModel.sessionXp.collectAsStateWithLifecycle()

    val smartDailyPlan by viewModel.smartDailyPlan.collectAsStateWithLifecycle()
    val isBuildingSmartPlan by viewModel.isBuildingSmartPlan.collectAsStateWithLifecycle()
    val selectedComicStyle by viewModel.selectedComicStyle.collectAsStateWithLifecycle()
    val comicChapters by viewModel.comicChapters.collectAsStateWithLifecycle()
    val isGeneratingComicScript by viewModel.isGeneratingComicScript.collectAsStateWithLifecycle()
    val comicError by viewModel.comicError.collectAsStateWithLifecycle()

    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val chatSending by viewModel.chatSending.collectAsStateWithLifecycle()
    val chatError by viewModel.chatError.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    // Open directly on Đọc (Đọc báo & Mổ xẻ) in Step 1 so the user can test Article Analysis immediately!
    var currentTab by rememberSaveable { mutableStateOf(SuomiProTab.READ) }
    var showLevelSheet by remember { mutableStateOf(false) }
    var showModelSheet by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var showCoachSheet by remember { mutableStateOf(false) }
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

    if (currentTab != SuomiProTab.READ) {
        BackHandler { currentTab = SuomiProTab.READ }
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
                                    text = "Tiếng Phần Lan · Voxel ${activeLevel.code}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    },
                    actions = {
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
                        Spacer(modifier = Modifier.width(4.dp))
                        // Streak Pill (🔥 0d)
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = SuomiAmberContainer,
                            border = BorderStroke(1.dp, SuomiAmber.copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = SuomiAmber,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "${savedWordsList.size}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = SuomiAmber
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
                            sessionXp = sessionXp,
                            selectedModel = selectedModel,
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
                            onAnalyzeArticle = viewModel::analyzeArticleSentenceBySentence,
                            onCancelAnalysis = viewModel::cancelArticleAnalysis,
                            onRetrySentence = viewModel::retrySentence,
                            onRetryAllFailed = viewModel::retryAllFailedSentences,
                            onSaveWord = viewModel::saveDeepWordToReview,
                            onOpenFormula = { activeFormulaSheet = it },
                            onOpenModelPicker = { showModelSheet = true },
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            }
                        )

                        SuomiProTab.REVIEW_ANKI -> MyWordsScreen(
                            wordsState = wordsState,
                            smartDailyPlan = smartDailyPlan,
                            isBuildingSmartPlan = isBuildingSmartPlan,
                            selectedComicStyle = selectedComicStyle,
                            comicChapters = comicChapters,
                            isGeneratingComicScript = isGeneratingComicScript,
                            comicError = comicError,
                            onRefreshSmartPlan = viewModel::refreshSmartDailyPlan,
                            onSelectComicStyle = viewModel::setComicStyle,
                            onGenerateNextComicChapter = viewModel::generateNextComicChapter,
                            onRetryComicArtwork = viewModel::retryComicArtwork,
                            onAddWord = { fi, vi, type, forms, spoken, ex, notes ->
                                viewModel.saveWord(fi, vi, type, forms, spoken, ex, notes)
                            },
                            onUpdateWord = { id, fi, vi, type, forms, spoken, ex, notes ->
                                viewModel.updateWord(id, fi, vi, type, forms, spoken, ex, notes)
                            },
                            onRecordReview = { word, newMastery ->
                                viewModel.recordFlashcardReview(word, newMastery)
                            },
                            onDeleteWord = { word ->
                                viewModel.deleteWord(word)
                            },
                            onShowMessage = { msg ->
                                scope.launch { snackbarHostState.showSnackbar(msg) }
                            }
                        )

                        SuomiProTab.TODAY -> StepPlaceholderScreen(
                            title = "🎯 Hôm nay & 128 Công thức",
                            description = "Mục tiêu hằng ngày, bảng xếp hạng XP khối Voxel, tiến độ tiếng Phần Lan theo cấp độ và kho công thức ngữ pháp tìm kiếm nhanh.",
                            onGoToArticleAnalysis = { currentTab = SuomiProTab.READ }
                        )

                        SuomiProTab.LISTEN_SPEAK -> StepPlaceholderScreen(
                            title = "🎧 Nghe / Nói tiếng Phần Lan",
                            description = "Luyện nghe tiếng Phần Lan đời sống, nhận diện giọng nói và chấm phát âm + sửa câu tự nhiên theo trình độ của bạn.",
                            onGoToArticleAnalysis = { currentTab = SuomiProTab.READ }
                        )

                        SuomiProTab.WRITE_TRANSLATE -> StepPlaceholderScreen(
                            title = "✍️ Viết / Dịch Việt → Phần Lan",
                            description = "Luyện viết tin nhắn/đoạn văn hằng ngày, dịch 5 câu Việt → Phần Lan (dễ → khó) và chấm lỗi biến cách chi tiết.",
                            onGoToArticleAnalysis = { currentTab = SuomiProTab.READ }
                        )

                        SuomiProTab.PRACTICE -> StepPlaceholderScreen(
                            title = "⚡ Luyện tập theo điểm yếu",
                            description = "Bài tập trắc nghiệm/điền từ có đếm giờ theo điểm yếu (Rektio, K-P-T, Phân từ, Bị động) và các tình huống giao tiếp đời sống.",
                            onGoToArticleAnalysis = { currentTab = SuomiProTab.READ }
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
                    text = "🤖 Chọn mô hình Gemini phân tích",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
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
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // --- Settings Sheet ---
    if (showSettingsSheet) {
        val localDebugToken = remember(showSettingsSheet) {
            if (BuildConfig.DEBUG) getLocalAppCheckDebugToken(context) else null
        }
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
                HorizontalDivider(color = SuomiBorder)
                Button(
                    onClick = {
                        showSettingsSheet = false
                        showModelSheet = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Chọn mô hình Gemini (${selectedModel.displayNameVi})")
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

                if (BuildConfig.DEBUG && !localDebugToken.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SuomiBgDeep,
                        border = BorderStroke(1.dp, SuomiVioletAi.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "🔑 Mã App Check của máy này (kích hoạt AI)",
                                style = MaterialTheme.typography.labelLarge,
                                color = SuomiTealBright
                            )
                            Text(
                                text = localDebugToken,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White
                            )
                            Button(
                                onClick = {
                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("App Check Debug Token", localDebugToken))
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Đã chép mã App Check! Dán vào Firebase App Check → Manage debug tokens.")
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SuomiVioletAi),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("copy_app_check_token_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Chép mã App Check Token", color = Color.White)
                            }
                        }
                    }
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

    // --- AI Coach Quick Sheet ---
    if (showCoachSheet) {
        ModalBottomSheet(
            onDismissRequest = { showCoachSheet = false },
            containerColor = SuomiSurfaceCard
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(540.dp)
            ) {
                ChatScreen(
                    level = activeLevel,
                    messages = chatMessages,
                    isSending = chatSending,
                    errorMessage = chatError,
                    onSendMessage = { text, bmp -> viewModel.sendChatMessage(text, bmp) },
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
        // Nordic dark cobalt cross matching Screenshot 1-11
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .align(Alignment.Center)
                .background(Color(0xFF0A4DA2))
        )
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(8.dp)
                .padding(start = 0.dp)
                .align(Alignment.CenterStart)
                .padding(start = 0.dp)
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

@Composable
private fun StepPlaceholderScreen(
    title: String,
    description: String,
    onGoToArticleAnalysis: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = SuomiSurfaceCard,
            border = BorderStroke(1.dp, SuomiBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = SuomiTealBright
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SuomiSurfaceElevated,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "📌 Bước 1 đã sẵn sàng khung app SUOMI PRO và tính năng Đọc báo & Mổ xẻ 2 lớp AI. Bạn hãy test xong câu mẫu rồi nhắn \"tiếp\" để mình xây tiếp từng tab này nhé!",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                Button(
                    onClick = onGoToArticleAnalysis,
                    colors = ButtonDefaults.buttonColors(containerColor = SuomiCyanPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Mở ngay tab Đọc báo & Mổ xẻ",
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
