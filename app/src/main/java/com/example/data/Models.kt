package com.example.data

enum class AppTab(val route: String, val labelHi: String, val testTag: String) {
    HOME("home", "होम", "nav_home"),
    SUBJECTS("subjects", "विषय", "nav_subjects"),
    QUIZ("quiz", "क्विज़", "nav_quiz"),
    NOTICES("notices", "सूचना", "nav_notices"),
    PROFILE("profile", "प्रोफ़ाइल", "nav_profile")
}

data class StudentPreferences(
    val stateScope: String = "All India",
    val studentClass: String = "कक्षा 10",
    val medium: String = "हिंदी",
    val hasCompletedOnboarding: Boolean = false,
    val studentName: String = "अमित कुमार (Amit Kumar)",
    val studentId: String = "NTAI-2027-4589",
    val points: Int = 350,
    val streakDays: Int = 12,
    val completedClasses: Int = 18,
    val testsTaken: Int = 24,
    val averageScore: Int = 88,
    val notificationsEnabled: Boolean = true,
    val reminders: Set<String> = emptySet(),
    val bookmarkedVideos: Set<String> = setOf("vid_phy_01"),
    val downloadedNotes: Set<String> = setOf("note_phy_01", "note_math_01"),
    val registeredEvents: Set<String> = emptySet()
)

data class LiveClassSession(
    val id: String,
    val title: String,
    val classLabel: String,
    val subjectLabel: String,
    val teacher: String,
    val viewerCount: String,
    val youtubeVideoId: String,
    val description: String,
    val stateTag: String,
    val durationText: String
)

data class ScheduleClassItem(
    val id: String,
    val classLabel: String,
    val title: String,
    val subtitle: String,
    val isLiveUpcoming: Boolean,
    val timeText: String,
    val teacher: String,
    val categoryTags: Set<String>,
    val youtubeVideoId: String,
    val noteTitle: String
)

data class ChapterItem(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val videoDuration: String,
    val isCompleted: Boolean,
    val youtubeVideoId: String,
    val notePdfTitle: String,
    val noteId: String
)

data class SubjectItem(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val subtitle: String,
    val progressPercent: Int,
    val completedLectures: Int,
    val totalLectures: Int,
    val videosCount: Int,
    val notesCount: Int,
    val testsCount: Int,
    val accentType: String,
    val filterTag: String,
    val chapters: List<ChapterItem>
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class QuizPack(
    val id: String,
    val title: String,
    val subtitle: String,
    val subjectTag: String,
    val classLabel: String,
    val durationMinutes: Int,
    val totalMarks: Int,
    val participantsText: String,
    val isFeatured: Boolean = false,
    val questions: List<QuizQuestion>
)

data class LeaderboardEntry(
    val rank: Int,
    val name: String,
    val state: String,
    val score: Int,
    val maxScore: Int
)

enum class NoticeCategory(val label: String) {
    ALL("सभी सूचनाएं"),
    EXAM("परीक्षा अपडेट"),
    TIMETABLE("क्लास टाइम-टेबल"),
    MATERIAL("नया स्टडी मटेरियल"),
    HOLIDAY("अवकाश/छुट्टी")
}

data class NoticeItem(
    val id: String,
    val category: NoticeCategory,
    val badgeText: String,
    val badgeColorType: String, // red, blue, amber, green
    val title: String,
    val description: String,
    val metaTag: String,
    val dateText: String,
    val actionType: String, // reminder, download, register, open_notes
    val actionLabel: String
)

data class DoubtMessage(
    val id: String,
    val subject: String,
    val question: String,
    val reply: String,
    val timeText: String
)

sealed interface ActiveModal {
    data object None : ActiveModal
    data object ClassStateSelector : ActiveModal
    data class VideoPlayer(
        val id: String,
        val title: String,
        val teacher: String,
        val classSubject: String,
        val youtubeVideoId: String,
        val isLive: Boolean,
        val viewerCount: String
    ) : ActiveModal
    data object NotesHub : ActiveModal
    data object Timetable : ActiveModal
    data object Doubts : ActiveModal
    data object Notifications : ActiveModal
    data object DownloadedNotes : ActiveModal
    data object SavedVideos : ActiveModal
    data object PerformanceBadges : ActiveModal
    data object HelpSupport : ActiveModal
    data class NoticePdfPreview(val title: String, val content: String) : ActiveModal
}
