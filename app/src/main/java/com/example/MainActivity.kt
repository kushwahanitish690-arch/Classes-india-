package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ActiveModal
import com.example.data.AppTab
import com.example.ui.MainViewModel
import com.example.ui.components.AppModalHost
import com.example.ui.components.NitishBottomNavBar
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.NoticesScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SubjectsScreen
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NitishTeachingTheme
import com.example.ui.theme.OrangeCta
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceWhite

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(NavyPrimary.toArgb()),
            navigationBarStyle = SystemBarStyle.light(SurfaceWhite.toArgb(), SurfaceWhite.toArgb())
        )
        setContent {
            NitishTeachingTheme {
                NitishTeachingApp()
            }
        }
    }
}

@Composable
fun NitishTeachingApp(viewModel: MainViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.toastMessage) {
        val message = state.toastMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearToast()
        }
    }

    if (!state.isLoaded) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceCanvas),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = NavyPrimary)
        }
        return
    }

    if (!state.preferences.hasCompletedOnboarding) {
        OnboardingScreen(
            preferences = state.preferences,
            onContinue = { stateScope, studentClass, medium ->
                viewModel.saveSelection(stateScope, studentClass, medium, finishOnboarding = true)
            }
        )
        return
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = SurfaceCanvas,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = NavyPrimary,
                    contentColor = SurfaceWhite,
                    actionColor = OrangeCta
                )
            }
        },
        bottomBar = {
            if (state.activeQuizSession == null && state.openedSubject == null) {
                NitishBottomNavBar(
                    currentTab = state.currentTab,
                    onSelectTab = viewModel::selectTab
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            Crossfade(
                targetState = state.currentTab,
                animationSpec = tween(220),
                label = "tab_crossfade"
            ) { tab ->
                when (tab) {
                    AppTab.HOME -> HomeScreen(
                        preferences = state.preferences,
                        selectedFilter = state.selectedHomeFilter,
                        onSelectFilter = viewModel::setHomeFilter,
                        onOpenSelector = { viewModel.openModal(ActiveModal.ClassStateSelector) },
                        onOpenNotifications = { viewModel.openModal(ActiveModal.Notifications) },
                        onOpenProfile = { viewModel.selectTab(AppTab.PROFILE) },
                        onJoinLiveClass = { viewModel.openModal(it) },
                        onOpenNotes = { viewModel.openModal(ActiveModal.NotesHub) },
                        onOpenQuizTab = { viewModel.selectTab(AppTab.QUIZ) },
                        onOpenTimetable = { viewModel.openModal(ActiveModal.Timetable) },
                        onOpenDoubts = { viewModel.openModal(ActiveModal.Doubts) },
                        onToggleReminder = viewModel::toggleReminder
                    )

                    AppTab.SUBJECTS -> SubjectsScreen(
                        preferences = state.preferences,
                        selectedFilter = state.selectedSubjectFilter,
                        isSearchOpen = state.isSubjectSearchOpen,
                        searchQuery = state.subjectSearchQuery,
                        openedSubject = state.openedSubject,
                        onBackToHome = { viewModel.selectTab(AppTab.HOME) },
                        onSelectFilter = viewModel::setSubjectFilter,
                        onToggleSearch = viewModel::toggleSubjectSearch,
                        onUpdateSearch = viewModel::updateSubjectSearch,
                        onOpenClassSelector = { viewModel.openModal(ActiveModal.ClassStateSelector) },
                        onOpenSubject = viewModel::openSubject,
                        onPlayVideo = { viewModel.openModal(it) },
                        onToggleDownloadNote = viewModel::toggleDownloadNote
                    )

                    AppTab.QUIZ -> QuizScreen(
                        preferences = state.preferences,
                        activeQuizSession = state.activeQuizSession,
                        onOpenNotifications = { viewModel.openModal(ActiveModal.Notifications) },
                        onOpenBadges = { viewModel.openModal(ActiveModal.PerformanceBadges) },
                        onStartQuiz = viewModel::startQuiz,
                        onSelectOption = viewModel::selectQuizOption,
                        onNextQuestion = viewModel::nextQuizQuestion,
                        onCloseQuiz = viewModel::closeQuizSession
                    )

                    AppTab.NOTICES -> NoticesScreen(
                        preferences = state.preferences,
                        selectedCategory = state.selectedNoticeCategory,
                        onSelectCategory = viewModel::setNoticeCategory,
                        onOpenNotifications = { viewModel.openModal(ActiveModal.Notifications) },
                        onToggleReminder = viewModel::toggleReminder,
                        onRegisterEvent = viewModel::registerForEvent,
                        onOpenNoticePdf = { title, content ->
                            viewModel.openModal(ActiveModal.NoticePdfPreview(title, content))
                        },
                        onOpenNotesHub = { viewModel.openModal(ActiveModal.NotesHub) }
                    )

                    AppTab.PROFILE -> ProfileScreen(
                        preferences = state.preferences,
                        onChangeClassState = { viewModel.openModal(ActiveModal.ClassStateSelector) },
                        onOpenDownloads = { viewModel.openModal(ActiveModal.DownloadedNotes) },
                        onOpenSavedVideos = { viewModel.openModal(ActiveModal.SavedVideos) },
                        onOpenPerformance = { viewModel.openModal(ActiveModal.PerformanceBadges) },
                        onToggleNotifications = viewModel::setNotificationsEnabled,
                        onOpenHelpSupport = { viewModel.openModal(ActiveModal.HelpSupport) },
                        onLogout = viewModel::logoutAndResetOnboarding,
                        onShowToast = viewModel::showToast
                    )
                }
            }
        }

        AppModalHost(
            activeModal = state.activeModal,
            preferences = state.preferences,
            doubts = state.doubts,
            onDismiss = viewModel::closeModal,
            onSaveSelection = { stateScope, studentClass, medium ->
                viewModel.saveSelection(stateScope, studentClass, medium, finishOnboarding = true)
            },
            onToggleBookmark = viewModel::toggleBookmark,
            onToggleDownloadNote = viewModel::toggleDownloadNote,
            onSubmitDoubt = viewModel::submitDoubt,
            onOpenVideo = { viewModel.openModal(it) },
            onShowToast = viewModel::showToast
        )
    }
}
