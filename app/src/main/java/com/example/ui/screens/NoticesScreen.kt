package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PictureAsPdf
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MockCurriculumRepository
import com.example.data.NoticeCategory
import com.example.data.NoticeItem
import com.example.data.StudentPreferences
import com.example.ui.components.BellActionButton
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueContainer
import com.example.ui.theme.LiveRed
import com.example.ui.theme.LiveRedContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.OrangeCta
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer

@Composable
fun NoticesScreen(
    preferences: StudentPreferences,
    selectedCategory: NoticeCategory,
    onSelectCategory: (NoticeCategory) -> Unit,
    onOpenNotifications: () -> Unit,
    onToggleReminder: (id: String, title: String) -> Unit,
    onRegisterEvent: (id: String, title: String) -> Unit,
    onOpenNoticePdf: (title: String, content: String) -> Unit,
    onOpenNotesHub: () -> Unit
) {
    val filteredNotices = remember(selectedCategory) {
        if (selectedCategory == NoticeCategory.ALL) {
            MockCurriculumRepository.notices
        } else {
            MockCurriculumRepository.notices.filter { it.category == selectedCategory }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        SubScreenTopBar(
            title = stringResource(R.string.app_name),
            subtitle = "सूचना बोर्ड (Notice & Updates)",
            trailingContent = {
                IconButton(
                    onClick = { onSelectCategory(NoticeCategory.ALL) },
                    modifier = Modifier.testTag("notices_filter_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.FilterList,
                        contentDescription = stringResource(R.string.cd_filter),
                        tint = SurfaceWhite
                    )
                }
                BellActionButton(onClick = onOpenNotifications)
            }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceWhite)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            NoticeCategory.entries.forEach { category ->
                val selected = category == selectedCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectCategory(category) },
                    label = {
                        Text(
                            text = category.label,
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
            items(filteredNotices, key = { it.id }) { notice ->
                NoticeCard(
                    notice = notice,
                    hasReminder = notice.id in preferences.reminders,
                    isRegistered = notice.id in preferences.registeredEvents,
                    onAction = {
                        when (notice.actionType) {
                            "reminder" -> onToggleReminder(notice.id, notice.title)
                            "register" -> onRegisterEvent(notice.id, notice.title)
                            "download" -> onOpenNoticePdf(
                                notice.title,
                                "UKG - कक्षा 5 नई समय-सारणी:\n\n• सुबह 8:30 AM - हिंदी अक्षर ज्ञान व कविताएं\n• सुबह 9:15 AM - प्रारंभिक गणित व पहाड़े\n• शाम 4:00 PM - अंग्रेज़ी राइम्स व कहानियां\n• रविवार - फन एक्टिविटी व चित्रकला सत्र"
                            )
                            else -> onOpenNotesHub()
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun NoticeCard(
    notice: NoticeItem,
    hasReminder: Boolean,
    isRegistered: Boolean,
    onAction: () -> Unit
) {
    val (badgeBg, badgeFg) = when (notice.badgeColorType) {
        "red" -> LiveRedContainer to LiveRed
        "blue" -> InfoBlueContainer to InfoBlue
        "green" -> SuccessGreenContainer to SuccessGreen
        else -> WarningAmberContainer to WarningAmber
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("notice_card_${notice.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        border = BorderStroke(1.dp, OutlineBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = badgeBg
                ) {
                    Text(
                        text = notice.badgeText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = badgeFg
                    )
                }
                Text(
                    text = notice.dateText,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
            }

            Text(
                text = notice.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = NavyPrimary
            )
            Text(
                text = notice.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = SurfaceCanvas
            ) {
                Text(
                    text = notice.metaTag,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = TextPrimary
                )
            }

            when (notice.actionType) {
                "reminder" -> {
                    if (hasReminder) {
                        OutlinedButton(
                            onClick = onAction,
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, SuccessGreen)
                        ) {
                            Icon(Icons.Filled.NotificationsActive, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("रिमाइंडर सेट है ✓", color = SuccessGreen, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = onAction,
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Outlined.NotificationsNone, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(notice.actionLabel, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                "register" -> {
                    Button(
                        onClick = onAction,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isRegistered) SuccessGreen else NavyPrimary
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = if (isRegistered) Icons.Filled.CheckCircle else Icons.Filled.HowToReg,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isRegistered) "सफलतापूर्वक रजिस्टर हो गया ✓" else notice.actionLabel,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                "download" -> {
                    Button(
                        onClick = onAction,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = InfoBlue),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(notice.actionLabel, fontWeight = FontWeight.Bold)
                    }
                }
                else -> {
                    OutlinedButton(
                        onClick = onAction,
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(notice.actionLabel, color = NavyPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
