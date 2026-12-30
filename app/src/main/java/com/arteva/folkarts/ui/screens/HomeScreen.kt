package com.arteva.folkarts.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.FolkArtCategory
import com.arteva.folkarts.data.FolkArtStory
import com.arteva.folkarts.data.FolkArtTradition
import com.arteva.folkarts.data.artevaCategories
import com.arteva.folkarts.data.culturalFacts
import com.arteva.folkarts.data.curatedStories
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.data.filterTraditions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownCocoa
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.FolkArtImage
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaPrimary
import com.arteva.folkarts.ui.theme.rememberAdaptiveColumns

@Composable
fun HomeScreen(
    savedIds: List<String>,
    onToggleSaved: (String) -> Unit,
    onTraditionClick: (FolkArtTradition) -> Unit,
    onStoryClick: (FolkArtStory) -> Unit = {},
    onLearnClick: () -> Unit = {},
    onQuizClick: () -> Unit = {},
    onCategorySelected: (String) -> Unit,
    onExploreAllClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var searchCategory by rememberSaveable { mutableStateOf("All") }
    val searchCategories = remember { listOf("All") + artevaCategories.map { it.name } }
    val quickSuggestions = remember {
        listOf("Painting", "Dance", "Music", "Crafts", "Storytelling", "Traditional Performance")
    }

    val matchingTraditions = remember(searchQuery, searchCategory) {
        filterTraditions(
            traditions = curatedTraditions,
            query = searchQuery,
            category = searchCategory
        )
    }

    val isSearching = searchQuery.isNotBlank() || searchCategory != "All"

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // 1. Welcome Header
        item {
            WelcomeHeader(
                onProfileClick = onProfileClick,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        // 2. Search Bar
        item {
            HeritageSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onClear = {
                    searchQuery = ""
                    searchCategory = "All"
                },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        if (isSearching) {
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(searchCategories) { category ->
                        val selected = searchCategory == category
                        val count = filterTraditions(curatedTraditions, searchQuery, category).size
                        FilterChip(
                            selected = selected,
                            onClick = { searchCategory = category },
                            label = {
                                Text(
                                    text = "$category ($count)",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = CreamBackground,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = ArtevaTheme.extendedColors.cardBorder,
                                selectedBorderColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${ArtevaTheme.strings.instantResults} (${matchingTraditions.size})",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = ArtevaTheme.strings.reset,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.small)
                            .clickable {
                                searchQuery = ""
                                searchCategory = "All"
                            }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            if (matchingTraditions.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FolkMotifArtwork(
                                color = GoldAntique,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "No matching traditions",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Try tapping a quick suggestion:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(quickSuggestions) { suggestion ->
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.background,
                                        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .clickable {
                                                searchQuery = suggestion
                                                searchCategory = "All"
                                            }
                                    ) {
                                        Text(
                                            text = suggestion,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                items(matchingTraditions, key = { it.id }) { tradition ->
                    TraditionRowCard(
                        tradition = tradition,
                        isSaved = savedIds.contains(tradition.id),
                        onToggleSaved = { onToggleSaved(tradition.id) },
                        onClick = { onTraditionClick(tradition) },
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }
            }
        } else {
            // 3. Featured Spotlight Banner
            item {
                SpotlightHeroBanner(
                    onExploreClick = onExploreAllClick,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // 4. Featured Folk Arts Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    HomeSectionHeader(
                        eyebrow = ArtevaTheme.strings.curatedCollection,
                        title = ArtevaTheme.strings.featuredFolkArts,
                        actionLabel = ArtevaTheme.strings.seeAll,
                        onActionClick = onExploreAllClick,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(curatedTraditions.take(6), key = { it.id }) { tradition ->
                            FeaturedArtCard(
                                tradition = tradition,
                                isSaved = savedIds.contains(tradition.id),
                                onToggleSaved = { onToggleSaved(tradition.id) },
                                onClick = { onTraditionClick(tradition) }
                            )
                        }
                    }
                }
            }

            // 5. Heritage Short Stories Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    HomeSectionHeader(
                        eyebrow = ArtevaTheme.strings.behindTheTradition,
                        title = ArtevaTheme.strings.heritageStories,
                        actionLabel = null,
                        onActionClick = null,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(curatedStories, key = { it.id }) { story ->
                            StoryPreviewCard(
                                story = story,
                                onClick = { onStoryClick(story) }
                            )
                        }
                    }
                }
            }

            // 6. Learn & Cultural Fact Spotlight
            item {
                LearnFactSpotlightCard(
                    onOpenGuideClick = onLearnClick,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // 7. Interactive Folk Art Quiz Card
            item {
                QuizPromoCard(
                    onStartQuiz = onQuizClick,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // 8. Category Cards Grid (2 x 3)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    HomeSectionHeader(
                        eyebrow = ArtevaTheme.strings.browseByCraft,
                        title = ArtevaTheme.strings.categories,
                        actionLabel = null,
                        onActionClick = null
                    )

                    val categoryColumns = rememberAdaptiveColumns().coerceAtMost(3)
                    artevaCategories.chunked(categoryColumns).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { category ->
                                val count = filterTraditions(curatedTraditions, "", category.name).size
                                CategoryCard(
                                    category = category,
                                    count = count,
                                    onClick = { onCategorySelected(category.name) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            repeat((categoryColumns - rowItems.size).coerceAtLeast(0)) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeHeader(
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(18.dp)
                        .height(2.dp)
                        .background(GoldAntique)
                )
                Text(
                    text = ArtevaTheme.strings.welcomeEyebrow,
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAntique
                )
            }
            Text(
                text = ArtevaTheme.strings.welcomeTitle,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = ArtevaTheme.strings.welcomeSubtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Subtle avatar button to jump to Profile
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(TerracottaPrimary)
                .clickable(onClick = onProfileClick),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "A",
                style = MaterialTheme.typography.titleLarge,
                color = CreamBackground
            )
        }
    }
}

@Composable
internal fun HeritageSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        shape = MaterialTheme.shapes.large,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        placeholder = {
            Text(
                text = ArtevaTheme.strings.searchPlaceholder,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f)
            )
        },
        leadingIcon = {
            SearchGlyph(
                tint = if (query.isNotEmpty()) TerracottaPrimary else BrownCocoa,
                modifier = Modifier.size(20.dp)
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClear) {
                    CloseGlyph(
                        tint = BrownCocoa,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = ArtevaTheme.extendedColors.cardBorder,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
private fun SpotlightHeroBanner(
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extended = ArtevaTheme.extendedColors
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        shadowElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(extended.heroStart, extended.heroEnd)
                    )
                )
                .padding(22.dp)
        ) {
            FolkMotifArtwork(
                color = extended.gold.copy(alpha = 0.25f),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(124.dp)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(0.78f)
            ) {
                Text(
                    text = "FEATURED STORY",
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldChampagne
                )
                Text(
                    text = "Madhubani Heritage",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreamBackground
                )
                Text(
                    text = "Natural pigments, sacred geometry, and stories painted with bamboo nibs.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreamBackground.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Surface(
                    shape = CircleShape,
                    color = CreamBackground,
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(onClick = onExploreClick)
                ) {
                    Text(
                        text = "Explore Collection",
                        style = MaterialTheme.typography.labelLarge,
                        color = BrownEspresso,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FeaturedArtCard(
    tradition: FolkArtTradition,
    isSaved: Boolean,
    onToggleSaved: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(236.dp)
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            // Illustrated image header area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            ) {
                FolkArtImage(
                    imageUrl = tradition.imageUrl,
                    fallbackRes = tradition.imageRes,
                    contentDescription = "${tradition.title} folk art photograph",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    BrownEspresso.copy(alpha = 0.35f),
                                    Color.Transparent,
                                    BrownEspresso.copy(alpha = 0.25f)
                                )
                            )
                        )
                )

                Surface(
                    shape = CircleShape,
                    color = BrownEspresso.copy(alpha = 0.45f),
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = tradition.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = CreamBackground,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .padding(12.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(BrownEspresso.copy(alpha = 0.45f))
                        .clickable(onClick = onToggleSaved)
                        .align(Alignment.TopEnd),
                    contentAlignment = Alignment.Center
                ) {
                    BookmarkMiniIcon(
                        selected = isSaved,
                        tint = if (isSaved) GoldChampagne else CreamBackground,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // Editorial text content
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = tradition.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = tradition.origin.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = tradition.accent
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = tradition.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun StoryPreviewCard(
    story: FolkArtStory,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(268.dp)
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = story.accent.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = story.region.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = story.accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = story.readTime,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = story.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = story.teaser,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(1.5.dp)
                    .background(GoldAntique)
            )
            Text(
                text = ArtevaTheme.strings.readStory,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun LearnFactSpotlightCard(
    onOpenGuideClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var factIndex by rememberSaveable { mutableStateOf(0) }
    val currentFact = culturalFacts[factIndex % culturalFacts.size]

    Card(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = ArtevaTheme.extendedColors.goldContainer
        ),
        border = BorderStroke(1.dp, GoldAntique.copy(alpha = 0.55f)),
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
                Text(
                    text = ArtevaTheme.strings.didYouKnow,
                    style = MaterialTheme.typography.labelMedium,
                    color = currentFact.accent
                )
                Text(
                    text = "${factIndex % culturalFacts.size + 1}/${culturalFacts.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ArtevaTheme.extendedColors.onGoldContainer.copy(alpha = 0.7f)
                )
            }

            Text(
                text = currentFact.fact,
                style = MaterialTheme.typography.bodyMedium,
                color = ArtevaTheme.extendedColors.onGoldContainer
            )

            Text(
                text = "${currentFact.tradition} · ${currentFact.region}",
                style = MaterialTheme.typography.labelSmall,
                color = currentFact.accent
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ArtevaTheme.strings.nextFact,
                    style = MaterialTheme.typography.labelLarge,
                    color = ArtevaTheme.extendedColors.onGoldContainer,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.small)
                        .clickable { factIndex = (factIndex + 1) % culturalFacts.size }
                        .padding(vertical = 4.dp, horizontal = 4.dp)
                )
                Surface(
                    shape = CircleShape,
                    color = BrownEspresso,
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(onClick = onOpenGuideClick)
                ) {
                    Text(
                        text = ArtevaTheme.strings.openLearningGuide,
                        style = MaterialTheme.typography.labelMedium,
                        color = CreamBackground,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizPromoCard(
    onStartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onStartQuiz),
        shape = MaterialTheme.shapes.large,
        color = BrownEspresso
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
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = ArtevaTheme.strings.testKnowledge,
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldChampagne
                )
                Text(
                    text = ArtevaTheme.strings.folkArtQuiz,
                    style = MaterialTheme.typography.headlineSmall,
                    color = CreamBackground
                )
                Text(
                    text = ArtevaTheme.strings.quizCardSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = CreamBackground.copy(alpha = 0.82f)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Surface(
                shape = CircleShape,
                color = TerracottaPrimary
            ) {
                Text(
                    text = ArtevaTheme.strings.play,
                    style = MaterialTheme.typography.labelLarge,
                    color = CreamBackground,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(
    category: FolkArtCategory,
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            category.accent.copy(alpha = 0.08f)
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(category.accent.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    CategoryGlyph(
                        name = category.name,
                        tint = category.accent,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Text(
                    text = "$count ${if (count == 1) "art" else "arts"}",
                    style = MaterialTheme.typography.labelSmall,
                    color = category.accent
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun HomeSectionHeader(
    eyebrow: String,
    title: String,
    actionLabel: String?,
    onActionClick: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelMedium,
                color = ArtevaTheme.extendedColors.gold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (actionLabel != null && onActionClick != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(MaterialTheme.shapes.small)
                    .clickable(onClick = onActionClick)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun SearchGlyph(tint: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val stroke = Stroke(width = 1.9.dp.toPx(), cap = StrokeCap.Round)
        drawCircle(
            color = tint,
            radius = size.minDimension * 0.34f,
            center = Offset(size.width * 0.44f, size.height * 0.44f),
            style = stroke
        )
        drawLine(
            color = tint,
            start = Offset(size.width * 0.68f, size.height * 0.68f),
            end = Offset(size.width * 0.90f, size.height * 0.90f),
            strokeWidth = stroke.width,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun CloseGlyph(tint: Color, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeWidth = 1.9.dp.toPx()
        drawLine(
            color = tint,
            start = Offset(size.width * 0.2f, size.height * 0.2f),
            end = Offset(size.width * 0.8f, size.height * 0.8f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(size.width * 0.8f, size.height * 0.2f),
            end = Offset(size.width * 0.2f, size.height * 0.8f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun BookmarkMiniIcon(
    selected: Boolean,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.20f, h * 0.12f)
            lineTo(w * 0.80f, h * 0.12f)
            lineTo(w * 0.80f, h * 0.88f)
            lineTo(w * 0.50f, h * 0.67f)
            lineTo(w * 0.20f, h * 0.88f)
            close()
        }
        if (selected) {
            drawPath(path, color = tint)
        } else {
            drawPath(
                path,
                color = tint,
                style = Stroke(width = 1.7.dp.toPx(), join = StrokeJoin.Round)
            )
        }
    }
}

@Composable
private fun CategoryGlyph(
    name: String,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.9.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        when (name) {
            "Painting", "Paintings" -> {
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.16f, h * 0.18f),
                    size = Size(w * 0.68f, h * 0.64f),
                    cornerRadius = CornerRadius(4.dp.toPx()),
                    style = stroke
                )
                val hill = Path().apply {
                    moveTo(w * 0.22f, h * 0.72f)
                    lineTo(w * 0.44f, h * 0.46f)
                    lineTo(w * 0.62f, h * 0.64f)
                    lineTo(w * 0.78f, h * 0.52f)
                }
                drawPath(hill, color = tint, style = stroke)
                drawCircle(color = tint, radius = w * 0.06f, center = Offset(w * 0.66f, h * 0.34f))
            }
            "Dance" -> {
                val wave1 = Path().apply {
                    moveTo(w * 0.18f, h * 0.68f)
                    cubicTo(w * 0.36f, h * 0.18f, w * 0.64f, h * 0.82f, w * 0.82f, h * 0.32f)
                }
                drawPath(wave1, color = tint, style = stroke)
                drawCircle(color = tint, radius = w * 0.08f, center = Offset(w * 0.50f, h * 0.24f))
            }
            "Music" -> {
                // Frame drum & pulse ring
                drawCircle(
                    color = tint,
                    radius = w * 0.30f,
                    center = Offset(w / 2f, h / 2f),
                    style = stroke
                )
                drawCircle(
                    color = tint,
                    radius = w * 0.10f,
                    center = Offset(w / 2f, h / 2f)
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.22f, h * 0.78f),
                    end = Offset(w * 0.78f, h * 0.22f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
            }
            "Crafts" -> {
                val pot = Path().apply {
                    moveTo(w * 0.36f, h * 0.22f)
                    lineTo(w * 0.64f, h * 0.22f)
                    lineTo(w * 0.59f, h * 0.34f)
                    cubicTo(w * 0.80f, h * 0.46f, w * 0.78f, h * 0.78f, w * 0.58f, h * 0.82f)
                    lineTo(w * 0.42f, h * 0.82f)
                    cubicTo(w * 0.22f, h * 0.78f, w * 0.20f, h * 0.46f, w * 0.41f, h * 0.34f)
                    close()
                }
                drawPath(pot, color = tint, style = stroke)
                drawLine(
                    color = tint,
                    start = Offset(w * 0.30f, h * 0.58f),
                    end = Offset(w * 0.70f, h * 0.58f),
                    strokeWidth = 1.6.dp.toPx()
                )
            }
            "Storytelling" -> {
                // Open scroll / chronicle lines
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.20f, h * 0.16f),
                    size = Size(w * 0.60f, h * 0.68f),
                    cornerRadius = CornerRadius(4.dp.toPx()),
                    style = stroke
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.32f, h * 0.36f),
                    end = Offset(w * 0.68f, h * 0.36f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.32f, h * 0.52f),
                    end = Offset(w * 0.68f, h * 0.52f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.32f, h * 0.68f),
                    end = Offset(w * 0.54f, h * 0.68f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
            }
            "Traditional Performance" -> {
                val crown = Path().apply {
                    moveTo(w * 0.20f, h * 0.72f)
                    lineTo(w * 0.18f, h * 0.36f)
                    lineTo(w * 0.36f, h * 0.50f)
                    lineTo(w * 0.50f, h * 0.22f)
                    lineTo(w * 0.64f, h * 0.50f)
                    lineTo(w * 0.82f, h * 0.36f)
                    lineTo(w * 0.80f, h * 0.72f)
                    close()
                }
                drawPath(crown, color = tint, style = stroke)
            }
            "Textiles" -> {
                for (i in 0..2) {
                    val y = h * (0.28f + i * 0.22f)
                    drawLine(
                        color = tint,
                        start = Offset(w * 0.18f, y),
                        end = Offset(w * 0.82f, y),
                        strokeWidth = stroke.width,
                        cap = StrokeCap.Round
                    )
                    val x = w * (0.28f + i * 0.22f)
                    drawLine(
                        color = tint,
                        start = Offset(x, h * 0.18f),
                        end = Offset(x, h * 0.82f),
                        strokeWidth = stroke.width,
                        cap = StrokeCap.Round
                    )
                }
            }
            "Pottery" -> {
                val pot = Path().apply {
                    moveTo(w * 0.36f, h * 0.22f)
                    lineTo(w * 0.64f, h * 0.22f)
                    lineTo(w * 0.59f, h * 0.34f)
                    cubicTo(w * 0.80f, h * 0.46f, w * 0.78f, h * 0.78f, w * 0.58f, h * 0.82f)
                    lineTo(w * 0.42f, h * 0.82f)
                    cubicTo(w * 0.22f, h * 0.78f, w * 0.20f, h * 0.46f, w * 0.41f, h * 0.34f)
                    close()
                }
                drawPath(pot, color = tint, style = stroke)
                drawLine(
                    color = tint,
                    start = Offset(w * 0.30f, h * 0.58f),
                    end = Offset(w * 0.70f, h * 0.58f),
                    strokeWidth = 1.6.dp.toPx()
                )
            }
            else -> {
                // Masks
                val mask = Path().apply {
                    moveTo(w * 0.22f, h * 0.22f)
                    lineTo(w * 0.78f, h * 0.22f)
                    lineTo(w * 0.78f, h * 0.54f)
                    cubicTo(w * 0.78f, h * 0.74f, w * 0.50f, h * 0.84f, w * 0.50f, h * 0.84f)
                    cubicTo(w * 0.50f, h * 0.84f, w * 0.22f, h * 0.74f, w * 0.22f, h * 0.54f)
                    close()
                }
                drawPath(mask, color = tint, style = stroke)
                drawCircle(color = tint, radius = w * 0.055f, center = Offset(w * 0.39f, h * 0.44f))
                drawCircle(color = tint, radius = w * 0.055f, center = Offset(w * 0.61f, h * 0.44f))
                drawLine(
                    color = tint,
                    start = Offset(w * 0.40f, h * 0.62f),
                    end = Offset(w * 0.60f, h * 0.62f),
                    strokeWidth = 1.6.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
internal fun FolkMotifArtwork(
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val outerDiamond = Path().apply {
            moveTo(w / 2f, 0f)
            lineTo(w, h / 2f)
            lineTo(w / 2f, h)
            lineTo(0f, h / 2f)
            close()
        }
        val innerDiamond = Path().apply {
            moveTo(w / 2f, h * 0.2f)
            lineTo(w * 0.8f, h / 2f)
            lineTo(w / 2f, h * 0.8f)
            lineTo(w * 0.2f, h / 2f)
            close()
        }
        drawPath(
            path = outerDiamond,
            color = color,
            style = Stroke(width = w * 0.045f)
        )
        drawPath(path = innerDiamond, color = color.copy(alpha = 0.75f))
        drawCircle(
            color = color,
            radius = w * 0.08f,
            center = Offset(w / 2f, h / 2f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    ArtevaTheme {
        HomeScreen(
            savedIds = listOf("madhubani"),
            onToggleSaved = {},
            onTraditionClick = {},
            onCategorySelected = {},
            onExploreAllClick = {},
            onProfileClick = {}
        )
    }
}
