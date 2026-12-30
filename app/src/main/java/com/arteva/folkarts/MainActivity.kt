package com.arteva.folkarts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.ui.screens.SplashScreen
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.BrownUmber
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.TerracottaPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtevaTheme {
                var showSplash by rememberSaveable { mutableStateOf(true) }

                AnimatedContent(
                    targetState = showSplash,
                    transitionSpec = {
                        (fadeIn(animationSpec = tween(650, easing = FastOutSlowInEasing)) +
                            scaleIn(
                                initialScale = 0.96f,
                                animationSpec = tween(650, easing = FastOutSlowInEasing)
                            ))
                            .togetherWith(
                                fadeOut(animationSpec = tween(550, easing = FastOutSlowInEasing)) +
                                    scaleOut(
                                        targetScale = 1.04f,
                                        animationSpec = tween(550, easing = FastOutSlowInEasing)
                                    )
                            )
                    },
                    label = "SplashToHomeTransition"
                ) { isSplashVisible ->
                    if (isSplashVisible) {
                        SplashScreen(onSplashFinished = { showSplash = false })
                    } else {
                        ArtevaHomeScreen()
                    }
                }
            }
        }
    }
}

private data class FolkArtTradition(
    val title: String,
    val origin: String,
    val description: String,
    val accent: Color
)

private val sampleTraditions = listOf(
    FolkArtTradition(
        title = "Madhubani",
        origin = "Bihar, India",
        description = "Intricate geometric and nature motifs painted with natural pigments and bamboo nibs.",
        accent = TerracottaPrimary
    ),
    FolkArtTradition(
        title = "Warli",
        origin = "Maharashtra, India",
        description = "Minimalist white-on-ochre compositions celebrating harvest, rhythm, and community life.",
        accent = BrownUmber
    ),
    FolkArtTradition(
        title = "Pattachitra",
        origin = "Odisha, India",
        description = "Scroll paintings rich in mythological storytelling and crisp gold-toned borders.",
        accent = GoldAntique
    )
)

@Composable
fun ArtevaHomeScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                HeroBanner()
            }
            item {
                PaletteShowcase()
            }
            item {
                SectionHeader(
                    eyebrow = "CURATED COLLECTION",
                    title = "Featured Traditions"
                )
            }
            items(sampleTraditions) { tradition ->
                TraditionCard(tradition = tradition)
            }
        }
    }
}

@Composable
private fun HeroBanner() {
    val extended = ArtevaTheme.extendedColors
    Surface(
        modifier = Modifier.fillMaxWidth(),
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
                .padding(24.dp)
        ) {
            FolkMotifBackdrop(
                color = extended.gold.copy(alpha = 0.28f),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(120.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .width(20.dp)
                            .height(2.dp)
                            .background(extended.gold)
                    )
                    Text(
                        text = "FOLK ARTS ARCHIVE",
                        style = MaterialTheme.typography.labelMedium,
                        color = extended.goldContainer
                    )
                }
                Text(
                    text = "ARTEVA",
                    style = MaterialTheme.typography.displayMedium,
                    color = CreamBackground
                )
                Text(
                    text = "Discover handcrafted heritage, timeless motifs, and the stories carried by generations of artisans.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreamBackground.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun PaletteShowcase() {
    val swatches = listOf(
        "Terracotta" to TerracottaPrimary,
        "Cream" to CreamBackground,
        "Brown" to BrownEspresso,
        "Gold" to GoldAntique
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        swatches.forEach { (label, color) ->
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(1.dp, ArtevaTheme.extendedColors.cardBorder, CircleShape)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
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
private fun TraditionCard(tradition: FolkArtTradition) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                .padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(tradition.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                FolkMotifBackdrop(
                    color = tradition.accent,
                    modifier = Modifier.size(34.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = tradition.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = tradition.origin.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = tradition.accent
                )
                Text(
                    text = tradition.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FolkMotifBackdrop(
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
private fun ArtevaHomeScreenPreview() {
    ArtevaTheme {
        ArtevaHomeScreen()
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
private fun ArtevaHomeScreenDarkPreview() {
    ArtevaTheme(darkTheme = true) {
        ArtevaHomeScreen()
    }
}
