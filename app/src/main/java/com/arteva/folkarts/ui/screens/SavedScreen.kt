package com.arteva.folkarts.ui.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.FolkArtTradition
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.FolkArtImage
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaPrimary
import com.arteva.folkarts.ui.theme.rememberAdaptiveColumns

@Composable
fun SavedScreen(
    savedIds: List<String>,
    onToggleSaved: (String) -> Unit,
    onClearAll: () -> Unit,
    onTraditionClick: (FolkArtTradition) -> Unit,
    onBrowseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val savedItems = remember(savedIds.toList()) {
        curatedTraditions.filter { savedIds.contains(it.id) }
    }

    val availableCategories = remember(savedItems) {
        listOf("All") + savedItems.map { it.category }.distinct().sorted()
    }
    var selectedCategory by rememberSaveable { mutableStateOf("All") }
    val columns = rememberAdaptiveColumns()

    // Fall back to "All" if the previously filtered category becomes empty
    val effectiveCategory = if (availableCategories.contains(selectedCategory)) selectedCategory else "All"
    val displayedItems = remember(savedItems, effectiveCategory) {
        if (effectiveCategory == "All") {
            savedItems
        } else {
            savedItems.filter { it.category == effectiveCategory }
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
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
                            text = ArtevaTheme.strings.personalArchive,
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldAntique
                        )
                    }
                    Text(
                        text = ArtevaTheme.strings.savedCollection,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                if (savedItems.isNotEmpty()) {
                    Text(
                        text = ArtevaTheme.strings.clearAll,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.small)
                            .clickable(onClick = onClearAll)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        if (savedItems.isEmpty()) {
            item {
                SavedEmptyState(
                    onBrowseClick = onBrowseClick,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // Helpful quick-start suggestions below empty state
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = ArtevaTheme.strings.popularStart,
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldAntique
                    )
                    curatedTraditions.take(2).forEach { suggestion ->
                        TraditionRowCard(
                            tradition = suggestion,
                            isSaved = false,
                            onToggleSaved = { onToggleSaved(suggestion.id) },
                            onClick = { onTraditionClick(suggestion) }
                        )
                    }
                }
            }
        } else {
            // Warm summary banner
            item {
                val categoryCount = savedItems.map { it.category }.distinct().size
                val regionCount = savedItems.map { it.origin }.distinct().size
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        TerracottaPrimary.copy(alpha = 0.08f),
                                        GoldAntique.copy(alpha = 0.10f)
                                    )
                                )
                            )
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ArchiveStatItem(value = savedItems.size.toString(), label = ArtevaTheme.strings.savedLabel)
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(ArtevaTheme.extendedColors.cardBorder)
                        )
                        ArchiveStatItem(value = categoryCount.toString(), label = ArtevaTheme.strings.categoriesLabel)
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .height(28.dp)
                                .background(ArtevaTheme.extendedColors.cardBorder)
                        )
                        ArchiveStatItem(value = regionCount.toString(), label = ArtevaTheme.strings.regionsLabel)
                    }
                }
            }

            // Filter chips for saved categories (shown when multiple categories exist)
            if (availableCategories.size > 2) {
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(availableCategories) { category ->
                            val isSelected = effectiveCategory == category
                            val count = if (category == "All") {
                                savedItems.size
                            } else {
                                savedItems.count { it.category == category }
                            }
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedCategory = category },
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
                                    selected = isSelected,
                                    borderColor = ArtevaTheme.extendedColors.cardBorder,
                                    selectedBorderColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }
            }

            // Adaptive Illustrated Collection Grid
            val rows = displayedItems.chunked(columns)
            items(rows) { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { tradition ->
                        SavedCollectionCard(
                            tradition = tradition,
                            onRemove = { onToggleSaved(tradition.id) },
                            onClick = { onTraditionClick(tradition) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat((columns - rowItems.size).coerceAtLeast(0)) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ArchiveStatItem(
    value: String,
    label: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SavedCollectionCard(
    tradition: FolkArtTradition,
    onRemove: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            ) {
                FolkArtImage(
                    imageUrl = tradition.imageUrl,
                    fallbackRes = tradition.imageRes,
                    contentDescription = "${tradition.title} photograph",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    BrownEspresso.copy(alpha = 0.34f),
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
                        .padding(10.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = tradition.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = CreamBackground,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(BrownEspresso.copy(alpha = 0.50f))
                        .clickable(onClick = onRemove)
                        .align(Alignment.TopEnd),
                    contentAlignment = Alignment.Center
                ) {
                    ExploreBookmarkIcon(
                        selected = true,
                        tint = GoldChampagne,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = tradition.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = tradition.origin.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = tradition.accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(1.5.dp)
                        .background(GoldAntique.copy(alpha = 0.7f))
                )
                Text(
                    text = ArtevaTheme.strings.remove,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.extraSmall)
                        .clickable(onClick = onRemove)
                        .padding(top = 4.dp, end = 6.dp, bottom = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun SavedEmptyState(
    onBrowseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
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
                            GoldAntique.copy(alpha = 0.08f)
                        )
                    )
                )
                .padding(horizontal = 24.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            EmptyArchiveIllustration(modifier = Modifier.size(120.dp))

            Text(
                text = ArtevaTheme.strings.emptySavedTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = ArtevaTheme.strings.emptySavedBody,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onBrowseClick,
                shape = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = CreamBackground
                ),
                contentPadding = PaddingValues(horizontal = 28.dp, vertical = 14.dp)
            ) {
                Text(
                    text = ArtevaTheme.strings.exploreFolkArtsCta,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun EmptyArchiveIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)

        // Warm circular aura
        drawCircle(
            color = TerracottaPrimary.copy(alpha = 0.12f),
            radius = w * 0.46f,
            center = center
        )
        drawCircle(
            color = GoldAntique.copy(alpha = 0.45f),
            radius = w * 0.39f,
            center = center,
            style = Stroke(width = 1.6.dp.toPx())
        )

        // Ornamental diamond frame
        val diamond = Path().apply {
            moveTo(center.x, h * 0.14f)
            lineTo(w * 0.86f, center.y)
            lineTo(center.x, h * 0.86f)
            lineTo(w * 0.14f, center.y)
            close()
        }
        drawPath(
            path = diamond,
            color = GoldAntique.copy(alpha = 0.7f),
            style = Stroke(width = 1.8.dp.toPx(), join = StrokeJoin.Round)
        )

        // Bookmark silhouette centered inside
        val bookmark = Path().apply {
            moveTo(w * 0.36f, h * 0.30f)
            lineTo(w * 0.64f, h * 0.30f)
            lineTo(w * 0.64f, h * 0.72f)
            lineTo(center.x, h * 0.59f)
            lineTo(w * 0.36f, h * 0.72f)
            close()
        }
        drawPath(path = bookmark, color = TerracottaPrimary.copy(alpha = 0.18f))
        drawPath(
            path = bookmark,
            color = TerracottaPrimary,
            style = Stroke(
                width = 2.4.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SavedScreenPreview() {
    ArtevaTheme {
        SavedScreen(
            savedIds = listOf("kolam", "madhubani", "pattachitra"),
            onToggleSaved = {},
            onClearAll = {},
            onTraditionClick = {},
            onBrowseClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun SavedScreenEmptyPreview() {
    ArtevaTheme {
        SavedScreen(
            savedIds = emptyList(),
            onToggleSaved = {},
            onClearAll = {},
            onTraditionClick = {},
            onBrowseClick = {}
        )
    }
}
