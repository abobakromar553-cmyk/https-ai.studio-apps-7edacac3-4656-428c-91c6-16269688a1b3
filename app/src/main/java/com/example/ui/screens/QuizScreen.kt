package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.ClinicalReferenceData
import com.example.data.QuizQuestion
import com.example.ui.components.AppFooterBadge
import com.example.ui.components.SectionHeader
import com.example.ui.components.SmallTagBadge
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald800
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo700
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical700
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose800
import com.example.viewmodel.NursingUiState

@Composable
fun QuizScreen(
    uiState: NursingUiState,
    onSelectAnswer: (Int, Int) -> Unit,
    onResetQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val questions = ClinicalReferenceData.quizQuestions
    val answeredCount = uiState.quizAnswers.size
    val correctCount = uiState.quizCorrectCount

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "الاختبارات التدريبية للتمريض",
                    subtitle = "10 أسئلة تفاعلية في التمريض العام، الأطفال، الحضانات، وجراحة المواليد مع التصحيح والشرح الفوري.",
                    icon = Icons.Rounded.School,
                    iconTint = Indigo600
                )
                Button(
                    onClick = onResetQuiz,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Medical600,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("reset_quiz_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text("إعادة الاختبار", style = MaterialTheme.typography.labelLarge)
                }
            }
        }

        // Score Summary Banner
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                tonalElevation = 1.dp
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
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Indigo50),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = Indigo600,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "نتيجتك الحالية",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "$correctCount / ${questions.size} إجابات صحيحة",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        SmallTagBadge(
                            text = "تم حل $answeredCount من ${questions.size}",
                            containerColor = Medical50,
                            contentColor = Medical700
                        )
                    }
                    LinearProgressIndicator(
                        progress = { if (questions.isEmpty()) 0f else answeredCount.toFloat() / questions.size },
                        color = Medical600,
                        trackColor = Medical50,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(99.dp))
                    )
                }
            }
        }

        itemsIndexed(questions, key = { _, q -> q.id }) { qIdx, question ->
            QuizQuestionCard(
                question = question,
                selectedOption = uiState.quizAnswers[qIdx],
                onSelectOption = { optIdx -> onSelectAnswer(qIdx, optIdx) }
            )
        }

        item { AppFooterBadge(accentColor = Indigo700) }
    }
}

@Composable
private fun QuizQuestionCard(
    question: QuizQuestion,
    selectedOption: Int?,
    onSelectOption: (Int) -> Unit
) {
    val answered = selectedOption != null
    val isCorrect = answered && selectedOption == question.correctIndex

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { oIdx, option ->
                    val (bg, border, textColor) = when {
                        !answered -> Triple(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.outline,
                            MaterialTheme.colorScheme.onSurface
                        )
                        oIdx == question.correctIndex -> Triple(Emerald50, Emerald600, Emerald800)
                        selectedOption == oIdx -> Triple(Rose50, Rose600, Rose800)
                        else -> Triple(
                            MaterialTheme.colorScheme.surfaceVariant,
                            MaterialTheme.colorScheme.outlineVariant,
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)
                        )
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(enabled = !answered) { onSelectOption(oIdx) },
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        border = BorderStroke(if (answered && (oIdx == question.correctIndex || selectedOption == oIdx)) 1.5.dp else 1.dp, border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = if (answered && (oIdx == question.correctIndex || selectedOption == oIdx)) FontWeight.Bold else FontWeight.Medium
                                ),
                                color = textColor,
                                modifier = Modifier.weight(1f)
                            )
                            if (answered && oIdx == question.correctIndex) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "إجابة صحيحة",
                                    tint = Emerald600,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else if (answered && selectedOption == oIdx) {
                                Icon(
                                    imageVector = Icons.Rounded.Error,
                                    contentDescription = "إجابة خاطئة",
                                    tint = Rose600,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = answered) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = if (isCorrect) Emerald50 else Rose50,
                    border = BorderStroke(1.dp, if (isCorrect) Emerald200 else Rose200)
                ) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = if (isCorrect) Emerald800 else Rose800)) {
                                append(if (isCorrect) "إجابة صحيحة! " else "إجابة خاطئة. ")
                            }
                            withStyle(SpanStyle(color = if (isCorrect) Emerald800 else Rose800)) {
                                append(question.explanation)
                            }
                        },
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
