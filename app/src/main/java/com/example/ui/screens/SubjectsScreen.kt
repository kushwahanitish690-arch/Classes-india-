package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ActiveModal
import com.example.data.ChapterItem
import com.example.data.MockCurriculumRepository
import com.example.data.StudentPreferences
import com.example.data.SubjectItem
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.DoubtPurple
import com.example.ui.theme.DoubtPurpleContainer
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueContainer
import com.example.ui.theme.NavyContainer
import com.example.ui.theme.NavyDark
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.OrangeCta
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.ShortcutOrangeContainer
import com.example.ui.theme.ShortcutOrangeIcon
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SubjectsScreen(
    preferences: StudentPreferences,
    selectedFilter: String,
    isSearchOpen: Boolean,
    searchQuery: String,
    openedSubject: SubjectItem?,
    onBackToHome: () -> Unit,
    onSelectFilter: (String) -> Unit,
    onToggleSearch: () -> Unit,
    onUpdateSearch: (String) -> Unit,
    onOpenClassSelector: () -> Unit,
    onOpenSubject: (SubjectItem?) -> Unit,
    onPlayVideo: (ActiveModal.VideoPlayer) -> Unit,
    onToggleDownloadNote: (noteId: String, title: String) -> Unit
) {
    if (openedSubject != null) {
        BackHandler { onOpenSubject(null) }
        ChapterListView(
            subject = openedSubject,
            studentClass = preferences.studentClass,
            downloadedNotes = preferences.downloadedNotes,
            onBack = { onOpenSubject(null) },
            onPlayChapter = { chapter ->
                onPlayVideo(
                    ActiveModal.VideoPlayer(
                        id = chapter.id,
                        title = "${openedSubject.nameHi}: ${chapter.title}",
                        teacher = "शिक्षक: नीतीश सर",
                        classSubject = "${preferences.studentClass} • अध्याय ${chapter.number}",
                        youtubeVideoId = chapter.youtubeVideoId,
                        isLive = false,
                        viewerCount = chapter.videoDuration
                    )
                )
            },
            onToggleDownloadNote = onToggleDownloadNote
        )
        return
    }

    val filteredSubjects = remember(selectedFilter, searchQuery) {
        MockCurriculumRepository.subjects.filter { subject ->
            val matchChip = selectedFilter == "सभी विषय" || subject.filterTag == selectedFilter
            val matchQuery = searchQuery.isBlank() ||
                subject.nameHi.contains(searchQuery, ignoreCase = true) ||
                subject.nameEn.contains(searchQuery, ignoreCase = true) ||
                subject.chapters.any { it.title.contains(searchQuery, ignoreCase = true) }
            matchChip && matchQuery
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        SubScreenTopBar(
            title = stringResource(R.string.app_name),
            subtitle = "${preferences.studentClass} • विषय (Subjects)",
            showBackButton = true,
            onBackClick = onBackToHome,
            trailingContent = {
                IconButton(
                    onClick = onToggleSearch,
                    modifier = Modifier.testTag("subjects_search_button")
                ) {
                    Icon(
                        imageVector = if (isSearchOpen) Icons.Filled.Close else Icons.Filled.Search,
                        contentDescription = stringResource(R.string.cd_search),
                        tint = SurfaceWhite
                    )
                }
                Surface(
                    onClick = onOpenClassSelector,
                    shape = RoundedCornerShape(50),
                    color = NavyDark,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .testTag("subjects_class_dropdown")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = preferences.studentClass,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = SurfaceWhite
                        )
                        Icon(
                            imageVector = Icons.Filled.ExpandMore,
                            contentDescription = "कक्षा चुनें",
                            tint = OrangeCta,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        )

        AnimatedVisibility(visible = isSearchOpen) {
            Surface(color = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onUpdateSearch,
                    placeholder = { Text("विषय या अध्याय खोजें...") },
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("subjects_search_input"),
                    shape = RoundedCornerShape(14.dp)
                )
            }
        }

        // Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceWhite)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MockCurriculumRepository.subjectFilterChips.forEach { chip ->
                val selected = chip == selectedFilter
                FilterChip(
                    selected = selected,
                    onClick = { onSelectFilter(chip) },
                    label = {
                        Text(
                            text = chip,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NavyPrimary,
                        selectedLabelColor = SurfaceWhite,
                        containerColor = SurfaceCanvas
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = OutlineBorder
                    )
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (filteredSubjects.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = SurfaceWhite
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Filled.MenuBook, contentDescription = null, tint = TextMuted, modifier = Modifier.size(36.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("कोई विषय नहीं मिला", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                            Text("कृपया दूसरा शब्द खोजें या 'सभी विषय' चुनें।", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                }
            } else {
                items(filteredSubjects, key = { it.id }) { subject ->
                    SubjectProgressCard(
                        subject = subject,
                        onStartLearning = { onOpenSubject(subject) }
                    )
                }
            }
        }
    }
}

@Composable
private fun SubjectProgressCard(
    subject: SubjectItem,
    onStartLearning: () -> Unit
) {
    val (bg, fg, icon) = subjectVisuals(subject.accentType)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("subject_card_${subject.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, OutlineBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(15.dp))
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = subject.nameHi,
                        tint = fg,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${subject.nameHi} (${subject.nameEn})",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = NavyPrimary
                    )
                    Text(
                        text = subject.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (subject.progressPercent > 0) bg else SurfaceCanvas
                ) {
                    Text(
                        text = "${subject.progressPercent}%",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (subject.progressPercent > 0) fg else TextMuted
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                LinearProgressIndicator(
                    progress = { subject.progressPercent / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = if (subject.progressPercent > 0) fg else NavyPrimary,
                    trackColor = SurfaceCanvas
                )
                Text(
                    text = "${subject.progressPercent}% पूरा हुआ • ${subject.completedLectures}/${subject.totalLectures} लेक्चर्स",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${subject.videosCount} वीडियो • ${subject.notesCount} नोट्स • ${subject.testsCount} टेस्ट",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = TextPrimary
                )
            }

            Button(
                onClick = onStartLearning,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("start_learning_${subject.id}"),
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
            ) {
                Text(
                    text = "पढ़ना शुरू करें (Start Learning)",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = SurfaceWhite
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun ChapterListView(
    subject: SubjectItem,
    studentClass: String,
    downloadedNotes: Set<String>,
    onBack: () -> Unit,
    onPlayChapter: (ChapterItem) -> Unit,
    onToggleDownloadNote: (noteId: String, title: String) -> Unit
) {
    val (bg, fg, _) = subjectVisuals(subject.accentType)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        SubScreenTopBar(
            title = "${subject.nameHi} (${subject.nameEn})",
            subtitle = "$studentClass • ${subject.chapters.size} अध्याय व PDF नोट्स",
            showBackButton = true,
            onBackClick = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = bg
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "प्रगति: ${subject.progressPercent}% पूरा (${subject.completedLectures}/${subject.totalLectures} लेक्चर)",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = fg
                        )
                        Text(
                            text = "किसी भी अध्याय के वीडियो लेक्चर को चलाएं या मुफ़्त PDF नोट्स डाउनलोड करें।",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextPrimary
                        )
                    }
                }
            }

            items(subject.chapters, key = { it.id }) { chapter ->
                val isDownloaded = chapter.noteId in downloadedNotes
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(if (chapter.isCompleted) SuccessGreenContainer else NavyContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                if (chapter.isCompleted) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = "पूरा हुआ", tint = SuccessGreen, modifier = Modifier.size(20.dp))
                                } else {
                                    Text(
                                        text = "${chapter.number}",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = NavyPrimary
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(chapter.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                                Text("${chapter.subtitle} • ${chapter.videoDuration}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onPlayChapter(chapter) },
                                modifier = Modifier.weight(1f).height(48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("वीडियो देखें", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                            }
                            OutlinedButton(
                                onClick = { onToggleDownloadNote(chapter.noteId, chapter.notePdfTitle) },
                                modifier = Modifier.weight(1f).height(48.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(
                                    imageVector = if (isDownloaded) Icons.Filled.DownloadDone else Icons.Filled.PictureAsPdf,
                                    contentDescription = null,
                                    tint = if (isDownloaded) SuccessGreen else InfoBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isDownloaded) "सेव है" else "PDF नोट्स",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (isDownloaded) SuccessGreen else NavyPrimary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun subjectVisuals(accentType: String): Triple<Color, Color, ImageVector> = when (accentType) {
    "blue" -> Triple(InfoBlueContainer, InfoBlue, Icons.Filled.Science)
    "orange" -> Triple(ShortcutOrangeContainer, ShortcutOrangeIcon, Icons.Filled.Calculate)
    "green" -> Triple(SuccessGreenContainer, SuccessGreen, Icons.Filled.Public)
    "purple" -> Triple(DoubtPurpleContainer, DoubtPurple, Icons.Filled.Translate)
    else -> Triple(NavyContainer, NavyPrimary, Icons.Filled.Book)
}
