package com.arteva.folkarts.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arteva.folkarts.data.FolkArtStory
import com.arteva.folkarts.data.curatedStories
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.FolkArtImage
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne

@Composable
fun StoryReaderScreen(
    story: FolkArtStory,
    onBackClick: () -> Unit,
    onOpenTradition: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val linkedTradition = curatedTraditions.find { it.id == story.traditionId }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Illustrated story banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .background(BrownEspresso)
                ) {
                    if (linkedTradition != null) {
                        FolkArtImage(
                            imageUrl = linkedTradition.imageUrl,
                            fallbackRes = linkedTradition.imageRes,
                            contentDescription = "${linkedTradition.title} photograph",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        BrownEspresso.copy(alpha = 0.42f),
                                        Color.Transparent,
                                        BrownEspresso.copy(alpha = 0.58f)
                                    )
                                )
                            )
                    )

                    // Top bar back button
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 20.dp, vertical = 16.dp)
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(BrownEspresso.copy(alpha = 0.45f))
                            .clickable(onClick = onBackClick)
                            .align(Alignment.TopStart),
                        contentAlignment = Alignment.Center
                    ) {
                        BackArrowGlyph(
                            tint = CreamBackground,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Bottom region & read time pills
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 20.dp, vertical = 16.dp)
                            .align(Alignment.BottomStart),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = CreamBackground.copy(alpha = 0.22f)
                        ) {
                            Text(
                                text = story.region.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = CreamBackground,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = GoldAntique.copy(alpha = 0.28f)
                        ) {
                            Text(
                                text = story.readTime,
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldChampagne,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // Story Title Block
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = story.subtitle.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = story.accent
                    )
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .width(56.dp)
                            .height(2.dp)
                            .background(GoldAntique)
                    )
                }
            }

            // Story Paragraphs
            items(story.paragraphs) { paragraph ->
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 26.sp),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.90f),
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // Reflective Takeaway Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = ArtevaTheme.extendedColors.goldContainer
                    ),
                    border = BorderStroke(1.dp, GoldAntique.copy(alpha = 0.55f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "HERITAGE NOTE",
                            style = MaterialTheme.typography.labelMedium,
                            color = story.accent
                        )
                        Text(
                            text = story.takeaway,
                            style = MaterialTheme.typography.titleMedium,
                            color = ArtevaTheme.extendedColors.onGoldContainer
                        )
                    }
                }
            }

            // CTA to view the full tradition detail page
            item {
                Button(
                    onClick = { onOpenTradition(story.traditionId) },
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = CreamBackground
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .height(52.dp)
                ) {
                    Text(
                        text = "Explore Full Tradition",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StoryReaderScreenPreview() {
    ArtevaTheme {
        StoryReaderScreen(
            story = curatedStories.first(),
            onBackClick = {},
            onOpenTradition = {}
        )
    }
}
