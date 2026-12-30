package com.arteva.folkarts.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.FolkArtTradition
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownCocoa
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaPrimary

enum class MainTab(val label: String) {
    HOME("Home"),
    EXPLORE("Explore"),
    SAVED("Saved"),
    PROFILE("Profile")
}

@Composable
fun MainShellScreen(modifier: Modifier = Modifier) {
    var selectedTab by rememberSaveable { mutableStateOf(MainTab.HOME) }
    var exploreCategory by rememberSaveable { mutableStateOf("All") }
    var selectedTraditionId by rememberSaveable { mutableStateOf<String?>(null) }
    val savedIds = remember { mutableStateListOf("madhubani", "pattachitra") }

    fun toggleSaved(id: String) {
        if (savedIds.contains(id)) savedIds.remove(id) else savedIds.add(id)
    }

    val selectedTradition = remember(selectedTraditionId) {
        curatedTraditions.find { it.id == selectedTraditionId }
    }

    AnimatedContent(
        targetState = selectedTradition,
        transitionSpec = {
            if (targetState != null) {
                (slideInHorizontally(tween(340, easing = FastOutSlowInEasing)) { it / 4 } +
                    fadeIn(tween(300)))
                    .togetherWith(fadeOut(tween(240)))
            } else {
                fadeIn(tween(260))
                    .togetherWith(
                        slideOutHorizontally(tween(300, easing = FastOutSlowInEasing)) { it / 4 } +
                            fadeOut(tween(220))
                    )
            }
        },
        label = "DetailTransition"
    ) { detailTradition ->
        if (detailTradition != null) {
            ArtDetailScreen(
                tradition = detailTradition,
                isSaved = savedIds.contains(detailTradition.id),
                onToggleSaved = { toggleSaved(detailTradition.id) },
                onBackClick = { selectedTraditionId = null }
            )
        } else {
            Scaffold(
                modifier = modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    ArtevaBottomBar(
                        selectedTab = selectedTab,
                        onTabSelected = { selectedTab = it }
                    )
                }
            ) { innerPadding ->
                Crossfade(
                    targetState = selectedTab,
                    animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
                    label = "MainTabCrossfade",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) { tab ->
                    when (tab) {
                        MainTab.HOME -> HomeScreen(
                            savedIds = savedIds,
                            onToggleSaved = ::toggleSaved,
                            onTraditionClick = { selectedTraditionId = it.id },
                            onCategorySelected = { category ->
                                exploreCategory = category
                                selectedTab = MainTab.EXPLORE
                            },
                            onExploreAllClick = {
                                exploreCategory = "All"
                                selectedTab = MainTab.EXPLORE
                            },
                            onProfileClick = { selectedTab = MainTab.PROFILE }
                        )
                        MainTab.EXPLORE -> ExploreScreen(
                            selectedCategory = exploreCategory,
                            onCategorySelected = { exploreCategory = it },
                            savedIds = savedIds,
                            onToggleSaved = ::toggleSaved,
                            onTraditionClick = { selectedTraditionId = it.id }
                        )
                        MainTab.SAVED -> SavedTabContent(
                            savedIds = savedIds,
                            onToggleSaved = ::toggleSaved,
                            onTraditionClick = { selectedTraditionId = it.id },
                            onBrowseClick = {
                                exploreCategory = "All"
                                selectedTab = MainTab.EXPLORE
                            }
                        )
                        MainTab.PROFILE -> ProfileTabContent(
                            savedCount = savedIds.size,
                            traditionsCount = curatedTraditions.size
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ArtevaBottomBar(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit
) {
    Column {
        HorizontalDivider(
            thickness = 1.dp,
            color = ArtevaTheme.extendedColors.cardBorder
        )
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            tonalElevation = 0.dp
        ) {
            MainTab.values().forEach { tab ->
                val isSelected = selectedTab == tab
                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onTabSelected(tab) },
                    icon = {
                        TabIcon(
                            tab = tab,
                            selected = isSelected,
                            tint = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                BrownCocoa
                            }
                        )
                    },
                    label = {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = BrownCocoa,
                        unselectedTextColor = BrownCocoa,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        }
    }
}

@Composable
private fun TabIcon(
    tab: MainTab,
    selected: Boolean,
    tint: Color
) {
    Canvas(modifier = Modifier.size(22.dp)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(
            width = 1.9.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        when (tab) {
            MainTab.HOME -> {
                val house = Path().apply {
                    moveTo(w * 0.14f, h * 0.48f)
                    lineTo(w * 0.50f, h * 0.16f)
                    lineTo(w * 0.86f, h * 0.48f)
                    lineTo(w * 0.80f, h * 0.48f)
                    lineTo(w * 0.80f, h * 0.84f)
                    lineTo(w * 0.20f, h * 0.84f)
                    lineTo(w * 0.20f, h * 0.48f)
                    close()
                }
                if (selected) {
                    drawPath(house, color = tint.copy(alpha = 0.2f))
                }
                drawPath(house, color = tint, style = stroke)
                drawLine(
                    color = tint,
                    start = Offset(w * 0.43f, h * 0.84f),
                    end = Offset(w * 0.43f, h * 0.60f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.57f, h * 0.84f),
                    end = Offset(w * 0.57f, h * 0.60f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = tint,
                    start = Offset(w * 0.43f, h * 0.60f),
                    end = Offset(w * 0.57f, h * 0.60f),
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
            }

            MainTab.EXPLORE -> {
                if (selected) {
                    drawCircle(
                        color = tint.copy(alpha = 0.18f),
                        radius = w * 0.40f,
                        center = Offset(w / 2f, h / 2f)
                    )
                }
                drawCircle(
                    color = tint,
                    radius = w * 0.40f,
                    center = Offset(w / 2f, h / 2f),
                    style = stroke
                )
                val needle = Path().apply {
                    moveTo(w * 0.66f, h * 0.34f)
                    lineTo(w * 0.56f, h * 0.56f)
                    lineTo(w * 0.34f, h * 0.66f)
                    lineTo(w * 0.44f, h * 0.44f)
                    close()
                }
                if (selected) {
                    drawPath(needle, color = tint)
                } else {
                    drawPath(needle, color = tint, style = stroke)
                }
            }

            MainTab.SAVED -> {
                val bookmark = Path().apply {
                    moveTo(w * 0.24f, h * 0.16f)
                    lineTo(w * 0.76f, h * 0.16f)
                    lineTo(w * 0.76f, h * 0.84f)
                    lineTo(w * 0.50f, h * 0.66f)
                    lineTo(w * 0.24f, h * 0.84f)
                    close()
                }
                if (selected) {
                    drawPath(bookmark, color = tint)
                } else {
                    drawPath(bookmark, color = tint, style = stroke)
                }
            }

            MainTab.PROFILE -> {
                if (selected) {
                    drawCircle(
                        color = tint,
                        radius = w * 0.17f,
                        center = Offset(w * 0.50f, h * 0.34f)
                    )
                } else {
                    drawCircle(
                        color = tint,
                        radius = w * 0.17f,
                        center = Offset(w * 0.50f, h * 0.34f),
                        style = stroke
                    )
                }
                val shoulders = Path().apply {
                    moveTo(w * 0.18f, h * 0.82f)
                    cubicTo(
                        w * 0.22f, h * 0.58f,
                        w * 0.78f, h * 0.58f,
                        w * 0.82f, h * 0.82f
                    )
                }
                if (selected) {
                    val filled = Path().apply {
                        addPath(shoulders)
                        close()
                    }
                    drawPath(filled, color = tint)
                } else {
                    drawPath(shoulders, color = tint, style = stroke)
                }
            }
        }
    }
}

@Composable
private fun ExploreTabContent(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    savedIds: List<String>,
    onToggleSaved: (String) -> Unit
) {
    val categories = listOf("All", "Paintings", "Textiles", "Pottery", "Masks")

    val filtered = remember(selectedCategory) {
        if (selectedCategory == "All") {
            curatedTraditions
        } else {
            curatedTraditions.filter { it.category == selectedCategory }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                eyebrow = "DISCOVER BY CRAFT",
                title = "Explore Folk Arts"
            )
        }
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategorySelected(category) },
                        label = {
                            Text(
                                text = category,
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
        items(filtered, key = { it.id }) { tradition ->
            TraditionRowCard(
                tradition = tradition,
                isSaved = savedIds.contains(tradition.id),
                onToggleSaved = { onToggleSaved(tradition.id) }
            )
        }
    }
}

@Composable
private fun SavedTabContent(
    savedIds: List<String>,
    onToggleSaved: (String) -> Unit,
    onTraditionClick: (FolkArtTradition) -> Unit,
    onBrowseClick: () -> Unit
) {
    val savedItems = remember(savedIds.toList()) {
        curatedTraditions.filter { savedIds.contains(it.id) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                eyebrow = "PERSONAL ARCHIVE",
                title = "Saved Traditions"
            )
        }
        if (savedItems.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        FolkMotifArtwork(
                            color = GoldAntique,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "No saved traditions yet",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Bookmark folk art forms while exploring to build your personal heritage collection.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Browse Explore",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clip(MaterialTheme.shapes.small)
                                .clickable(onClick = onBrowseClick)
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        } else {
            items(savedItems, key = { it.id }) { tradition ->
                TraditionRowCard(
                    tradition = tradition,
                    isSaved = true,
                    onToggleSaved = { onToggleSaved(tradition.id) },
                    onClick = { onTraditionClick(tradition) }
                )
            }
        }
    }
}

@Composable
private fun ProfileTabContent(
    savedCount: Int,
    traditionsCount: Int
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            SectionHeader(
                eyebrow = "ARTISAN & COLLECTOR",
                title = "Your Profile"
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(TerracottaPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A",
                            style = MaterialTheme.typography.headlineLarge,
                            color = CreamBackground
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Heritage Explorer",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Collecting stories from living folk arts",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ProfileStatCard(
                    value = savedCount.toString(),
                    label = "Saved",
                    modifier = Modifier.weight(1f)
                )
                ProfileStatCard(
                    value = traditionsCount.toString(),
                    label = "Traditions",
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    ProfileRow(title = "Cultural Theme", value = "Terracotta & Gold")
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = ArtevaTheme.extendedColors.cardBorder
                    )
                    ProfileRow(title = "App Version", value = "1.0.0")
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = ArtevaTheme.extendedColors.cardBorder
                    )
                    ProfileRow(title = "Package", value = "com.arteva.folkarts")
                }
            }
        }
    }
}

@Composable
private fun ProfileStatCard(
    value: String,
    label: String,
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
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ProfileRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SectionHeader(
    eyebrow: String,
    title: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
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
        Spacer(modifier = Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(2.dp)
                .background(ArtevaTheme.extendedColors.gold.copy(alpha = 0.7f))
        )
    }
}

@Composable
internal fun TraditionRowCard(
    tradition: FolkArtTradition,
    isSaved: Boolean,
    onToggleSaved: () -> Unit,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(tradition.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                FolkMotifArtwork(
                    color = tradition.accent,
                    modifier = Modifier.size(32.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = tradition.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${tradition.origin.uppercase()} · ${tradition.category.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = tradition.accent
                )
                Text(
                    text = tradition.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onToggleSaved) {
                TabIcon(
                    tab = MainTab.SAVED,
                    selected = isSaved,
                    tint = if (isSaved) MaterialTheme.colorScheme.primary else BrownCocoa
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainShellScreenPreview() {
    ArtevaTheme {
        MainShellScreen()
    }
}
