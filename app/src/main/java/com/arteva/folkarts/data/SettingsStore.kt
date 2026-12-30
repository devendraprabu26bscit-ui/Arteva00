package com.arteva.folkarts.data

import android.content.Context
import android.content.SharedPreferences

enum class ThemeMode(val label: String) {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System")
}

enum class FontScaleOption(val label: String, val multiplier: Float) {
    SMALL("Small", 0.90f),
    NORMAL("Normal", 1.00f),
    LARGE("Large", 1.15f)
}

enum class AppLanguage(val label: String, val shortLabel: String) {
    ENGLISH("English", "English"),
    TAMIL("தமிழ் (Tamil)", "தமிழ்")
}

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val fontScale: FontScaleOption = FontScaleOption.NORMAL,
    val notificationsEnabled: Boolean = true,
    val language: AppLanguage = AppLanguage.ENGLISH
)

class SettingsStore(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): AppSettings {
        val themeName = prefs.getString(KEY_THEME, ThemeMode.LIGHT.name) ?: ThemeMode.LIGHT.name
        val fontName = prefs.getString(KEY_FONT_SCALE, FontScaleOption.NORMAL.name) ?: FontScaleOption.NORMAL.name
        val langName = prefs.getString(KEY_LANGUAGE, AppLanguage.ENGLISH.name) ?: AppLanguage.ENGLISH.name
        val notifications = prefs.getBoolean(KEY_NOTIFICATIONS, true)

        return AppSettings(
            themeMode = ThemeMode.values().find { it.name == themeName } ?: ThemeMode.LIGHT,
            fontScale = FontScaleOption.values().find { it.name == fontName } ?: FontScaleOption.NORMAL,
            notificationsEnabled = notifications,
            language = AppLanguage.values().find { it.name == langName } ?: AppLanguage.ENGLISH
        )
    }

    fun save(settings: AppSettings) {
        prefs.edit()
            .putString(KEY_THEME, settings.themeMode.name)
            .putString(KEY_FONT_SCALE, settings.fontScale.name)
            .putBoolean(KEY_NOTIFICATIONS, settings.notificationsEnabled)
            .putString(KEY_LANGUAGE, settings.language.name)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "arteva_settings_prefs"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_FONT_SCALE = "font_scale"
        private const val KEY_NOTIFICATIONS = "notifications_enabled"
        private const val KEY_LANGUAGE = "language"
    }
}
