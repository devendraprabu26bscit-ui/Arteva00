package com.arteva.folkarts.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arteva.folkarts.data.AppLanguage
import com.arteva.folkarts.data.AppSettings
import com.arteva.folkarts.data.FontScaleOption
import com.arteva.folkarts.data.ThemeMode
import com.arteva.folkarts.data.curatedStories
import com.arteva.folkarts.data.curatedTraditions
import com.arteva.folkarts.data.folkArtQuizQuestions
import com.arteva.folkarts.ui.theme.ArtevaTheme
import com.arteva.folkarts.ui.theme.BrownEspresso
import com.arteva.folkarts.ui.theme.CreamBackground
import com.arteva.folkarts.ui.theme.GoldAntique
import com.arteva.folkarts.ui.theme.GoldChampagne
import com.arteva.folkarts.ui.theme.TerracottaDeep
import com.arteva.folkarts.ui.theme.TerracottaPrimary

@Composable
fun ProfileScreen(
    savedCount: Int,
    exploredCount: Int,
    storiesReadCount: Int,
    bestQuizScore: Int,
    offlineCacheLabel: String = "Offline Ready",
    settings: AppSettings = AppSettings(),
    onUpdateSettings: (AppSettings) -> Unit = {},
    onClearSavedData: () -> Unit = {},
    onOpenLearn: () -> Unit,
    onStartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showClearDialog by remember { mutableStateOf(false) }
    var dataClearedNotice by remember { mutableStateOf(false) }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            title = {
                Text(
                    text = "Clear Saved Data?",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            text = {
                Text(
                    text = "This will permanently remove your saved folk arts, explored progress, stories read, and best quiz score on this device.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onClearSavedData()
                        showClearDialog = false
                        dataClearedNotice = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = CreamBackground
                    )
                ) {
                    Text("Clear Data")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("Cancel", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }
    val totalTraditions = curatedTraditions.size
    val totalStories = curatedStories.size
    val totalQuizQuestions = folkArtQuizQuestions.size

    val totalUnits = totalTraditions + totalStories + totalQuizQuestions
    val completedUnits = exploredCount.coerceAtMost(totalTraditions) +
        storiesReadCount.coerceAtMost(totalStories) +
        bestQuizScore.coerceAtMost(totalQuizQuestions)
    val overallProgress = if (totalUnits > 0) completedUnits.toFloat() / totalUnits else 0f
    val overallPercent = (overallProgress * 100).toInt()

    val explorerRank = when {
        overallPercent >= 75 -> "Heritage Guardian"
        overallPercent >= 40 -> "Culture Seeker"
        else -> "Curious Explorer"
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Header
        item {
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
                        text = ArtevaTheme.strings.profileEyebrow,
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldAntique
                    )
                }
                Text(
                    text = ArtevaTheme.strings.profileTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Profile Hero Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(TerracottaPrimary, TerracottaDeep, BrownEspresso)
                            )
                        )
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(GoldAntique.copy(alpha = 0.25f)),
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
                            text = "ARTEVA Learner",
                            style = MaterialTheme.typography.headlineSmall,
                            color = CreamBackground
                        )
                        Surface(
                            shape = CircleShape,
                            color = GoldAntique.copy(alpha = 0.26f)
                        ) {
                            Text(
                                text = explorerRank.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldChampagne,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Quick Stats Row: Saved, Explored, Best Quiz
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileStatTile(
                    value = savedCount.toString(),
                    label = ArtevaTheme.strings.savedLabel,
                    accent = TerracottaPrimary,
                    modifier = Modifier.weight(1f)
                )
                ProfileStatTile(
                    value = "$exploredCount/$totalTraditions",
                    label = ArtevaTheme.strings.exploredLabel,
                    accent = GoldAntique,
                    modifier = Modifier.weight(1f)
                )
                ProfileStatTile(
                    value = "$bestQuizScore/$totalQuizQuestions",
                    label = ArtevaTheme.strings.bestQuizLabel,
                    accent = BrownEspresso,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Learning Progress Card
        item {
            val animatedOverall by animateFloatAsState(
                targetValue = overallProgress,
                animationSpec = tween(650, easing = FastOutSlowInEasing),
                label = "overallProgress"
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = ArtevaTheme.strings.learningProgress,
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldAntique
                            )
                            Text(
                                text = "$overallPercent% Complete",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = "$completedUnits / $totalUnits",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    LinearProgressIndicator(
                        progress = { animatedOverall },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.background
                    )

                    ProgressRowItem(
                        label = "Traditions Explored",
                        current = exploredCount,
                        total = totalTraditions,
                        color = TerracottaPrimary
                    )
                    ProgressRowItem(
                        label = "Heritage Stories Read",
                        current = storiesReadCount,
                        total = totalStories,
                        color = GoldAntique
                    )
                    ProgressRowItem(
                        label = "Quiz Best Score",
                        current = bestQuizScore,
                        total = totalQuizQuestions,
                        color = BrownEspresso
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onOpenLearn,
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = ArtevaTheme.strings.learnGuideBtn,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        Button(
                            onClick = onStartQuiz,
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = CreamBackground
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = ArtevaTheme.strings.takeQuizBtn,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }

        // Settings & Preferences Card
        item {
            SettingsCard(
                settings = settings,
                onUpdateSettings = {
                    dataClearedNotice = false
                    onUpdateSettings(it)
                },
                dataClearedNotice = dataClearedNotice,
                onClearClick = { showClearDialog = true }
            )
        }

        // App Information Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                border = BorderStroke(1.dp, ArtevaTheme.extendedColors.cardBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "ABOUT THE APP",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldAntique
                        )
                        Text(
                            text = ArtevaTheme.strings.appInfoTitle,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    AppInfoRow(title = "App Name", value = "ARTEVA")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Subtitle", value = "Folk Arts & Heritage")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Archive Content", value = "$totalTraditions Arts · $totalStories Stories")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Cultural Theme", value = "Terracotta & Gold")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Local Storage", value = "Offline Enabled")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Offline Cache", value = offlineCacheLabel)
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Version", value = "1.0.0")
                    HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)
                    AppInfoRow(title = "Package", value = "com.arteva.folkarts")
                }
            }
        }
    }
}

@Composable
private fun ProfileStatTile(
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
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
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

@Composable
private fun ProgressRowItem(
    label: String,
    current: Int,
    total: Int,
    color: Color
) {
    val ratio = if (total > 0) current.coerceAtMost(total).toFloat() / total else 0f
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$current / $total",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        LinearProgressIndicator(
            progress = { ratio },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape),
            color = color,
            trackColor = MaterialTheme.colorScheme.background
        )
    }
}

@Composable
private fun SettingsCard(
    settings: AppSettings,
    onUpdateSettings: (AppSettings) -> Unit,
    dataClearedNotice: Boolean,
    onClearClick: () -> Unit
) {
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
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = ArtevaTheme.strings.preferencesEyebrow,
                    style = MaterialTheme.typography.labelMedium,
                    color = GoldAntique
                )
                Text(
                    text = ArtevaTheme.strings.settingsTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // 1. Dark Mode / Light Mode / System
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = ArtevaTheme.strings.appearance,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThemeMode.values().forEach { mode ->
                        SettingOptionPill(
                            label = mode.label,
                            selected = settings.themeMode == mode,
                            onClick = { onUpdateSettings(settings.copy(themeMode = mode)) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)

            // 2. Font Size
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = ArtevaTheme.strings.fontSize,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = settings.fontScale.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FontScaleOption.values().forEach { option ->
                        SettingOptionPill(
                            label = option.label,
                            selected = settings.fontScale == option,
                            onClick = { onUpdateSettings(settings.copy(fontScale = option)) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)

            // 3. Notifications toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = ArtevaTheme.strings.notifications,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = ArtevaTheme.strings.notificationsSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = settings.notificationsEnabled,
                    onCheckedChange = {
                        onUpdateSettings(settings.copy(notificationsEnabled = it))
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = CreamBackground,
                        checkedTrackColor = MaterialTheme.colorScheme.primary,
                        uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        uncheckedTrackColor = MaterialTheme.colorScheme.background
                    )
                )
            }

            HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)

            // 4. Language selection
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = ArtevaTheme.strings.language,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AppLanguage.values().forEach { lang ->
                        SettingOptionPill(
                            label = lang.shortLabel,
                            selected = settings.language == lang,
                            onClick = { onUpdateSettings(settings.copy(language = lang)) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Text(
                    text = "Selected: ${settings.language.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            HorizontalDivider(color = ArtevaTheme.extendedColors.cardBorder)

            // 5. Clear Saved Data
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = onClearClick,
                    shape = MaterialTheme.shapes.medium,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = ArtevaTheme.strings.clearSavedData,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (dataClearedNotice) {
                    Text(
                        text = "Saved favourites and learning progress have been cleared.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingOptionPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.small,
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.background
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) {
                MaterialTheme.colorScheme.primary
            } else {
                ArtevaTheme.extendedColors.cardBorder
            }
        )
    ) {
        Box(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) {
                    CreamBackground
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }
}

@Composable
private fun AppInfoRow(title: String, value: String) {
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
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    ArtevaTheme {
        ProfileScreen(
            savedCount = 3,
            exploredCount = 5,
            storiesReadCount = 2,
            bestQuizScore = 6,
            onOpenLearn = {},
            onStartQuiz = {}
        )
    }
}
