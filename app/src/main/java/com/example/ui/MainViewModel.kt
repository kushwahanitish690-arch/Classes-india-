package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ActiveModal
import com.example.data.AppTab
import com.example.data.DoubtMessage
import com.example.data.MockCurriculumRepository
import com.example.data.NoticeCategory
import com.example.data.PreferencesRepository
import com.example.data.QuizPack
import com.example.data.StudentPreferences
import com.example.data.SubjectItem
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizSessionState(
    val quiz: QuizPack,
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val correctCount: Int = 0,
    val secondsRemaining: Int = quiz.durationMinutes * 60,
    val isFinished: Boolean = false
)

data class MainUiState(
    val isLoaded: Boolean = false,
    val preferences: StudentPreferences = StudentPreferences(),
    val currentTab: AppTab = AppTab.HOME,
    val selectedHomeFilter: String = MockCurriculumRepository.homeFilterChips.first(),
    val selectedSubjectFilter: String = MockCurriculumRepository.subjectFilterChips.first(),
    val subjectSearchQuery: String = "",
    val isSubjectSearchOpen: Boolean = false,
    val openedSubject: SubjectItem? = null,
    val selectedNoticeCategory: NoticeCategory = NoticeCategory.ALL,
    val activeModal: ActiveModal = ActiveModal.None,
    val activeQuizSession: QuizSessionState? = null,
    val doubts: List<DoubtMessage> = MockCurriculumRepository.initialDoubts,
    val toastMessage: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application)
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            prefsRepo.preferencesFlow.collect { prefs ->
                _uiState.update { it.copy(isLoaded = true, preferences = prefs) }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update {
            it.copy(
                currentTab = tab,
                openedSubject = if (tab != AppTab.SUBJECTS) null else it.openedSubject
            )
        }
    }

    fun saveSelection(stateScope: String, studentClass: String, medium: String, finishOnboarding: Boolean) {
        viewModelScope.launch {
            prefsRepo.saveSelection(stateScope, studentClass, medium, finishOnboarding)
            _uiState.update {
                it.copy(
                    activeModal = ActiveModal.None,
                    toastMessage = "$studentClass • $stateScope • $medium सेव हो गया!"
                )
            }
        }
    }

    fun setHomeFilter(filter: String) {
        _uiState.update { it.copy(selectedHomeFilter = filter) }
    }

    fun setSubjectFilter(filter: String) {
        _uiState.update { it.copy(selectedSubjectFilter = filter) }
    }

    fun toggleSubjectSearch() {
        _uiState.update {
            val next = !it.isSubjectSearchOpen
            it.copy(isSubjectSearchOpen = next, subjectSearchQuery = if (!next) "" else it.subjectSearchQuery)
        }
    }

    fun updateSubjectSearch(query: String) {
        _uiState.update { it.copy(subjectSearchQuery = query) }
    }

    fun openSubject(subject: SubjectItem?) {
        _uiState.update { it.copy(openedSubject = subject) }
    }

    fun setNoticeCategory(category: NoticeCategory) {
        _uiState.update { it.copy(selectedNoticeCategory = category) }
    }

    fun openModal(modal: ActiveModal) {
        _uiState.update { it.copy(activeModal = modal) }
    }

    fun closeModal() {
        _uiState.update { it.copy(activeModal = ActiveModal.None) }
    }

    fun toggleReminder(id: String, label: String) {
        viewModelScope.launch {
            val wasSet = id in _uiState.value.preferences.reminders
            prefsRepo.toggleReminder(id)
            showToast(if (wasSet) "रिमाइंडर हटा दिया गया" else "रिमाइंडर सेट: $label")
        }
    }

    fun toggleBookmark(videoId: String) {
        viewModelScope.launch {
            val wasSaved = videoId in _uiState.value.preferences.bookmarkedVideos
            prefsRepo.toggleBookmark(videoId)
            showToast(if (wasSaved) "बुकमार्क से हटाया गया" else "वीडियो बुकमार्क में सेव हुआ!")
        }
    }

    fun toggleDownloadNote(noteId: String, title: String) {
        viewModelScope.launch {
            val wasDownloaded = noteId in _uiState.value.preferences.downloadedNotes
            prefsRepo.toggleDownload(noteId)
            showToast(if (wasDownloaded) "डाउनलोड सूची से हटाया गया" else "PDF सेव हुआ: $title")
        }
    }

    fun registerForEvent(eventId: String, title: String) {
        viewModelScope.launch {
            prefsRepo.markRegistered(eventId)
            showToast("सफल रजिस्ट्रेशन: $title")
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setNotificationsEnabled(enabled)
            showToast(if (enabled) "नोटिफिकेशन चालू किए गए" else "नोटिफिकेशन बंद किए गए")
        }
    }

    fun submitDoubt(subject: String, question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty()) return
        val newDoubt = DoubtMessage(
            id = "d_${System.currentTimeMillis()}",
            subject = subject,
            question = trimmed,
            reply = "नीतीश सर (टीम): आपका प्रश्न प्राप्त हुआ! इसे आज की शाम की डाउट क्लास में हल किया जाएगा। तब तक संबंधित अध्याय नोट्स पढ़ें।",
            timeText = "अभी-अभी"
        )
        _uiState.update {
            it.copy(
                doubts = listOf(newDoubt) + it.doubts,
                toastMessage = "आपका प्रश्न शिक्षकों को भेज दिया गया है!"
            )
        }
    }

    fun startQuiz(quiz: QuizPack) {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                activeQuizSession = QuizSessionState(
                    quiz = quiz,
                    secondsRemaining = quiz.durationMinutes * 60
                )
            )
        }
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                val session = _uiState.value.activeQuizSession ?: break
                if (session.isFinished) break
                val next = session.secondsRemaining - 1
                if (next <= 0) {
                    finishQuiz()
                    break
                } else {
                    _uiState.update {
                        it.copy(activeQuizSession = it.activeQuizSession?.copy(secondsRemaining = next))
                    }
                }
            }
        }
    }

    fun selectQuizOption(optionIndex: Int) {
        val session = _uiState.value.activeQuizSession ?: return
        if (session.isAnswerSubmitted || session.isFinished) return
        val isCorrect = session.quiz.questions[session.currentIndex].correctIndex == optionIndex
        _uiState.update {
            it.copy(
                activeQuizSession = session.copy(
                    selectedOptionIndex = optionIndex,
                    isAnswerSubmitted = true,
                    correctCount = session.correctCount + if (isCorrect) 1 else 0
                )
            )
        }
    }

    fun nextQuizQuestion() {
        val session = _uiState.value.activeQuizSession ?: return
        if (session.currentIndex + 1 >= session.quiz.questions.size) {
            finishQuiz()
        } else {
            _uiState.update {
                it.copy(
                    activeQuizSession = session.copy(
                        currentIndex = session.currentIndex + 1,
                        selectedOptionIndex = null,
                        isAnswerSubmitted = false
                    )
                )
            }
        }
    }

    private fun finishQuiz() {
        timerJob?.cancel()
        val session = _uiState.value.activeQuizSession ?: return
        if (session.isFinished) return
        val total = session.quiz.questions.size.coerceAtLeast(1)
        val percent = (session.correctCount * 100) / total
        val earnedPoints = session.correctCount * 15
        viewModelScope.launch {
            prefsRepo.recordQuizResult(earnedPoints, percent)
        }
        _uiState.update {
            it.copy(
                activeQuizSession = session.copy(isFinished = true),
                toastMessage = "बधाई! आपने +$earnedPoints स्टडी पॉइंट्स जीते!"
            )
        }
    }

    fun closeQuizSession() {
        timerJob?.cancel()
        _uiState.update { it.copy(activeQuizSession = null) }
    }

    fun logoutAndResetOnboarding() {
        viewModelScope.launch {
            prefsRepo.resetOnboarding()
            _uiState.update {
                it.copy(
                    currentTab = AppTab.HOME,
                    activeModal = ActiveModal.None,
                    toastMessage = "आप सफलतापूर्वक लॉगआउट हो गए हैं।"
                )
            }
        }
    }

    fun showToast(msg: String) {
        _uiState.update { it.copy(toastMessage = msg) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    override fun onCleared() {
        timerJob?.cancel()
        super.onCleared()
    }
}
