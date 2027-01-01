package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.ActiveModal
import com.example.data.DoubtMessage
import com.example.data.MockCurriculumRepository
import com.example.data.StudentPreferences
import com.example.ui.theme.DoubtPurple
import com.example.ui.theme.DoubtPurpleContainer
import com.example.ui.theme.InfoBlue
import com.example.ui.theme.InfoBlueContainer
import com.example.ui.theme.LiveRed
import com.example.ui.theme.LiveRedContainer
import com.example.ui.theme.NavyContainer
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.OrangeContainer
import com.example.ui.theme.OrangeCta
import com.example.ui.theme.OutlineBorder
import com.example.ui.theme.SaffronAccent
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.SurfaceCanvas
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AppModalHost(
    activeModal: ActiveModal,
    preferences: StudentPreferences,
    doubts: List<DoubtMessage>,
    onDismiss: () -> Unit,
    onSaveSelection: (state: String, studentClass: String, medium: String) -> Unit,
    onToggleBookmark: (videoId: String) -> Unit,
    onToggleDownloadNote: (noteId: String, title: String) -> Unit,
    onSubmitDoubt: (subject: String, question: String) -> Unit,
    onOpenVideo: (ActiveModal.VideoPlayer) -> Unit,
    onShowToast: (String) -> Unit
) {
    when (activeModal) {
        ActiveModal.None -> Unit

        ActiveModal.ClassStateSelector -> {
            ClassStateSelectorSheet(
                initialState = preferences.stateScope,
                initialClass = preferences.studentClass,
                initialMedium = preferences.medium,
                onDismiss = onDismiss,
                onConfirm = onSaveSelection
            )
        }

        is ActiveModal.VideoPlayer -> {
            VideoPlayerDialog(
                modal = activeModal,
                isBookmarked = activeModal.id in preferences.bookmarkedVideos,
                onToggleBookmark = { onToggleBookmark(activeModal.id) },
                onDismiss = onDismiss,
                onOpenNotes = { onShowToast("अध्याय नोट्स PDF डाउनलोड के लिए तैयार हैं!") }
            )
        }

        ActiveModal.NotesHub, ActiveModal.DownloadedNotes -> {
            val onlyDownloaded = activeModal == ActiveModal.DownloadedNotes
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (onlyDownloaded) "मेरे डाउनलोड्स व नोट्स" else "फ्री नोट्स & PDF लाइब्रेरी",
                        style = MaterialTheme.typography.titleLarge,
                        color = NavyPrimary
                    )
                    Text(
                        text = "${preferences.studentClass} • NCERT व ऑल इंडिया बोर्ड के मुफ़्त हस्तलिखित नोट्स",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    val list = if (onlyDownloaded) {
                        MockCurriculumRepository.allNotesLibrary.filter { it.first in preferences.downloadedNotes }
                    } else {
                        MockCurriculumRepository.allNotesLibrary
                    }
                    if (list.isEmpty()) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = SurfaceCanvas
                        ) {
                            Text(
                                text = "अभी कोई नोट्स डाउनलोड नहीं किया गया है। 'फ्री नोट्स & PDF' से सेव करें।",
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    } else {
                        list.forEach { (id, title, meta) ->
                            val isDownloaded = id in preferences.downloadedNotes
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = SurfaceCanvas),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, OutlineBorder)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(InfoBlueContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.PictureAsPdf,
                                            contentDescription = "PDF",
                                            tint = InfoBlue
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary
                                        )
                                        Text(
                                            text = meta,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = TextSecondary
                                        )
                                    }
                                    IconButton(
                                        onClick = { onToggleDownloadNote(id, title) },
                                        modifier = Modifier.testTag("download_note_$id")
                                    ) {
                                        Icon(
                                            imageVector = if (isDownloaded) Icons.Filled.DownloadDone else Icons.Filled.Download,
                                            contentDescription = "डाउनलोड करें",
                                            tint = if (isDownloaded) SuccessGreen else NavyPrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        ActiveModal.Timetable -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Schedule, contentDescription = null, tint = OrangeCta)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "क्लास टाइम-टेबल (UKG - 12वीं)",
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                    }
                    Text(
                        text = "दैनिक मुफ़्त लाइव क्लासेस और क्विज़ समय-सारणी",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    MockCurriculumRepository.weeklyTimetable.forEach { (time, cls, desc) ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = SurfaceCanvas,
                            border = BorderStroke(1.dp, OutlineBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = OrangeContainer
                                ) {
                                    Text(
                                        text = time,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = WarningAmber
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(cls, style = MaterialTheme.typography.titleSmall, color = NavyPrimary)
                                    Text(desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                }
                            }
                        }
                    }
                }
            }
        }

        ActiveModal.Doubts -> {
            DoubtsSheet(
                doubts = doubts,
                onDismiss = onDismiss,
                onSubmit = onSubmitDoubt
            )
        }

        ActiveModal.Notifications -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("ताज़ा नोटिफिकेशन", style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    MockCurriculumRepository.notices.take(4).forEach { notice ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = SurfaceCanvas,
                            border = BorderStroke(1.dp, OutlineBorder)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = notice.badgeText + " • " + notice.dateText,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = OrangeCta
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(notice.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            }
                        }
                    }
                }
            }
        }

        ActiveModal.SavedVideos -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("बुकमार्क किए गए वीडियो", style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    val savedIds = preferences.bookmarkedVideos
                    val allItems = listOf(
                        Triple(
                            MockCurriculumRepository.featuredLiveClass.id,
                            MockCurriculumRepository.featuredLiveClass.title,
                            MockCurriculumRepository.featuredLiveClass.classLabel
                        )
                    ) + MockCurriculumRepository.todaySchedule.map {
                        Triple(it.id, it.title, it.classLabel)
                    }
                    val savedList = allItems.filter { it.first in savedIds }
                    if (savedList.isEmpty()) {
                        Text(
                            text = "अभी कोई वीडियो बुकमार्क नहीं किया गया है। किसी भी क्लास में बुकमार्क बटन दबाएं।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    } else {
                        savedList.forEach { (id, title, cls) ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onOpenVideo(
                                            ActiveModal.VideoPlayer(
                                                id = id,
                                                title = title,
                                                teacher = "नीतीश सर",
                                                classSubject = cls,
                                                youtubeVideoId = "S52N_iC16f8",
                                                isLive = false,
                                                viewerCount = "सेव किया गया लेक्चर"
                                            )
                                        )
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = SurfaceCanvas,
                                border = BorderStroke(1.dp, OutlineBorder)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(NavyContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = NavyPrimary)
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                                        Text(cls, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    }
                                    Icon(Icons.Filled.Bookmark, contentDescription = null, tint = OrangeCta)
                                }
                            }
                        }
                    }
                }
            }
        }

        ActiveModal.PerformanceBadges -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = SaffronAccent)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("मेरा स्कोर व बैज (Badges)", style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BadgeTile("नियमित छात्र", "${preferences.streakDays} दिन स्ट्रीक", SuccessGreenContainer, SuccessGreen, Modifier.weight(1f))
                        BadgeTile("क्विज़ चैंपियन", "${preferences.points} अंक", WarningAmberContainer, WarningAmber, Modifier.weight(1f))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BadgeTile("बोर्ड तैयारी", "${preferences.averageScore}% औसत", InfoBlueContainer, InfoBlue, Modifier.weight(1f))
                        BadgeTile("क्लास स्टार", "${preferences.completedClasses} लेक्चर", DoubtPurpleContainer, DoubtPurple, Modifier.weight(1f))
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = NavyContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.Verified, contentDescription = null, tint = NavyPrimary)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "सर्टिफिकेट स्तर: सिल्वर स्कॉलर (ऑल इंडिया रैंक टॉप 12%)",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = NavyPrimary
                            )
                        }
                    }
                }
            }
        }

        ActiveModal.HelpSupport -> {
            val context = LocalContext.current
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.SupportAgent, contentDescription = null, tint = SuccessGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("सहायता व संपर्क (Help & Support)", style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    }
                    Text(
                        text = "किसी भी तकनीकी समस्या, नोट्स अनुरोध या लाइव क्लास सहायता के लिए हमारी टीम सुबह 8 बजे से रात 9 बजे तक उपलब्ध है।",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Button(
                        onClick = {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://wa.me/919999999999?text=Namaste%20Nitish%20Teaching%20All%20India%20Help")
                            )
                            runCatching { context.startActivity(intent) }
                                .onFailure { onShowToast("WhatsApp उपलब्ध नहीं है") }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("WhatsApp पर बात करें", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "नीतीश टीचिंग ऑल इंडिया — मुफ़्त शिक्षा, सबका अधिकार! UKG से 12वीं तक मुफ़्त लाइव क्लासेस व नोट्स।"
                                )
                            }
                            runCatching { context.startActivity(Intent.createChooser(sendIntent, "शेयर करें")) }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("दोस्तों के साथ शेयर करें")
                    }
                }
            }
        }

        is ActiveModal.NoticePdfPreview -> {
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = SurfaceWhite
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, tint = InfoBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(activeModal.title, style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = SurfaceCanvas,
                        border = BorderStroke(1.dp, OutlineBorder)
                    ) {
                        Text(
                            text = activeModal.content,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                    Button(
                        onClick = {
                            onShowToast("PDF आपके 'मेरे डाउनलोड्स' में सेव हो गया!")
                            onDismiss()
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PDF डाउनलोड करें")
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgeTile(
    title: String,
    subtitle: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = bg
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = fg, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = fg)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ClassStateSelectorSheet(
    initialState: String,
    initialClass: String,
    initialMedium: String,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String) -> Unit
) {
    var selectedState by remember { mutableStateOf(initialState) }
    var selectedClass by remember { mutableStateOf(initialClass) }
    var selectedMedium by remember { mutableStateOf(initialMedium) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = SurfaceWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "कक्षा व राज्य चुनें (Class & State)",
                style = MaterialTheme.typography.titleLarge,
                color = NavyPrimary
            )
            Text("राज्य / बोर्ड (State / Board)", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                MockCurriculumRepository.stateOptions.forEach { state ->
                    FilterChip(
                        selected = selectedState == state,
                        onClick = { selectedState = state },
                        label = { Text(state, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NavyPrimary,
                            selectedLabelColor = SurfaceWhite
                        )
                    )
                }
            }

            Text("कक्षा (Class: UKG से 12वीं)", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                MockCurriculumRepository.classOptions.forEach { cls ->
                    FilterChip(
                        selected = selectedClass == cls,
                        onClick = { selectedClass = cls },
                        label = { Text(cls, style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = OrangeCta,
                            selectedLabelColor = SurfaceWhite
                        )
                    )
                }
            }

            Text("माध्यम (Medium)", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MockCurriculumRepository.mediumOptions.forEach { med ->
                    FilterChip(
                        selected = selectedMedium == med,
                        onClick = { selectedMedium = med },
                        label = { Text(med, style = MaterialTheme.typography.labelLarge) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NavyPrimary,
                            selectedLabelColor = SurfaceWhite
                        )
                    )
                }
            }

            Button(
                onClick = { onConfirm(selectedState, selectedClass, selectedMedium) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("confirm_selection_button"),
                colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("सेव करें व आगे बढ़ें", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun VideoPlayerDialog(
    modal: ActiveModal.VideoPlayer,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onDismiss: () -> Unit,
    onOpenNotes: () -> Unit
) {
    val context = LocalContext.current
    val embedUrl = "https://www.youtube.com/embed/${modal.youtubeVideoId}?autoplay=0&rel=0"
    val watchUrl = "https://www.youtube.com/watch?v=${modal.youtubeVideoId}"

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(22.dp),
            color = SurfaceWhite,
            shadowElevation = 12.dp
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NavyPrimary)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (modal.isLive) {
                        PulsingLiveDot(dotColor = LiveRed)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "LIVE",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = LiveRedContainer
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = modal.classSubject,
                        style = MaterialTheme.typography.titleSmall,
                        color = SurfaceWhite,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_video_modal_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = SurfaceWhite
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .background(Color.Black)
                ) {
                    AndroidView(
                        factory = { ctx ->
                            WebView(ctx).apply {
                                webViewClient = WebViewClient()
                                webChromeClient = WebChromeClient()
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true
                                settings.cacheMode = WebSettings.LOAD_DEFAULT
                                loadDataWithBaseURL(
                                    "https://www.youtube.com",
                                    """
                                    <!DOCTYPE html>
                                    <html><body style="margin:0;background:#0F2342;">
                                    <iframe width="100%" height="100%" src="$embedUrl"
                                      frameborder="0" allow="accelerometer; autoplay; encrypted-media; gyroscope; picture-in-picture"
                                      allowfullscreen style="position:absolute;inset:0;width:100%;height:100%;"></iframe>
                                    </body></html>
                                    """.trimIndent(),
                                    "text/html",
                                    "utf-8",
                                    null
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                    )
                }

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(modal.title, style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
                    Text(
                        text = "${modal.teacher} • ${modal.viewerCount}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleBookmark,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = null,
                                tint = OrangeCta,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isBookmarked) "सेव है" else "सेव करें")
                        }
                        Button(
                            onClick = onOpenNotes,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("PDF नोट्स")
                        }
                    }
                    OutlinedButton(
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(watchUrl)))
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("YouTube पर खोलें")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DoubtsSheet(
    doubts: List<DoubtMessage>,
    onDismiss: () -> Unit,
    onSubmit: (subject: String, question: String) -> Unit
) {
    var question by remember { mutableStateOf("") }
    var selectedSubject by remember { mutableStateOf("विज्ञान") }
    val subjects = listOf("विज्ञान", "गणित", "अंग्रेज़ी", "सामाजिक विज्ञान", "हिंदी")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = SurfaceWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("शंका समाधान (Ask Doubts)", style = MaterialTheme.typography.titleLarge, color = NavyPrimary)
            Text(
                text = "अपना प्रश्न पूछें — नीतीश सर और हमारी शिक्षक टीम जल्द उत्तर देगी।",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                subjects.take(4).forEach { sub ->
                    FilterChip(
                        selected = selectedSubject == sub,
                        onClick = { selectedSubject = sub },
                        label = { Text(sub, style = MaterialTheme.typography.labelSmall) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DoubtPurpleContainer,
                            selectedLabelColor = DoubtPurple
                        )
                    )
                }
            }

            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                placeholder = { Text("यहाँ अपना सवाल लिखें...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 90.dp)
                    .testTag("doubt_input_field"),
                shape = RoundedCornerShape(14.dp)
            )
            Button(
                onClick = {
                    if (question.isNotBlank()) {
                        onSubmit(selectedSubject, question)
                        question = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("submit_doubt_button"),
                colors = ButtonDefaults.buttonColors(containerColor = DoubtPurple),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("प्रश्न भेजें")
            }

            Text("हाल के सवाल व जवाब", style = MaterialTheme.typography.titleSmall, color = NavyPrimary)
            doubts.forEach { d ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = SurfaceCanvas,
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${d.subject} • ${d.timeText}", style = MaterialTheme.typography.labelSmall, color = DoubtPurple)
                        Text("प्र: ${d.question}", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text(d.reply, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        }
    }
}
