package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StudentPreferences
import com.example.ui.components.LocalAsyncImage
import com.example.ui.theme.DoubtPurple
import com.example.ui.theme.DoubtPurpleContainer
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueContainer
import com.example.ui.theme.LiveRed
import com.example.ui.theme.LiveRedContainer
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
fun ProfileScreen(
    preferences: StudentPreferences,
    onChangeClassState: () -> Unit,
    onOpenDownloads: () -> Unit,
    onOpenSavedVideos: () -> Unit,
    onOpenPerformance: () -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onOpenHelpSupport: () -> Unit,
    onLogout: () -> Unit,
    onShowToast: (String) -> Unit
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Navy Profile Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(NavyDark, NavyPrimary)))
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        LocalAsyncImage(
                            resId = R.drawable.img_student_avatar,
                            contentDescription = stringResource(R.string.cd_student_avatar),
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, SaffronAccent, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = preferences.studentName,
                                style = MaterialTheme.typography.titleLarge,
                                color = SurfaceWhite
                            )
                            Text(
                                text = "${preferences.studentClass} • ${preferences.stateScope} • ${preferences.medium}",
                                style = MaterialTheme.typography.bodySmall,
                                color = SurfaceWhite.copy(alpha = 0.88f)
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = NavyDark,
                                border = BorderStroke(1.dp, SaffronAccent.copy(alpha = 0.6f))
                            ) {
                                Text(
                                    text = "ID: ${preferences.studentId}",
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = SaffronAccent
                                )
                            }
                        }
                    }

                    // Stats Bar
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = SurfaceWhite.copy(alpha = 0.12f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = SaffronAccent, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "${preferences.points} स्टडी पॉइंट्स",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SurfaceWhite
                                )
                            }
                            Text("•", color = SurfaceWhite.copy(alpha = 0.5f))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = OrangeCta, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "${preferences.streakDays} दिन की स्ट्रीक",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SurfaceWhite
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3 Metric Cards
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricBox("${preferences.completedClasses}", "पूरी क्लास", InfoBlueContainer, InfoBlue, Modifier.weight(1f))
                MetricBox("${preferences.testsTaken}", "दिए गए टेस्ट", ShortcutOrangeContainer, ShortcutOrangeIcon, Modifier.weight(1f))
                MetricBox("${preferences.averageScore}%", "औसत स्कोर", SuccessGreenContainer, SuccessGreen, Modifier.weight(1f))
            }
        }

        // My Studies Section
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "मेरी पढ़ाई (My Studies)",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column {
                        ProfileMenuRow(
                            icon = Icons.Filled.School,
                            iconBg = NavyContainer,
                            iconFg = NavyPrimary,
                            title = "कक्षा व राज्य बदलें",
                            subtitle = "वर्तमान: ${preferences.studentClass} • ${preferences.stateScope}",
                            onClick = onChangeClassState,
                            testTag = "profile_change_class_row"
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.Download,
                            iconBg = InfoBlueContainer,
                            iconFg = InfoBlue,
                            title = "मेरे डाउनलोड्स व नोट्स",
                            subtitle = "${preferences.downloadedNotes.size} PDF नोट्स सेव हैं",
                            onClick = onOpenDownloads,
                            testTag = "profile_downloads_row"
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.Bookmark,
                            iconBg = ShortcutOrangeContainer,
                            iconFg = ShortcutOrangeIcon,
                            title = "बुकमार्क किए गए वीडियो",
                            subtitle = "${preferences.bookmarkedVideos.size} वीडियो सेव हैं",
                            onClick = onOpenSavedVideos,
                            testTag = "profile_bookmarks_row"
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.EmojiEvents,
                            iconBg = SuccessGreenContainer,
                            iconFg = SuccessGreen,
                            title = "मेरा स्कोर व सर्टिफिकेट",
                            subtitle = "ऑल इंडिया बैज व रैंक देखें",
                            onClick = onOpenPerformance,
                            testTag = "profile_badges_row"
                        )
                    }
                }
            }
        }

        // App Help & Settings
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "ऐप सहायता व सेटिंग्स",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(DoubtPurpleContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.Notifications, contentDescription = null, tint = DoubtPurple, modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("नोटिफिकेशन सेटिंग्स", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                Text("लाइव क्लास व क्विज़ अलर्ट", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            Switch(
                                checked = preferences.notificationsEnabled,
                                onCheckedChange = onToggleNotifications,
                                colors = SwitchDefaults.colors(checkedTrackColor = NavyPrimary),
                                modifier = Modifier.testTag("profile_notifications_switch")
                            )
                        }
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.Share,
                            iconBg = InfoBlueContainer,
                            iconFg = InfoBlue,
                            title = "ऐप शेयर करें",
                            subtitle = "दोस्तों को मुफ़्त शिक्षा से जोड़ें",
                            onClick = {
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(
                                        Intent.EXTRA_TEXT,
                                        "नीतीश टीचिंग ऑल इंडिया — मुफ़्त शिक्षा, सबका अधिकार! UKG से 12वीं तक मुफ़्त लाइव क्लासेस व नोट्स।"
                                    )
                                }
                                runCatching { context.startActivity(Intent.createChooser(sendIntent, "शेयर करें")) }
                            }
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.Star,
                            iconBg = ShortcutOrangeContainer,
                            iconFg = ShortcutOrangeIcon,
                            title = "प्ले स्टोर पर रेटिंग दें",
                            subtitle = "हमें 5 स्टार देकर प्रोत्साहित करें",
                            onClick = {
                                runCatching {
                                    context.startActivity(
                                        Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store"))
                                    )
                                }.onFailure { onShowToast("आपकी रेटिंग के लिए धन्यवाद!") }
                            }
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.Filled.SupportAgent,
                            iconBg = SuccessGreenContainer,
                            iconFg = SuccessGreen,
                            title = "सहायता व संपर्क (WhatsApp)",
                            subtitle = "सुबह 8 बजे - रात 9 बजे तक",
                            onClick = onOpenHelpSupport
                        )
                        HorizontalDivider(color = OutlineBorder, modifier = Modifier.padding(horizontal = 16.dp))
                        ProfileMenuRow(
                            icon = Icons.AutoMirrored.Filled.Logout,
                            iconBg = LiveRedContainer,
                            iconFg = LiveRed,
                            title = "लॉगआउट (Logout)",
                            subtitle = "प्रारंभिक चयन स्क्रीन पर जाएं",
                            titleColor = LiveRed,
                            onClick = onLogout,
                            testTag = "profile_logout_row"
                        )
                    }
                }
            }
        }

        // Footer
        item {
            Text(
                text = "नीतीश टीचिंग ऑल इंडिया • संस्करण v1.2.0 • मुफ़्त शिक्षा, सशक्त भारत",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun MetricBox(
    value: String,
    label: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineBorder)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Surface(shape = RoundedCornerShape(10.dp), color = bg) {
                Text(
                    text = value,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = fg
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    iconBg: Color,
    iconFg: Color,
    title: String,
    subtitle: String,
    titleColor: Color = TextPrimary,
    onClick: () -> Unit,
    testTag: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .let { if (testTag != null) it.testTag(testTag) else it },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = iconFg, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = titleColor)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextMuted)
    }
}
