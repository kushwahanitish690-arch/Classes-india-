package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.MockCurriculumRepository
import com.example.data.QuizPack
import com.example.data.StudentPreferences
import com.example.ui.QuizSessionState
import com.example.ui.components.BellActionButton
import com.example.ui.components.LocalAsyncImage
import com.example.ui.components.PointsPill
import com.example.ui.components.PulsingLiveDot
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BronzeMedal
import com.example.ui.theme.DoubtPurple
import com.example.ui.theme.DoubtPurpleContainer
import com.example.ui.theme.GoldMedal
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
import com.example.ui.theme.SilverMedal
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
fun QuizScreen(
    preferences: StudentPreferences,
    activeQuizSession: QuizSessionState?,
    onOpenNotifications: () -> Unit,
    onOpenBadges: () -> Unit,
    onStartQuiz: (QuizPack) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onCloseQuiz: () -> Unit
) {
    if (activeQuizSession != null) {
        BackHandler { onCloseQuiz() }
        InteractiveQuizPlayer(
            session = activeQuizSession,
            onSelectOption = onSelectOption,
            onNextQuestion = onNextQuestion,
            onRetry = { onStartQuiz(activeQuizSession.quiz) },
            onClose = onCloseQuiz
        )
        return
    }

    val featured = MockCurriculumRepository.featuredQuiz
    val subjectQuizzes = MockCurriculumRepository.subjectQuizzes

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        SubScreenTopBar(
            title = stringResource(R.string.app_name),
            subtitle = "डेली प्रैक्टिस क्विज़ & टेस्ट (Quiz & Practice)",
            trailingContent = {
                BellActionButton(onClick = onOpenNotifications)
                PointsPill(points = preferences.points, onClick = onOpenBadges)
                Spacer(modifier = Modifier.width(6.dp))
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Navy Blue Trophy Banner Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 7.5f)
                    ) {
                        LocalAsyncImage(
                            resId = R.drawable.img_quiz_banner,
                            contentDescription = stringResource(R.string.cd_quiz_banner),
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            NavyDark.copy(alpha = 0.92f),
                                            NavyPrimary.copy(alpha = 0.72f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .fillMaxWidth(0.68f)
                                .padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    tint = SaffronAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "ऑल इंडिया टेस्ट",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SaffronAccent
                                )
                            }
                            Text(
                                text = "तैयारी जांचें • ऑल इंडिया टेस्ट",
                                style = MaterialTheme.typography.titleLarge,
                                color = SurfaceWhite
                            )
                            Text(
                                text = "मुफ़्त लाइव टेस्ट और डेली क्विज़",
                                style = MaterialTheme.typography.bodySmall,
                                color = SurfaceWhite.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Featured Live Quiz Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("featured_quiz_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.5.dp, OrangeCta.copy(alpha = 0.4f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = LiveRedContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    PulsingLiveDot(dotColor = LiveRed)
                                    Text(
                                        text = "LIVE QUIZ",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = LiveRed
                                    )
                                }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Filled.Groups, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                                Text(featured.participantsText, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                        }

                        Text(
                            text = featured.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = NavyPrimary
                        )
                        Text(
                            text = featured.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = WarningAmberContainer
                        ) {
                            Text(
                                text = "15 सवाल • 15 मिनट • 150 अंक (त्वरित 5-प्रश्नों का अभ्यास सेट)",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = WarningAmber
                            )
                        }
                        Button(
                            onClick = { onStartQuiz(featured) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("start_featured_quiz_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "क्विज़ शुरू करें (Start Quiz Now)",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }

            // Subject-Wise Quizzes 2-column Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "विषय-वार क्विज़ (Subject-Wise Quizzes)",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = NavyPrimary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SubjectQuizTile(
                            quiz = subjectQuizzes[0],
                            icon = Icons.Filled.Calculate,
                            bg = ShortcutOrangeContainer,
                            fg = ShortcutOrangeIcon,
                            onClick = { onStartQuiz(subjectQuizzes[0]) },
                            modifier = Modifier.weight(1f)
                        )
                        SubjectQuizTile(
                            quiz = subjectQuizzes[1],
                            icon = Icons.Filled.Science,
                            bg = InfoBlueContainer,
                            fg = InfoBlue,
                            onClick = { onStartQuiz(subjectQuizzes[1]) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SubjectQuizTile(
                            quiz = subjectQuizzes[2],
                            icon = Icons.Filled.Translate,
                            bg = DoubtPurpleContainer,
                            fg = DoubtPurple,
                            onClick = { onStartQuiz(subjectQuizzes[2]) },
                            modifier = Modifier.weight(1f)
                        )
                        SubjectQuizTile(
                            quiz = subjectQuizzes[3],
                            icon = Icons.Filled.Public,
                            bg = SuccessGreenContainer,
                            fg = SuccessGreen,
                            onClick = { onStartQuiz(subjectQuizzes[3]) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // All India Leaderboard Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.Leaderboard, contentDescription = null, tint = NavyPrimary)
                                Text(
                                    text = "ऑल इंडिया लीडरबोर्ड",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NavyPrimary
                                )
                            }
                            Text(
                                text = "अपना रैंक देखें",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = OrangeCta,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { onOpenBadges() }
                                    .padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }

                        MockCurriculumRepository.baseLeaderboard.forEach { entry ->
                            val rankColor = when (entry.rank) {
                                1 -> GoldMedal
                                2 -> SilverMedal
                                else -> BronzeMedal
                            }
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = if (entry.rank == 1) WarningAmberContainer else SurfaceCanvas
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(rankColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "#${entry.rank}",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = SurfaceWhite
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(entry.name, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                                        Text(entry.state, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                    }
                                    Text(
                                        text = "${entry.score}/${entry.maxScore}",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = NavyPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectQuizTile(
    quiz: QuizPack,
    icon: ImageVector,
    bg: Color,
    fg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.testTag("subject_quiz_${quiz.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.dp, OutlineBorder),
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(bg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = quiz.title, tint = fg, modifier = Modifier.size(24.dp))
            }
            Text(
                text = quiz.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = NavyPrimary
            )
            Text(
                text = "${quiz.questions.size} प्रश्न • ${quiz.durationMinutes} मिनट",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
            Text(
                text = "शुरू करें →",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = fg
            )
        }
    }
}

@Composable
private fun InteractiveQuizPlayer(
    session: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRetry: () -> Unit,
    onClose: () -> Unit
) {
    val minutes = session.secondsRemaining / 60
    val seconds = session.secondsRemaining % 60
    val timeFormatted = "%02d:%02d".format(minutes, seconds)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvas)
    ) {
        SubScreenTopBar(
            title = session.quiz.title,
            subtitle = "प्रश्न ${session.currentIndex + 1} / ${session.quiz.questions.size}",
            showBackButton = true,
            onBackClick = onClose,
            trailingContent = {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = NavyDark,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Filled.Timer, contentDescription = null, tint = SaffronAccent, modifier = Modifier.size(16.dp))
                        Text(
                            text = timeFormatted,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = SurfaceWhite
                        )
                    }
                }
            }
        )

        if (session.isFinished) {
            val total = session.quiz.questions.size.coerceAtLeast(1)
            val percent = (session.correctCount * 100) / total
            val earnedPts = session.correctCount * 15
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .clip(CircleShape)
                        .background(WarningAmberContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = SaffronAccent,
                        modifier = Modifier.size(52.dp)
                    )
                }
                Text(
                    text = if (percent >= 70) "शाबाश! शानदार प्रदर्शन!" else "अच्छा प्रयास! अभ्यास जारी रखें",
                    style = MaterialTheme.typography.headlineSmall,
                    color = NavyPrimary,
                    textAlign = TextAlign.Center
                )
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    border = BorderStroke(1.dp, OutlineBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${session.correctCount} / $total सही उत्तर",
                            style = MaterialTheme.typography.displaySmall,
                            color = SuccessGreen
                        )
                        Text(
                            text = "सटीकता: $percent%  •  जीते गए अंक: +$earnedPts PTS",
                            style = MaterialTheme.typography.titleSmall,
                            color = NavyPrimary
                        )
                    }
                }
                Button(
                    onClick = onRetry,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = OrangeCta),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("दोबारा प्रयास करें (Retry)", fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onClose,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("क्विज़ होम पर लौटें", color = NavyPrimary, fontWeight = FontWeight.Bold)
                }
            }
            return
        }

        val currentQ = session.quiz.questions[session.currentIndex]
        val progress = (session.currentIndex + 1).toFloat() / session.quiz.questions.size

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = OrangeCta,
                trackColor = NavyContainer
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                border = BorderStroke(1.dp, OutlineBorder)
            ) {
                Text(
                    text = "प्र ${session.currentIndex + 1}. ${currentQ.question}",
                    modifier = Modifier.padding(18.dp),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, lineHeight = 25.sp),
                    color = NavyPrimary
                )
            }

            currentQ.options.forEachIndexed { idx, optionText ->
                val isSelected = session.selectedOptionIndex == idx
                val isCorrect = currentQ.correctIndex == idx
                val submitted = session.isAnswerSubmitted

                val containerColor = when {
                    !submitted -> SurfaceWhite
                    isCorrect -> SuccessGreenContainer
                    isSelected && !isCorrect -> LiveRedContainer
                    else -> SurfaceWhite
                }
                val borderColor = when {
                    !submitted -> OutlineBorder
                    isCorrect -> SuccessGreen
                    isSelected && !isCorrect -> LiveRed
                    else -> OutlineBorder
                }
                val prefix = listOf("A", "B", "C", "D").getOrElse(idx) { "${idx + 1}" }

                Surface(
                    onClick = { if (!submitted) onSelectOption(idx) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_option_$idx"),
                    shape = RoundedCornerShape(16.dp),
                    color = containerColor,
                    border = BorderStroke(1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (submitted && isCorrect) SuccessGreen else if (submitted && isSelected) LiveRed else NavyContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = prefix,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = if (submitted && (isCorrect || isSelected)) SurfaceWhite else NavyPrimary
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                            color = TextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        if (submitted && isCorrect) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "सही उत्तर", tint = SuccessGreen)
                        } else if (submitted && isSelected && !isCorrect) {
                            Icon(Icons.Filled.Cancel, contentDescription = "गलत उत्तर", tint = LiveRed)
                        }
                    }
                }
            }

            AnimatedVisibility(visible = session.isAnswerSubmitted) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = InfoBlueContainer,
                    border = BorderStroke(1.dp, InfoBlue.copy(alpha = 0.25f))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        val right = session.selectedOptionIndex == currentQ.correctIndex
                        Text(
                            text = if (right) "सही उत्तर! बहुत बढ़िया (+15 PTS)" else "व्याख्या (Explanation):",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (right) SuccessGreen else InfoBlue
                        )
                        Text(
                            text = currentQ.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                }
            }

            if (session.isAnswerSubmitted) {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("quiz_next_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (session.currentIndex + 1 == session.quiz.questions.size) "परिणाम देखें (Finish)" else "अगला प्रश्न (Next) →",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}
