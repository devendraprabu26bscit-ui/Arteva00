package com.arteva.folkarts.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.QuizQuestion
import com.arteva.folkarts.data.folkArtQuizQuestions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaPrimary

private val CorrectSage = Color(0xFF3F6E4A)
private val CorrectSageSoft = Color(0xFFE3EFE5)
private val WrongClay = Color(0xFF9E2A2B)
private val WrongClaySoft = Color(0xFFF7DDDC)

@Composable
fun QuizScreen(
    onBackClick: () -> Unit,
    onQuizCompleted: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val questions = folkArtQuizQuestions
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var selectedOption by rememberSaveable { mutableStateOf<Int?>(null) }
    var score by rememberSaveable { mutableIntStateOf(0) }
    var showResults by rememberSaveable { mutableStateOf(false) }

    fun restartQuiz() {
        currentIndex = 0
        selectedOption = null
        score = 0
        showResults = false
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        AnimatedContent(
            targetState = showResults,
            transitionSpec = { fadeIn(tween(320)) togetherWith fadeOut(tween(240)) },
            label = "QuizResultTransition",
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) { finished ->
            if (finished) {
                QuizResultsView(
                    score = score,
                    total = questions.size,
                    onRetake = ::restartQuiz,
                    onDone = onBackClick
                )
            } else {
                val question = questions[currentIndex]
                val hasAnswered = selectedOption != null
                val progress by animateFloatAsState(
                    targetValue = (currentIndex + if (hasAnswered) 1 else 0).toFloat() / questions.size,
                    animationSpec = tween(420, easing = FastOutSlowInEasing),
                    label = "quizProgress"
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    // Top bar with Back, counter & score pill
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .clickable(onClick = onBackClick),
                                contentAlignment = Alignment.Center
                            ) {
                                BackArrowGlyph(
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Text(
                                text = "Question ${currentIndex + 1} of ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Surface(
                                shape = CircleShape,
                                color = ArtevaTheme.extendedColors.goldContainer,
                                border = BorderStroke(1.dp, GoldAntique.copy(alpha = 0.55f))
                            ) {
                                Text(
                                    text = "Score: $score",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ArtevaTheme.extendedColors.onGoldContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    // Progress indicator
                    item {
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }

                    // Question Card
                    item {
                        QuestionHeaderCard(question = question)
                    }

                    // Multiple-choice Options
                    item {
                        val letters = listOf("A", "B", "C", "D")
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            question.options.forEachIndexed { index, optionText ->
                                val isSelected = selectedOption == index
                                val isCorrect = index == question.correctIndex

                                val containerColor = when {
                                    hasAnswered && isCorrect -> CorrectSageSoft
                                    hasAnswered && isSelected && !isCorrect -> WrongClaySoft
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                                val borderColor = when {
                                    hasAnswered && isCorrect -> CorrectSage
                                    hasAnswered && isSelected && !isCorrect -> WrongClay
                                    else -> ArtevaTheme.extendedColors.cardBorder
                                }
                                val badgeColor = when {
                                    hasAnswered && isCorrect -> CorrectSage
                                    hasAnswered && isSelected && !isCorrect -> WrongClay
                                    else -> BrownEspresso
                                }

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(MaterialTheme.shapes.medium)
                                        .clickable(enabled = !hasAnswered) {
                                            selectedOption = index
                                            if (index == question.correctIndex) {
                                                score += 1
                                            }
                                        },
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(containerColor = containerColor),
                                    border = BorderStroke(
                                        width = if (hasAnswered && (isCorrect || isSelected)) 1.8.dp else 1.dp,
                                        color = borderColor
                                    ),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(30.dp)
                                                .clip(CircleShape)
                                                .background(badgeColor),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = letters.getOrElse(index) { "•" },
                                                style = MaterialTheme.typography.labelMedium,
                                                color = CreamBackground
                                            )
                                        }
                                        Text(
                                            text = optionText,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = BrownEspresso,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (hasAnswered && isCorrect) {
                                            Text(
                                                text = "✓",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = CorrectSage
                                            )
                                        } else if (hasAnswered && isSelected && !isCorrect) {
                                            Text(
                                                text = "✕",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = WrongClay
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Immediate feedback explanation card
                    if (hasAnswered) {
                        val answeredCorrectly = selectedOption == question.correctIndex
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.medium,
                                colors = CardDefaults.cardColors(
                                    containerColor = ArtevaTheme.extendedColors.goldContainer
                                ),
                                border = BorderStroke(1.dp, GoldAntique.copy(alpha = 0.55f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = if (answeredCorrectly) "WELL DONE!" else "GOOD TO KNOW",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (answeredCorrectly) CorrectSage else TerracottaPrimary
                                    )
                                    Text(
                                        text = question.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = ArtevaTheme.extendedColors.onGoldContainer
                                    )
                                }
                            }
                        }

                        item {
                            val isLast = currentIndex == questions.lastIndex
                            Button(
                                onClick = {
                                    if (isLast) {
                                        onQuizCompleted(score)
                                        showResults = true
                                    } else {
                                        currentIndex += 1
                                        selectedOption = null
                                    }
                                },
                                shape = MaterialTheme.shapes.medium,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = CreamBackground
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                            ) {
                                Text(
                                    text = if (isLast) "View Results →" else "Next Question →",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuestionHeaderCard(question: QuizQuestion) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = tween(260, easing = FastOutSlowInEasing)),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = question.accent.copy(alpha = 0.14f)
            ) {
                Text(
                    text = question.tradition.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = question.accent,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Text(
                text = question.question,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun QuizResultsView(
    score: Int,
    total: Int,
    onRetake: () -> Unit,
    onDone: () -> Unit
) {
    val percentage = if (total > 0) (score * 100) / total else 0
    val wrong = total - score
    val sweepAngle by animateFloatAsState(
        targetValue = (score.toFloat() / total.coerceAtLeast(1)) * 360f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "scoreSweep"
    )

    val (headline, message) = when {
        percentage >= 85 -> "Heritage Master!" to "Remarkable knowledge of India's living folk arts and cultural traditions."
        percentage >= 60 -> "Cultural Explorer!" to "Great job! You know your way around traditional crafts, dances, and pigments."
        percentage >= 35 -> "Rising Artisan!" to "Nice start—revisit the Learning Guide and Stories to uncover even more."
        else -> "Keep Discovering!" to "Every master starts curious. Explore ARTEVA's traditions and try the quiz again."
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "QUIZ COMPLETE",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAntique
                )
                Text(
                    text = headline,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Animated circular score ring
        item {
            Box(
                modifier = Modifier.size(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = Stroke(width = 14.dp.toPx(), cap = StrokeCap.Round)
                    drawArc(
                        color = GoldAntique.copy(alpha = 0.2f),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = stroke
                    )
                    drawArc(
                        color = if (percentage >= 60) TerracottaPrimary else GoldAntique,
                        startAngle = -90f,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        style = stroke
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$score / $total",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "$percentage%",
                        style = MaterialTheme.typography.labelLarge,
                        color = GoldAntique
                    )
                }
            }
        }

        item {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }

        // Score breakdown cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ResultStatPill(
                    value = score.toString(),
                    label = "Correct",
                    accent = CorrectSage,
                    modifier = Modifier.weight(1f)
                )
                ResultStatPill(
                    value = wrong.toString(),
                    label = "Incorrect",
                    accent = WrongClay,
                    modifier = Modifier.weight(1f)
                )
                ResultStatPill(
                    value = "$percentage%",
                    label = "Accuracy",
                    accent = GoldAntique,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onRetake,
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = CreamBackground
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text(
                        text = "Retake Quiz",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = onDone,
                    shape = MaterialTheme.shapes.medium,
                    border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text(
                        text = "Back to ARTEVA",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultStatPill(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = accent
            )
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuizScreenPreview() {
    ArtevaTheme {
        QuizScreen(onBackClick = {})
    }
}
