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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.FolkArtTradition
import com.arteva.folkarts.data.artevaCategories
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.data.filterTraditions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.FolkArtImage
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary
import com.arteva.folkarts.ui.theme.rememberAdaptiveColumns

@Composable
fun ExploreScreen(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    savedIds: List<String>,
    onToggleSaved: (String) -> Unit,
    onTraditionClick: (FolkArtTradition) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val categories = remember { listOf("All") + artevaCategories.map { it.name } }
    val columns = rememberAdaptiveColumns()

    val filteredTraditions = remember(selectedCategory, searchQuery) {
        filterTraditions(
            traditions = curatedTraditions,
            query = searchQuery,
            category = selectedCategory
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Header with live count badge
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
                            text = ArtevaTheme.strings.discoveryArchive,
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldAntique
                        )
                    }
                    Text(
                        text = ArtevaTheme.strings.exploreTitle,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder)
                ) {
                    Text(
                        text = "${filteredTraditions.size} found",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Search Bar
        item {
            HeritageSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onClear = { searchQuery = "" },
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        // Category Filter Chips
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    val isSelected = selectedCategory == category
                    val count = remember(searchQuery, category) {
                        filterTraditions(curatedTraditions, searchQuery, category).size
                    }
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategorySelected(category) },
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

        // Empty state or 2-column Image Card Grid
        if (filteredTraditions.isEmpty()) {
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
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        FolkMotifArtwork(
                            color = GoldAntique,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "No folk arts match your filter",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Try clearing your search or choosing another craft category.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Reset Filters",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .clip(MaterialTheme.shapes.small)
                                .clickable {
                                    searchQuery = ""
                                    onCategorySelected("All")
                                }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        } else {
            val rows = filteredTraditions.chunked(columns)
            items(rows) { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { tradition ->
                        DiscoveryImageCard(
                            tradition = tradition,
                            isSaved = savedIds.contains(tradition.id),
                            onToggleSaved = { onToggleSaved(tradition.id) },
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
private fun DiscoveryImageCard(
    tradition: FolkArtTradition,
    isSaved: Boolean,
    onToggleSaved: () -> Unit,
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
            // Illustrated image banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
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
                                    BrownEspresso.copy(alpha = 0.36f),
                                    Color.Transparent,
                                    BrownEspresso.copy(alpha = 0.22f)
                                )
                            )
                        )
                )

                // Category badge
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

                // Bookmark circle
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(BrownEspresso.copy(alpha = 0.48f))
                        .clickable(onClick = onToggleSaved)
                        .align(Alignment.TopEnd),
                    contentAlignment = Alignment.Center
                ) {
                    ExploreBookmarkIcon(
                        selected = isSaved,
                        tint = if (isSaved) GoldChampagne else CreamBackground,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            // Text content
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
                Spacer(modifier = Modifier.height(1.dp))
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
internal fun TraditionIllustration(
    id: String,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w / 2f, h / 2f)
        val stroke = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        when (id) {
            "kolam" -> {
                // Classic pulli kolam dot-grid loops
                val loop = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                for (i in 0 until 4) {
                    rotate(degrees = i * 90f, pivot = center) {
                        val petal = Path().apply {
                            moveTo(center.x - w * 0.16f, center.y)
                            cubicTo(
                                center.x - w * 0.22f, center.y - h * 0.42f,
                                center.x + w * 0.22f, center.y - h * 0.42f,
                                center.x + w * 0.16f, center.y
                            )
                        }
                        drawPath(petal, color = CreamBackground.copy(alpha = 0.92f), style = loop)
                        drawCircle(
                            color = GoldChampagne,
                            radius = w * 0.036f,
                            center = Offset(center.x, center.y - h * 0.22f)
                        )
                    }
                }
                drawCircle(color = GoldChampagne, radius = w * 0.055f, center = center)
                drawCircle(
                    color = CreamBackground.copy(alpha = 0.45f),
                    radius = w * 0.43f,
                    center = center,
                    style = Stroke(width = 1.2.dp.toPx())
                )
            }

            "therukoothu" -> {
                // Ornate theatrical crown & stage arch
                val crown = Path().apply {
                    moveTo(w * 0.22f, h * 0.66f)
                    lineTo(w * 0.18f, h * 0.36f)
                    lineTo(w * 0.34f, h * 0.48f)
                    lineTo(w * 0.50f, h * 0.18f)
                    lineTo(w * 0.66f, h * 0.48f)
                    lineTo(w * 0.82f, h * 0.36f)
                    lineTo(w * 0.78f, h * 0.66f)
                    close()
                }
                drawPath(crown, color = CreamBackground.copy(alpha = 0.22f))
                drawPath(crown, color = GoldChampagne, style = stroke)
                drawRoundRect(
                    color = CreamBackground.copy(alpha = 0.9f),
                    topLeft = Offset(w * 0.22f, h * 0.66f),
                    size = Size(w * 0.56f, h * 0.10f),
                    cornerRadius = CornerRadius(6.dp.toPx())
                )
                drawCircle(color = CreamBackground, radius = w * 0.048f, center = Offset(w * 0.50f, h * 0.48f))
            }

            "karagattam" -> {
                // Decorated balanced pot atop graceful arch base
                val baseArc = Path().apply {
                    moveTo(w * 0.24f, h * 0.82f)
                    cubicTo(w * 0.38f, h * 0.66f, w * 0.62f, h * 0.66f, w * 0.76f, h * 0.82f)
                }
                drawPath(baseArc, color = CreamBackground.copy(alpha = 0.85f), style = stroke)
                // Earthen karagam pot
                drawCircle(
                    color = CreamBackground.copy(alpha = 0.22f),
                    radius = w * 0.20f,
                    center = Offset(center.x, h * 0.52f)
                )
                drawCircle(
                    color = CreamBackground,
                    radius = w * 0.20f,
                    center = Offset(center.x, h * 0.52f),
                    style = stroke
                )
                // Tiered floral crown on top of pot
                val spire = Path().apply {
                    moveTo(w * 0.50f, h * 0.14f)
                    lineTo(w * 0.60f, h * 0.34f)
                    lineTo(w * 0.40f, h * 0.34f)
                    close()
                }
                drawPath(spire, color = GoldChampagne)
                drawLine(
                    color = GoldChampagne,
                    start = Offset(w * 0.32f, h * 0.52f),
                    end = Offset(w * 0.68f, h * 0.52f),
                    strokeWidth = 2.dp.toPx()
                )
            }

            "oyilattam" -> {
                // Flowing crossed silk scarf ribbons
                val ribbon1 = Path().apply {
                    moveTo(w * 0.14f, h * 0.70f)
                    cubicTo(w * 0.34f, h * 0.18f, w * 0.66f, h * 0.82f, w * 0.86f, h * 0.30f)
                }
                val ribbon2 = Path().apply {
                    moveTo(w * 0.14f, h * 0.32f)
                    cubicTo(w * 0.36f, h * 0.82f, w * 0.64f, h * 0.18f, w * 0.86f, h * 0.68f)
                }
                drawPath(
                    ribbon1,
                    color = CreamBackground.copy(alpha = 0.92f),
                    style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round)
                )
                drawPath(
                    ribbon2,
                    color = GoldChampagne,
                    style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
                )
                drawCircle(color = CreamBackground, radius = w * 0.055f, center = center)
            }

            "thappattam" -> {
                // Parai frame drum with tension rings & drumsticks
                drawCircle(
                    color = CreamBackground.copy(alpha = 0.22f),
                    radius = w * 0.34f,
                    center = center
                )
                drawCircle(
                    color = CreamBackground,
                    radius = w * 0.34f,
                    center = center,
                    style = stroke
                )
                drawCircle(
                    color = GoldChampagne,
                    radius = w * 0.22f,
                    center = center,
                    style = Stroke(width = 1.6.dp.toPx())
                )
                // Crossed drumsticks
                drawLine(
                    color = GoldChampagne,
                    start = Offset(w * 0.22f, h * 0.80f),
                    end = Offset(w * 0.78f, h * 0.22f),
                    strokeWidth = 2.4.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = CreamBackground,
                    start = Offset(w * 0.22f, h * 0.22f),
                    end = Offset(w * 0.78f, h * 0.80f),
                    strokeWidth = 2.4.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }

            "madhubani" -> {
                // Concentric lotus mandala
                drawCircle(color = GoldChampagne.copy(alpha = 0.35f), radius = w * 0.44f, center = center, style = stroke)
                for (i in 0 until 8) {
                    rotate(degrees = i * 45f, pivot = center) {
                        val petal = Path().apply {
                            moveTo(center.x, center.y - w * 0.40f)
                            cubicTo(
                                center.x + w * 0.14f, center.y - w * 0.24f,
                                center.x + w * 0.10f, center.y - w * 0.10f,
                                center.x, center.y
                            )
                            cubicTo(
                                center.x - w * 0.10f, center.y - w * 0.10f,
                                center.x - w * 0.14f, center.y - w * 0.24f,
                                center.x, center.y - w * 0.40f
                            )
                            close()
                        }
                        drawPath(petal, color = CreamBackground.copy(alpha = 0.22f))
                        drawPath(petal, color = GoldChampagne.copy(alpha = 0.85f), style = Stroke(width = 1.2.dp.toPx()))
                    }
                }
                drawCircle(color = GoldChampagne, radius = w * 0.09f, center = center)
            }

            "warli" -> {
                // Rhythmic harvest circle of Warli triangles
                drawCircle(color = CreamBackground.copy(alpha = 0.7f), radius = w * 0.38f, center = center, style = stroke)
                drawCircle(color = GoldChampagne.copy(alpha = 0.6f), radius = w * 0.18f, center = center, style = stroke)
                for (i in 0 until 6) {
                    rotate(degrees = i * 60f, pivot = center) {
                        val fig = Path().apply {
                            moveTo(center.x, center.y - w * 0.30f)
                            lineTo(center.x + w * 0.08f, center.y - w * 0.19f)
                            lineTo(center.x - w * 0.08f, center.y - w * 0.19f)
                            close()
                        }
                        drawPath(fig, color = CreamBackground.copy(alpha = 0.9f))
                        drawCircle(
                            color = CreamBackground,
                            radius = w * 0.032f,
                            center = Offset(center.x, center.y - w * 0.33f)
                        )
                    }
                }
                drawCircle(color = GoldChampagne, radius = w * 0.055f, center = center)
            }

            "pattachitra" -> {
                // Ornate scroll arch & sun medallion
                val arch = Path().apply {
                    moveTo(w * 0.20f, h * 0.84f)
                    lineTo(w * 0.20f, h * 0.42f)
                    cubicTo(w * 0.20f, h * 0.16f, w * 0.50f, h * 0.10f, w * 0.50f, h * 0.10f)
                    cubicTo(w * 0.50f, h * 0.10f, w * 0.80f, h * 0.16f, w * 0.80f, h * 0.42f)
                    lineTo(w * 0.80f, h * 0.84f)
                    close()
                }
                drawPath(arch, color = CreamBackground.copy(alpha = 0.16f))
                drawPath(arch, color = GoldChampagne.copy(alpha = 0.9f), style = stroke)
                drawCircle(color = GoldChampagne.copy(alpha = 0.85f), radius = w * 0.16f, center = Offset(w / 2f, h * 0.48f), style = stroke)
                drawCircle(color = CreamBackground, radius = w * 0.07f, center = Offset(w / 2f, h * 0.48f))
            }

            "gond_art" -> {
                // Gond Tree of Life filled with rhythmic dots & fine lines
                val canopy = Path().apply {
                    moveTo(center.x, h * 0.14f)
                    cubicTo(w * 0.84f, h * 0.22f, w * 0.82f, h * 0.58f, center.x, h * 0.62f)
                    cubicTo(w * 0.18f, h * 0.58f, w * 0.16f, h * 0.22f, center.x, h * 0.14f)
                    close()
                }
                drawPath(canopy, color = CreamBackground.copy(alpha = 0.18f))
                drawPath(canopy, color = CreamBackground.copy(alpha = 0.9f), style = stroke)
                // Trunk
                drawLine(
                    color = GoldChampagne,
                    start = Offset(center.x, h * 0.54f),
                    end = Offset(center.x, h * 0.86f),
                    strokeWidth = 3.2.dp.toPx(),
                    cap = StrokeCap.Round
                )
                // Characteristic Gond line veins
                for (i in -1..1) {
                    drawLine(
                        color = GoldChampagne.copy(alpha = 0.85f),
                        start = Offset(center.x, h * 0.48f),
                        end = Offset(center.x + i * (w * 0.18f), h * 0.30f),
                        strokeWidth = 1.6.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
                // Rhythmic dots
                val dotPositions = listOf(
                    Offset(w * 0.36f, h * 0.42f),
                    Offset(w * 0.64f, h * 0.42f),
                    Offset(w * 0.42f, h * 0.28f),
                    Offset(w * 0.58f, h * 0.28f),
                    Offset(center.x, h * 0.22f),
                    Offset(center.x, h * 0.42f)
                )
                dotPositions.forEach { pt ->
                    drawCircle(color = CreamBackground, radius = w * 0.032f, center = pt)
                }
            }

            "ikat", "kalamkari" -> {
                // Stepped diamond resist-dyed weave
                for (scale in listOf(0.42f, 0.28f, 0.14f)) {
                    val d = Path().apply {
                        moveTo(center.x, center.y - h * scale)
                        lineTo(center.x + w * scale, center.y)
                        lineTo(center.x, center.y + h * scale)
                        lineTo(center.x - w * scale, center.y)
                        close()
                    }
                    drawPath(
                        d,
                        color = if (scale == 0.28f) GoldChampagne else CreamBackground.copy(alpha = 0.82f),
                        style = Stroke(width = 2.dp.toPx(), join = StrokeJoin.Round)
                    )
                }
                drawCircle(color = GoldChampagne, radius = w * 0.055f, center = center)
            }

            "terracotta_pottery", "jaipur_pottery" -> {
                // Sculpted vessel silhouette with painted rim & band
                val vessel = Path().apply {
                    moveTo(w * 0.36f, h * 0.18f)
                    lineTo(w * 0.64f, h * 0.18f)
                    lineTo(w * 0.58f, h * 0.31f)
                    cubicTo(w * 0.84f, h * 0.46f, w * 0.80f, h * 0.82f, w * 0.58f, h * 0.86f)
                    lineTo(w * 0.42f, h * 0.86f)
                    cubicTo(w * 0.20f, h * 0.82f, w * 0.16f, h * 0.46f, w * 0.42f, h * 0.31f)
                    close()
                }
                drawPath(vessel, color = CreamBackground.copy(alpha = 0.20f))
                drawPath(vessel, color = CreamBackground.copy(alpha = 0.92f), style = stroke)
                drawRoundRect(
                    color = GoldChampagne,
                    topLeft = Offset(w * 0.33f, h * 0.15f),
                    size = Size(w * 0.34f, h * 0.055f),
                    cornerRadius = CornerRadius(10f, 10f)
                )
                drawLine(
                    color = GoldChampagne,
                    start = Offset(w * 0.26f, h * 0.58f),
                    end = Offset(w * 0.74f, h * 0.58f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }

            else -> {
                // Ceremonial Chhau mask
                val mask = Path().apply {
                    moveTo(w * 0.24f, h * 0.22f)
                    lineTo(w * 0.76f, h * 0.22f)
                    lineTo(w * 0.76f, h * 0.54f)
                    cubicTo(w * 0.76f, h * 0.76f, w * 0.50f, h * 0.86f, w * 0.50f, h * 0.86f)
                    cubicTo(w * 0.50f, h * 0.86f, w * 0.24f, h * 0.76f, w * 0.24f, h * 0.54f)
                    close()
                }
                drawPath(mask, color = CreamBackground.copy(alpha = 0.18f))
                drawPath(mask, color = GoldChampagne, style = stroke)
                drawCircle(color = CreamBackground, radius = w * 0.06f, center = Offset(w * 0.39f, h * 0.45f))
                drawCircle(color = CreamBackground, radius = w * 0.06f, center = Offset(w * 0.61f, h * 0.45f))
                drawLine(
                    color = GoldChampagne,
                    start = Offset(w * 0.40f, h * 0.64f),
                    end = Offset(w * 0.60f, h * 0.64f),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
internal fun ExploreBookmarkIcon(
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

@Preview(showBackground = true)
@Composable
private fun ExploreScreenPreview() {
    ArtevaTheme {
        ExploreScreen(
            selectedCategory = "All",
            onCategorySelected = {},
            savedIds = listOf("madhubani"),
            onToggleSaved = {},
            onTraditionClick = {}
        )
    }
}
