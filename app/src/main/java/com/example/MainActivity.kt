package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.audio.FrenchSpeaker
import com.example.auth.GuestEligibility
import com.example.auth.GuestSessionManager
import com.example.auth.GuestTrialPolicy
import com.example.auth.signOut
import com.example.data.curriculum.RotationScheduler
import com.example.data.model.UiState
import com.example.data.model.UserProgress
import com.example.data.repository.LearningRepository
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NotebookScreen
import com.example.ui.screens.PlayHubScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizSessionScreen
import com.example.ui.theme.BonjourTheme
import com.example.ui.viewmodel.LearningViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.delay

object Routes {
    const val HOME = "home"
    const val PLAY = "play"
    const val LIBRARY = "library"
    const val NOTEBOOK = "notebook"
    const val PROFILE = "profile"
    const val FLASHCARDS = "flashcards/{unitId}"
    const val UNIT_QUIZ = "unit_quiz/{unitId}"

    fun flashcards(unitId: String) = "flashcards/$unitId"
    fun unitQuiz(unitId: String) = "unit_quiz/$unitId"
}

private data class TopDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TOP_DESTINATIONS = listOf(
    TopDestination(Routes.HOME, R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    TopDestination(Routes.PLAY, R.string.nav_play, Icons.Filled.SportsEsports, Icons.Outlined.SportsEsports, "nav_play"),
    TopDestination(Routes.LIBRARY, R.string.nav_library, Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "nav_library"),
    TopDestination(Routes.NOTEBOOK, R.string.nav_notebook, Icons.Filled.Book, Icons.Outlined.Book, "nav_notebook"),
    TopDestination(Routes.PROFILE, R.string.nav_profile, Icons.Filled.Person, Icons.Outlined.Person, "nav_profile")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BonjourTheme {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    val context = LocalContext.current
    val guestSessionManager = remember(context) { GuestSessionManager(context) }
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var isGuestActive by remember { mutableStateOf(guestSessionManager.isGuestSessionActive()) }
    var guestEligibility by remember { mutableStateOf(guestSessionManager.getEligibility()) }
    var guestRemainingLabel by remember {
        mutableStateOf(GuestTrialPolicy.formatRemainingTimeAr(guestSessionManager.remainingTrialMs()))
    }

    fun refreshGuestState() {
        val now = System.currentTimeMillis()
        guestEligibility = guestSessionManager.getEligibility(now)
        isGuestActive = currentUser == null && guestSessionManager.isGuestSessionActive(now)
        guestRemainingLabel = GuestTrialPolicy.formatRemainingTimeAr(guestSessionManager.remainingTrialMs(now))
    }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val user = auth.currentUser
            currentUser = user
            if (user != null) {
                guestSessionManager.markSignedInWithGoogle()
            }
            refreshGuestState()
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                refreshGuestState()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(isGuestActive, currentUser) {
        while (currentUser == null && isGuestActive) {
            val remaining = guestSessionManager.remainingTrialMs(System.currentTimeMillis())
            if (remaining <= 0L) {
                guestSessionManager.pauseGuestSession()
                refreshGuestState()
                break
            }
            guestRemainingLabel = GuestTrialPolicy.formatRemainingTimeAr(remaining)
            delay(remaining.coerceAtMost(30_000L))
        }
    }

    val user = currentUser
    when {
        user != null -> {
            key("google_${user.uid}") {
                AuthenticatedFrenchApp(
                    currentUserId = user.uid,
                    userEmail = user.email,
                    isGuestMode = false,
                    guestRemainingLabel = "",
                    guestSessionManager = guestSessionManager,
                    onRequestSignIn = {}
                )
            }
        }
        isGuestActive && guestEligibility == GuestEligibility.ACTIVE_TRIAL -> {
            key("guest_trial") {
                AuthenticatedFrenchApp(
                    currentUserId = GuestTrialPolicy.GUEST_USER_ID,
                    userEmail = null,
                    isGuestMode = true,
                    guestRemainingLabel = guestRemainingLabel,
                    guestSessionManager = guestSessionManager,
                    onRequestSignIn = {
                        guestSessionManager.pauseGuestSession()
                        refreshGuestState()
                    }
                )
            }
        }
        else -> {
            AuthScreen(
                guestEligibility = guestEligibility,
                onAuthSuccess = {
                    currentUser = Firebase.auth.currentUser
                    if (currentUser != null) {
                        guestSessionManager.markSignedInWithGoogle()
                    }
                    refreshGuestState()
                },
                onContinueAsGuest = {
                    guestSessionManager.startOrResumeGuestTrial()
                    refreshGuestState()
                }
            )
        }
    }
}

@Composable
private fun AuthenticatedFrenchApp(
    currentUserId: String,
    userEmail: String?,
    isGuestMode: Boolean,
    guestRemainingLabel: String,
    guestSessionManager: GuestSessionManager,
    onRequestSignIn: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val speaker = remember(context) { FrenchSpeaker(context) }
    DisposableEffect(speaker) {
        onDispose { speaker.shutdown() }
    }
    val frenchVoiceAvailable by speaker.frenchVoiceAvailable.collectAsStateWithLifecycle()

    val viewModel: LearningViewModel = viewModel(
        key = "${currentUserId}_$isGuestMode",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                if (isGuestMode) {
                    LearningViewModel(
                        repository = null,
                        guestSessionManager = guestSessionManager,
                        currentUserId = currentUserId,
                        isGuestMode = true
                    )
                } else {
                    val databaseId = app.getString(R.string.firestore_database_id)
                    val db = FirebaseFirestore.getInstance(databaseId)
                    LearningViewModel(
                        repository = LearningRepository(db),
                        guestSessionManager = guestSessionManager,
                        currentUserId = currentUserId,
                        isGuestMode = false
                    )
                }
            }
        }
    )

    val progressState by viewModel.progressState.collectAsStateWithLifecycle()
    val customWordsState by viewModel.customWordsState.collectAsStateWithLifecycle()
    val feedbackMessage by viewModel.feedbackMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    var rotationCycle by remember { mutableStateOf(RotationScheduler.currentCycleIndex()) }
    var rotationRemainingLabel by remember {
        mutableStateOf(
            RotationScheduler.formatRemainingRotationAr(
                RotationScheduler.remainingUntilNextRotationMs()
            )
        )
    }

    LaunchedEffect(Unit) {
        while (true) {
            val now = System.currentTimeMillis()
            rotationCycle = RotationScheduler.currentCycleIndex(now)
            val remaining = RotationScheduler.remainingUntilNextRotationMs(now)
            rotationRemainingLabel = RotationScheduler.formatRemainingRotationAr(remaining)
            delay(remaining.coerceAtMost(30_000L))
        }
    }

    LaunchedEffect(feedbackMessage) {
        val msg = feedbackMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearFeedback()
        }
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showTopLevelBar = currentRoute in TOP_DESTINATIONS.map { it.route }

    val navigateTopLevel: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelBar && !useNavRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        TOP_DESTINATIONS.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag)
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
                if (showTopLevelBar && useNavRail) {
                    NavigationRail(
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        Spacer(modifier = Modifier.height(12.dp))
                        TOP_DESTINATIONS.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                when (val state = progressState) {
                    is UiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CircularProgressIndicator()
                                Text(
                                    text = "جاري تحضير دروسك الفرنسية...",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }

                    is UiState.Error -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    is UiState.Success -> {
                        val progress: UserProgress = state.data
                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME,
                            modifier = Modifier.weight(1f)
                        ) {
                            composable(Routes.HOME) {
                                HomeScreen(
                                    progress = progress,
                                    todayKey = viewModel.todayKey,
                                    rotationCycle = rotationCycle,
                                    rotationRemainingLabel = rotationRemainingLabel,
                                    isGuestMode = isGuestMode,
                                    guestRemainingLabel = guestRemainingLabel,
                                    onRequestSignIn = onRequestSignIn,
                                    onOpenFlashcards = { unitId ->
                                        navController.navigate(Routes.flashcards(unitId))
                                    },
                                    onOpenUnitQuiz = { unitId ->
                                        navController.navigate(Routes.unitQuiz(unitId))
                                    },
                                    onOpenPlayHub = { navigateTopLevel(Routes.PLAY) },
                                    onOpenLibrary = { navigateTopLevel(Routes.LIBRARY) },
                                    onClaimDailyChallenge = { challengeId ->
                                        viewModel.claimDailyChallenge(challengeId)
                                    },
                                    onSpeak = { text, slow -> speaker.speak(text, slow) }
                                )
                            }

                            composable(Routes.PLAY) {
                                PlayHubScreen(
                                    frenchVoiceAvailable = frenchVoiceAvailable,
                                    rotationCycle = rotationCycle,
                                    rotationRemainingLabel = rotationRemainingLabel,
                                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                                    onRecordWin = { xp, unitId ->
                                        viewModel.recordQuizOrGameWin(xp, unitId)
                                    }
                                )
                            }

                            composable(Routes.LIBRARY) {
                                LibraryScreen(
                                    progress = progress,
                                    rotationCycle = rotationCycle,
                                    rotationRemainingLabel = rotationRemainingLabel,
                                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                                    onStoryCompleted = { storyId ->
                                        viewModel.recordStoryDone(storyId)
                                    }
                                )
                            }

                            composable(Routes.NOTEBOOK) {
                                NotebookScreen(
                                    progress = progress,
                                    rotationCycle = rotationCycle,
                                    rotationRemainingLabel = rotationRemainingLabel,
                                    customWordsState = customWordsState,
                                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                                    onToggleFavorite = { wordId -> viewModel.toggleFavoriteWord(wordId) },
                                    onAddCustomWord = { fr, ar, ph, note ->
                                        viewModel.addCustomWord(fr, ar, ph, note)
                                    },
                                    onToggleCustomMastered = { cw ->
                                        viewModel.toggleCustomWordMastered(cw)
                                    },
                                    onDeleteCustomWord = { id ->
                                        viewModel.deleteCustomWord(id)
                                    }
                                )
                            }

                            composable(Routes.PROFILE) {
                                ProfileScreen(
                                    progress = progress,
                                    userEmail = userEmail,
                                    isGuestMode = isGuestMode,
                                    guestRemainingLabel = guestRemainingLabel,
                                    onRequestSignIn = onRequestSignIn,
                                    onUpdateDailyGoal = { goal -> viewModel.updateDailyGoal(goal) },
                                    onSignOut = {
                                        signOut(
                                            credentialManager = credentialManager,
                                            scope = scope
                                        )
                                    }
                                )
                            }

                            composable(
                                route = Routes.FLASHCARDS,
                                arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val unitId = backStackEntry.arguments?.getString("unitId") ?: "greetings"
                                FlashcardsScreen(
                                    unitId = unitId,
                                    rotationCycle = rotationCycle,
                                    progress = progress,
                                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                                    onMarkMastered = { wordId, uId ->
                                        viewModel.markWordMastered(wordId, uId)
                                    },
                                    onUnitCompleted = { uId ->
                                        viewModel.recordShortLessonDone(uId)
                                    },
                                    onToggleFavorite = { wordId ->
                                        viewModel.toggleFavoriteWord(wordId)
                                    },
                                    onStartQuiz = { uId ->
                                        navController.navigate(Routes.unitQuiz(uId)) {
                                            popUpTo(Routes.HOME)
                                        }
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(
                                route = Routes.UNIT_QUIZ,
                                arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val unitId = backStackEntry.arguments?.getString("unitId") ?: "greetings"
                                QuizSessionScreen(
                                    unitId = unitId,
                                    isListeningMode = false,
                                    frenchVoiceAvailable = frenchVoiceAvailable,
                                    rotationCycle = rotationCycle,
                                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                                    onComplete = { xp -> viewModel.recordQuizOrGameWin(xp, unitId) },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
