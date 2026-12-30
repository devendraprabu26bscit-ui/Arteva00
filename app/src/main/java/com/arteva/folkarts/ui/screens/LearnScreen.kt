package com.arteva.folkarts.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.CulturalFact
import com.arteva.folkarts.data.LearningConcept
import com.arteva.folkarts.data.culturalFacts
import com.arteva.folkarts.data.learningConcepts
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

@Composable
fun LearnScreen(
    onBackClick: () -> Unit,
    onOpenTradition: (String) -> Unit,
    onStartQuiz: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Editorial terracotta hero header
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(TerracottaPrimary, TerracottaDeep, BrownEspresso)
                            )
                        )
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(BrownEspresso.copy(alpha = 0.42f))
                                .clickable(onClick = onBackClick),
                            contentAlignment = Alignment.Center
                        ) {
                            BackArrowGlyph(
                                tint = CreamBackground,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "CULTURAL LEARNING GUIDE",
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldChampagne
                            )
                            Text(
                                text = "Understand Folk Arts",
                                style = MaterialTheme.typography.displaySmall,
                                color = CreamBackground
                            )
                            Text(
                                text = "Simple explanations and surprising facts about the patterns, pigments, and living traditions behind every craft.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CreamBackground.copy(alpha = 0.88f)
                            )
                        }
                    }
                }
            }

            // Simple Explanations Section
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "STEP-BY-STEP",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldAntique
                    )
                    Text(
                        text = "Simple Explanations",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            items(learningConcepts, key = { it.id }) { concept ->
                LearningConceptCard(
                    concept = concept,
                    onExampleClick = { onOpenTradition(concept.exampleTraditionId) },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // Cultural Facts Section
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "DID YOU KNOW?",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldAntique
                    )
                    Text(
                        text = "Interesting Cultural Facts",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            items(culturalFacts, key = { it.id }) { fact ->
                CulturalFactCard(
                    fact = fact,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // Quiz call-to-action at end of learning guide
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(MaterialTheme.shapes.large)
                        .clickable(onClick = onStartQuiz),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = BrownEspresso)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "READY TO CHECK?",
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldChampagne
                            )
                            Text(
                                text = "Take the Folk Art Quiz",
                                style = MaterialTheme.typography.headlineSmall,
                                color = CreamBackground
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = TerracottaPrimary
                        ) {
                            Text(
                                text = "Start →",
                                style = MaterialTheme.typography.labelLarge,
                                color = CreamBackground,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LearningConceptCard(
    concept: LearningConcept,
    onExampleClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = concept.accent.copy(alpha = 0.16f)
                    ) {
                        Text(
                            text = concept.number,
                            style = MaterialTheme.typography.labelSmall,
                            color = concept.accent,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = concept.eyebrow,
                        style = MaterialTheme.typography.labelMedium,
                        color = concept.accent
                    )
                }
            }

            Text(
                text = concept.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = concept.simpleExplanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                shape = MaterialTheme.shapes.small,
                color = ArtevaTheme.extendedColors.goldContainer.copy(alpha = 0.7f)
            ) {
                Text(
                    text = "Key idea: ${concept.keyPoint}",
                    style = MaterialTheme.typography.bodySmall,
                    color = ArtevaTheme.extendedColors.onGoldContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            Text(
                text = "${concept.exampleLabel} →",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(MaterialTheme.shapes.small)
                    .clickable(onClick = onExampleClick)
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun CulturalFactCard(
    fact: CulturalFact,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(52.dp)
                    .clip(CircleShape)
                    .background(fact.accent)
            )
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    text = "${fact.tradition.uppercase()} · ${fact.region.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = fact.accent
                )
                Text(
                    text = fact.fact,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LearnScreenPreview() {
    ArtevaTheme {
        LearnScreen(
            onBackClick = {},
            onOpenTradition = {}
        )
    }
}
