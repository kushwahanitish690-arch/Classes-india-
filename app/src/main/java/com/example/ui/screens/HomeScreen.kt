package com.example.ui.screens

import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ActiveModal
import com.example.data.MockCurriculumRepository
import com.example.data.ScheduleClassItem
import com.example.data.StudentPreferences
import com.example.ui.components.BellActionButton
import com.example.ui.components.LocalAsyncImage
import com.example.ui.components.PulsingLiveDot
import com.example.ui.theme.DoubtPurple
import com.example.ui.theme.DoubtPurpleContainer
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueContainer
import com.example.ui.theme.LiveRed
import com.example.ui.theme.NavyContainer
import com.example.ui.theme.NavyDark
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.OrangeCta
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.SaffronAccent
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
fun HomeScreen(
    preferences: StudentPreferences,
    selectedFilter: String,
    onSelectFilter: (String) -> Unit,
    onOpenSelector: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    onJoinLiveClass: (ActiveModal.VideoPlayer) -> Unit,
    onOpenNotes: () -> Unit,
    onOpenQuizTab: () -> Unit,
    onOpenTimetable: () -> Unit,
    onOpenDoubts: () -> Unit,
    onToggleReminder: (id: String, title: String) -> Unit
) {
    val liveClass = MockCurriculumRepository.featuredLiveClass
    val filteredSchedule = remember(selectedFilter) {
        if (selectedFilter == "सभी क्लासेस (All India)") {
            MockCurriculumRepository.todaySchedule
        } else {
            val matched = MockCurriculumRepository.todaySchedule.filter { item ->
                item.categoryTags.any { it.contains(selectedFilter) || selectedFilter.contains(it) } ||
                    item.classLabel.contains(selectedFilter) ||
                    item.title.contains(selectedFilter)
            }
            matched.ifEmpty { MockCurriculumRepository.todaySchedule }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        // Navy Top App Bar with logo, tagline, selector badge, bell & profile avatar
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = NavyPrimary,
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LocalAsyncImage(
                        resId = R.drawable.img_app_icon_fg,
                        contentDescription = stringResource(R.string.cd_app_logo),
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(11.dp))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = SurfaceWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.app_tagline),
                            style = MaterialTheme.typography.labelSmall,
                            color = SaffronAccent,
                            maxLines = 1
                        )
                    }
                    BellActionButton(onClick = onOpenNotifications)
                    IconButton(
                        onClick = onOpenProfile,
                        modifier = Modifier.testTag("home_profile_icon_button")
                    ) {
                        LocalAsyncImage(
                            resId = R.drawable.img_student_avatar,
                            contentDescription = stringResource(R.string.cd_profile),
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                        )
                    }
                }

                // Current Class / State / Medium Selector Badge
                Surface(
                    onClick = onOpenSelector,
                    shape = RoundedCornerShape(50),
                    color = NavyDark,
                    border = BorderStroke(1.dp, SurfaceWhite.copy(alpha = 0.22f)),
                    modifier = Modifier.testTag("home_selection_badge")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${preferences.studentClass} • ${preferences.stateScope} • ${preferences.medium}",
                            style = MaterialTheme.typography.labelMedium,
                            color = SurfaceWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.ExpandMore,
                            contentDescription = "कक्षा बदलें",
                            tint = SaffronAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .animateContentSize(),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Horizontal Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SurfaceWhite)
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MockCurriculumRepository.homeFilterChips.forEach { chip ->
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
                                containerColor = SurfaceCanvas,
                                labelColor = TextPrimary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = OutlineBorder
                            ),
                            modifier = Modifier.testTag("home_chip_$chip")
                        )
                    }
                }
            }

            // Hero Live Class Card
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        PulsingLiveDot(dotColor = LiveRed)
                        Text(
                            text = "LIVE CLASS NOW • अभी लाइव चल रही है",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = LiveRed
                        )
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("hero_live_class_card"),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        border = BorderStroke(1.dp, OutlineBorder)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(16f / 9f)
                                    .clickable {
                                        onJoinLiveClass(
                                            ActiveModal.VideoPlayer(
                                                id = liveClass.id,
                                                title = liveClass.title,
                                                teacher = liveClass.teacher,
                                                classSubject = liveClass.classLabel,
                                                youtubeVideoId = liveClass.youtubeVideoId,
                                                isLive = true,
                                                viewerCount = liveClass.viewerCount
                                            )
                                        )
                                    }
                            ) {
                                LocalAsyncImage(
                                    resId = R.drawable.img_hero_live_physics,
                                    contentDescription = stringResource(R.string.cd_live_class_thumb),
                                    modifier = Modifier.fillMaxSize()
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Transparent,
                                                    NavyDark.copy(alpha = 0.72f)
                                                )
                                            )
                                        )
                                )
                                // Top-left LIVE Badge
                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(12.dp),
                                    shape = RoundedCornerShape(50),
                                    color = LiveRed
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        PulsingLiveDot(dotColor = SurfaceWhite)
                                        Text(
                                            text = "LIVE",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = SurfaceWhite
                                        )
                                    }
                                }
                                // Top-right viewer count
                                Surface(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(12.dp),
                                    shape = RoundedCornerShape(50),
                                    color = NavyDark.copy(alpha = 0.8f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Groups,
                                            contentDescription = null,
                                            tint = SaffronAccent,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = liveClass.viewerCount,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SurfaceWhite
                                        )
                                    }
                                }
                                // Bottom class label on image
                                Text(
                                    text = liveClass.classLabel,
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(12.dp),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SaffronAccent
                                )
                            }

                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = liveClass.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = NavyPrimary
                                )
                                Text(
                                    text = "${liveClass.teacher} • ${liveClass.description}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Button(
                                    onClick = {
                                        onJoinLiveClass(
                                            ActiveModal.VideoPlayer(
                                                id = liveClass.id,
                                                title = liveClass.title,
                                                teacher = liveClass.teacher,
                                                classSubject = liveClass.classLabel,
                                                youtubeVideoId = liveClass.youtubeVideoId,
                                                isLive = true,
                                                viewerCount = liveClass.viewerCount
                                            )
                                        )
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("join_live_cta_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        tint = SurfaceWhite
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "अभी मुफ़्त जुड़ें (Join Free Live)",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = SurfaceWhite
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Shortcuts 2x2 Grid of Pastel Cards
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "त्वरित शॉर्टकट (Quick Access)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = NavyPrimary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ShortcutCard(
                            title = "फ्री नोट्स & PDF",
                            subtitle = "डाउनलोड व पढ़ें",
                            icon = Icons.Filled.PictureAsPdf,
                            containerColor = InfoBlueContainer,
                            accentColor = InfoBlue,
                            onClick = onOpenNotes,
                            modifier = Modifier.weight(1f).testTag("shortcut_notes")
                        )
                        ShortcutCard(
                            title = "डेली प्रैक्टिस क्विज़",
                            subtitle = "रैंक व अंक जीतें",
                            icon = Icons.Filled.Quiz,
                            containerColor = SuccessGreenContainer,
                            accentColor = SuccessGreen,
                            onClick = onOpenQuizTab,
                            modifier = Modifier.weight(1f).testTag("shortcut_quiz")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ShortcutCard(
                            title = "क्लास टाइम-टेबल",
                            subtitle = "UKG से 12वीं तक",
                            icon = Icons.Filled.CalendarMonth,
                            containerColor = ShortcutOrangeContainer,
                            accentColor = ShortcutOrangeIcon,
                            onClick = onOpenTimetable,
                            modifier = Modifier.weight(1f).testTag("shortcut_timetable")
                        )
                        ShortcutCard(
                            title = "शंका समाधान (Doubts)",
                            subtitle = "सर से सीधे पूछें",
                            icon = Icons.Filled.Forum,
                            containerColor = DoubtPurpleContainer,
                            accentColor = DoubtPurple,
                            onClick = onOpenDoubts,
                            modifier = Modifier.weight(1f).testTag("shortcut_doubts")
                        )
                    }
                }
            }

            // Section Title: Today's Schedule
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "आज की मुख्य कक्षाएं (UKG to 12th)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = NavyPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "सभी देखें",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = OrangeCta,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onOpenTimetable() }
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }
            }

            items(filteredSchedule, key = { it.id }) { item ->
                ScheduleClassCard(
                    item = item,
                    hasReminder = item.id in preferences.reminders,
                    onToggleReminder = { onToggleReminder(item.id, "${item.classLabel} - ${item.title}") },
                    onPlayClick = {
                        onJoinLiveClass(
                            ActiveModal.VideoPlayer(
                                id = item.id,
                                title = item.title,
                                teacher = "शिक्षक: ${item.teacher}",
                                classSubject = item.classLabel,
                                youtubeVideoId = item.youtubeVideoId,
                                isLive = false,
                                viewerCount = item.subtitle
                            )
                        )
                    },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun ShortcutCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = containerColor,
        shadowElevation = 0.dp,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.16f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceWhite),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ScheduleClassCard(
    item: ScheduleClassItem,
    hasReminder: Boolean,
    onToggleReminder: () -> Unit,
    onPlayClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onPlayClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, OutlineBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (item.isLiveUpcoming) ShortcutOrangeContainer else NavyContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayCircle,
                    contentDescription = "क्लास चलाएं",
                    tint = if (item.isLiveUpcoming) ShortcutOrangeIcon else NavyPrimary,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (item.isLiveUpcoming) ShortcutOrangeContainer else NavyContainer
                    ) {
                        Text(
                            text = item.classLabel,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.5.sp
                            ),
                            color = if (item.isLiveUpcoming) ShortcutOrangeIcon else NavyPrimary
                        )
                    }
                    Text(
                        text = item.teacher,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (item.isLiveUpcoming) ShortcutOrangeIcon else SuccessGreen
                )
            }
            IconButton(
                onClick = onToggleReminder,
                modifier = Modifier.testTag("schedule_reminder_${item.id}")
            ) {
                Icon(
                    imageVector = if (hasReminder) Icons.Filled.NotificationsActive else Icons.Outlined.NotificationsNone,
                    contentDescription = stringResource(R.string.cd_reminder_toggle),
                    tint = if (hasReminder) OrangeCta else TextMuted
                )
            }
        }
    }
}
