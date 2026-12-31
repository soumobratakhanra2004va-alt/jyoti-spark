package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.JyotiSparksBottomNav
import com.example.ui.components.JyotiSparksTopBar
import com.example.ui.components.JyotiSplashScreen
import com.example.ui.components.fluidElasticOverscroll
import com.example.ui.screens.games.BrainPuzzleScreen
import com.example.ui.screens.games.GamesHubScreen
import com.example.ui.screens.games.MathSparkGameScreen
import com.example.ui.screens.games.MemorySparkGameScreen
import com.example.ui.screens.games.ScienceLabGameScreen
import com.example.ui.screens.games.WordSparkGameScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.profile.ProfileScreen
import com.example.ui.screens.tuition.AttendanceScreen
import com.example.ui.screens.tuition.DoubtsScreen
import com.example.ui.screens.tuition.HomeworkScreen
import com.example.ui.screens.tuition.StudyNotesScreen
import com.example.ui.screens.tuition.TuitionHubScreen
import com.example.ui.theme.JyotiSparksTheme
import com.example.ui.theme.SurfaceDark
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.JyotiSparksViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JyotiSparksTheme {
                JyotiSparksApp()
            }
        }
    }
}

@Composable
fun JyotiSparksApp(viewModel: JyotiSparksViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val profile by viewModel.studentProfile.collectAsStateWithLifecycle()
    val homeworkList by viewModel.allHomework.collectAsStateWithLifecycle()
    val batches by viewModel.allBatches.collectAsStateWithLifecycle()
    val notes by viewModel.allNotes.collectAsStateWithLifecycle()
    val attendance by viewModel.allAttendance.collectAsStateWithLifecycle()
    val gameScores by viewModel.allGameScores.collectAsStateWithLifecycle()
    val doubts by viewModel.allDoubts.collectAsStateWithLifecycle()
    val badges by viewModel.badges.collectAsStateWithLifecycle()
    val hasClaimedReview by viewModel.hasClaimedReviewReward.collectAsStateWithLifecycle()
    val selectedClass by viewModel.selectedClass.collectAsStateWithLifecycle()
    val selectedLanguage by viewModel.selectedLanguage.collectAsStateWithLifecycle()
    val hasOpenedDailyChest by viewModel.hasOpenedDailyChest.collectAsStateWithLifecycle()

    val brainPuzzleState by viewModel.brainPuzzleState.collectAsStateWithLifecycle()
    val mathGameState by viewModel.mathGameState.collectAsStateWithLifecycle()
    val wordGameState by viewModel.wordGameState.collectAsStateWithLifecycle()
    val scienceGameState by viewModel.scienceGameState.collectAsStateWithLifecycle()
    val memoryGameState by viewModel.memoryGameState.collectAsStateWithLifecycle()

    var showStartupSplash by remember { mutableStateOf(true) }
    var pendingGameLoaderTitle by remember { mutableStateOf<String?>(null) }

    val gameScreens = remember {
        setOf(
            AppScreen.BRAIN_PUZZLE,
            AppScreen.MATH_GAME,
            AppScreen.WORD_GAME,
            AppScreen.SCIENCE_GAME,
            AppScreen.MEMORY_GAME
        )
    }

    val navigateWithLoader: (AppScreen) -> Unit = { target ->
        if (target in gameScreens && currentScreen != target) {
            pendingGameLoaderTitle = when (target) {
                AppScreen.BRAIN_PUZZLE -> "Loading Brain Puzzle Quest…"
                AppScreen.MATH_GAME -> "Loading Math Sparks Blitz…"
                AppScreen.WORD_GAME -> "Loading Word Spark Challenge…"
                AppScreen.SCIENCE_GAME -> "Loading Science Lab Quiz…"
                AppScreen.MEMORY_GAME -> "Loading Memory Spark Match…"
                else -> "Loading game…"
            }
        }
        viewModel.navigateTo(target)
    }

    val mainTabs = remember {
        listOf(
            AppScreen.HOME,
            AppScreen.GAMES_HUB,
            AppScreen.TUITION_HUB,
            AppScreen.PROFILE
        )
    }

    val isFullScreenGame = currentScreen !in mainTabs
    val pendingCount = homeworkList.count { !it.isCompleted }

    val pagerState = rememberPagerState(
        initialPage = mainTabs.indexOf(currentScreen).coerceAtLeast(0),
        pageCount = { mainTabs.size }
    )

    // Sync bottom-nav or in-app navigation -> swipe pager smoothly
    LaunchedEffect(currentScreen) {
        val targetIndex = mainTabs.indexOf(currentScreen)
        if (targetIndex >= 0 && pagerState.currentPage != targetIndex) {
            pagerState.animateScrollToPage(targetIndex)
        }
    }

    // Sync user horizontal swipe -> ViewModel currentScreen & bottom-nav highlight
    LaunchedEffect(pagerState.settledPage, isFullScreenGame) {
        if (!isFullScreenGame) {
            val swipedScreen = mainTabs[pagerState.settledPage]
            if (currentScreen != swipedScreen) {
                viewModel.navigateTo(swipedScreen)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = SurfaceDark,
            topBar = {
                if (!isFullScreenGame) {
                    JyotiSparksTopBar(
                        profile = profile,
                        currentScreen = mainTabs[pagerState.currentPage],
                        onProfileClick = { viewModel.navigateTo(AppScreen.PROFILE) }
                    )
                }
            },
            bottomBar = {
                if (!isFullScreenGame) {
                    JyotiSparksBottomNav(
                        currentScreen = mainTabs[pagerState.currentPage],
                        onNavigate = { viewModel.navigateTo(it) },
                        pendingHomeworkCount = pendingCount
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (!isFullScreenGame) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxSize()
                            .fluidElasticOverscroll(),
                        beyondViewportPageCount = 1
                    ) { page ->
                        when (mainTabs[page]) {
                            AppScreen.HOME -> HomeScreen(
                                profile = profile,
                                batches = batches,
                                homeworkList = homeworkList,
                                selectedClass = selectedClass,
                                selectedLanguage = selectedLanguage,
                                hasOpenedDailyChest = hasOpenedDailyChest,
                                hasClaimedReviewReward = hasClaimedReview,
                                onSelectClass = { viewModel.selectClass(it) },
                                onSelectLanguage = { viewModel.selectLanguage(it) },
                                onOpenDailyChest = { viewModel.openDailyStarChest() },
                                onReviewClaimed = { viewModel.claimGoogleReviewReward() },
                                onNavigate = navigateWithLoader,
                                onCompleteHomework = { viewModel.completeHomework(it) },
                                onQuickSubmitQuery = { question, subject ->
                                    viewModel.askDoubtInstant(question, subject)
                                }
                            )
                            AppScreen.GAMES_HUB -> GamesHubScreen(
                                scores = gameScores,
                                onLaunchGame = navigateWithLoader
                            )
                            AppScreen.TUITION_HUB -> TuitionHubScreen(
                                batches = batches,
                                pendingHomeworkCount = pendingCount,
                                hasClaimedReviewReward = hasClaimedReview,
                                onReviewClaimed = { viewModel.claimGoogleReviewReward() },
                                onNavigate = navigateWithLoader,
                                onAddBatch = { name, subj, grade, timing, days, teacher ->
                                    viewModel.addTuitionBatch(name, subj, grade, timing, days, teacher)
                                }
                            )
                            AppScreen.PROFILE -> ProfileScreen(
                                profile = profile,
                                badges = badges,
                                hasClaimedReviewReward = hasClaimedReview,
                                onReviewClaimed = { viewModel.claimGoogleReviewReward() },
                                onUpdateProfile = { name, grade, avatar ->
                                    viewModel.updateProfile(name, grade, avatar)
                                }
                            )
                            else -> Unit
                        }
                    }
                } else {
                when (currentScreen) {
                    AppScreen.BRAIN_PUZZLE -> BrainPuzzleScreen(
                        state = brainPuzzleState,
                        onSelectTier = { viewModel.selectBrainPuzzleTier(it) },
                        onSelectPuzzle = { viewModel.selectBrainPuzzle(it) },
                        onSelectOption = { viewModel.selectBrainPuzzleOption(it) },
                        onSubmitAnswer = { viewModel.checkBrainPuzzleAnswer() },
                        onToggleHint = { viewModel.toggleBrainPuzzleHint() },
                        onDismissCelebration = { viewModel.dismissBrainCelebration() },
                        onExit = { viewModel.navigateTo(AppScreen.GAMES_HUB) }
                    )
                    AppScreen.MATH_GAME -> MathSparkGameScreen(
                        state = mathGameState,
                        onStartGame = { viewModel.startMathGame() },
                        onSubmitAnswer = { viewModel.submitMathAnswer(it) },
                        onExit = { viewModel.navigateTo(AppScreen.GAMES_HUB) }
                    )
                    AppScreen.WORD_GAME -> WordSparkGameScreen(
                        state = wordGameState,
                        onStartGame = { viewModel.startWordGame() },
                        onUpdateGuess = { viewModel.updateWordGuess(it) },
                        onSubmitGuess = { viewModel.submitWordGuess() },
                        onToggleHint = { viewModel.toggleWordHint() },
                        onSkipPuzzle = { viewModel.skipWordPuzzle() },
                        onExit = { viewModel.navigateTo(AppScreen.GAMES_HUB) }
                    )
                    AppScreen.SCIENCE_GAME -> ScienceLabGameScreen(
                        state = scienceGameState,
                        onStartGame = { viewModel.startScienceGame() },
                        onSelectOption = { viewModel.selectScienceOption(it) },
                        onCheckAnswer = { viewModel.checkScienceAnswer() },
                        onNextQuestion = { viewModel.nextScienceQuestion() },
                        onExit = { viewModel.navigateTo(AppScreen.GAMES_HUB) }
                    )
                    AppScreen.MEMORY_GAME -> MemorySparkGameScreen(
                        state = memoryGameState,
                        onStartGame = { viewModel.startMemoryGame() },
                        onFlipCard = { viewModel.flipMemoryCard(it) },
                        onExit = { viewModel.navigateTo(AppScreen.GAMES_HUB) }
                    )
                    AppScreen.HOMEWORK -> HomeworkScreen(
                        homeworkList = homeworkList,
                        onCompleteHomework = { viewModel.completeHomework(it) },
                        onAddHomework = { title, subj, desc, dueDate, reward ->
                            viewModel.addHomework(title, subj, desc, dueDate, reward)
                        },
                        onDeleteHomework = { viewModel.deleteHomework(it) },
                        onExit = { viewModel.navigateTo(AppScreen.TUITION_HUB) }
                    )
                    AppScreen.STUDY_NOTES -> StudyNotesScreen(
                        notes = notes,
                        onToggleBookmark = { viewModel.toggleBookmarkNote(it) },
                        onAddNote = { title, subj, cat, content, points ->
                            viewModel.addStudyNote(title, subj, cat, content, points)
                        },
                        onDeleteNote = { viewModel.deleteStudyNote(it) },
                        onExit = { viewModel.navigateTo(AppScreen.TUITION_HUB) }
                    )
                    AppScreen.DOUBTS -> DoubtsScreen(
                        doubts = doubts,
                        onAskDoubt = { question, subject, topic ->
                            viewModel.askDoubt(question, subject, topic)
                        },
                        onAskDoubtInstant = { question, subject, topic ->
                            viewModel.askDoubtInstant(question, subject, topic)
                        },
                        onReviewClaimed = { viewModel.claimGoogleReviewReward() },
                        hasClaimedReviewReward = hasClaimedReview,
                        onExit = { viewModel.navigateTo(AppScreen.TUITION_HUB) }
                    )
                    AppScreen.ATTENDANCE -> AttendanceScreen(
                        records = attendance,
                        onLogAttendance = { batch, status, topic, remarks ->
                            viewModel.logAttendance(batch, status, topic, remarks)
                        },
                        onExit = { viewModel.navigateTo(AppScreen.TUITION_HUB) }
                    )
                    else -> Unit
                }
            }
        }
        }

        // Official Jyoti Tuition Academy logo overlay when launching a game
        AnimatedVisibility(
            visible = pendingGameLoaderTitle != null,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            pendingGameLoaderTitle?.let { title ->
                JyotiSplashScreen(
                    subtitle = title,
                    durationMillis = 900L,
                    onFinished = { pendingGameLoaderTitle = null }
                )
            }
        }

        // Official Jyoti Tuition Academy logo startup splash
        AnimatedVisibility(
            visible = showStartupSplash,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            JyotiSplashScreen(
                subtitle = "Brighter Learning, Better Tomorrow",
                durationMillis = 1900L,
                onFinished = { showStartupSplash = false }
            )
        }
    }
}
