package net.thunderbird.core.ui.theme.manager

import android.content.Context
import android.content.res.Configuration
import androidx.annotation.StyleRes
import androidx.appcompat.app.AppCompatDelegate
import kotlinx.coroutines.CoroutineScope
import net.thunderbird.core.preference.AppTheme
import net.thunderbird.core.preference.GeneralSettings
import net.thunderbird.core.preference.GeneralSettingsManager
import net.thunderbird.core.preference.SubTheme
import net.thunderbird.core.preference.update
import net.thunderbird.core.ui.theme.api.Theme
import net.thunderbird.core.ui.theme.api.ThemeManager
import net.thunderbird.core.ui.theme.api.ThemeProvider

class ThemeManager(
    private val context: Context,
    private val themeProvider: ThemeProvider,
    private val generalSettingsManager: GeneralSettingsManager,
    private val appCoroutineScope: CoroutineScope,
) : ThemeManager {

    private val generalSettings: GeneralSettings
        get() = generalSettingsManager.getConfig()

    override val appTheme: Theme
        get() = when (plentyAppTheme()) {
            AppTheme.LIGHT -> Theme.LIGHT
            AppTheme.DARK -> Theme.DARK
            AppTheme.FOLLOW_SYSTEM -> getSystemTheme()
        }

    // Plenty Mail: light or dark comes from Make it yours (Settings > Look and feel), the same place as in every
    // Plenty app. It's kept in the shared code's "Prefs" file under plenty_theme_mode: 0 follow the phone, 1 light,
    // 2 dark, 3 black.
    private val plentyPrefs by lazy { context.getSharedPreferences(PLENTY_PREFS, Context.MODE_PRIVATE) }

    private fun plentyAppTheme(): AppTheme = when (plentyPrefs.getInt(PLENTY_THEME_MODE, 0)) {
        1 -> AppTheme.LIGHT
        2, 3 -> AppTheme.DARK
        else -> AppTheme.FOLLOW_SYSTEM
    }

    private val plentyListener = android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        if (key == PLENTY_THEME_MODE) updateAppTheme(plentyAppTheme())
    }

    override val messageViewTheme: Theme
        get() = resolveTheme(generalSettings.display.coreSettings.messageViewTheme)

    override val messageComposeTheme: Theme
        get() = resolveTheme(generalSettings.display.coreSettings.messageComposeTheme)

    @get:StyleRes
    override val appThemeResourceId: Int = themeProvider.appThemeResourceId

    @get:StyleRes
    override val messageViewThemeResourceId: Int
        get() = getSubThemeResourceId(generalSettings.display.coreSettings.messageViewTheme)

    @get:StyleRes
    override val messageComposeThemeResourceId: Int
        get() = getSubThemeResourceId(generalSettings.display.coreSettings.messageComposeTheme)

    @get:StyleRes
    override val dialogThemeResourceId: Int = themeProvider.dialogThemeResourceId

    @get:StyleRes
    override val translucentDialogThemeResourceId: Int = themeProvider.translucentDialogThemeResourceId

    fun init() {
        updateAppTheme(plentyAppTheme())
        plentyPrefs.registerOnSharedPreferenceChangeListener(plentyListener)
    }

    private fun updateAppTheme(appTheme: AppTheme) {
        val defaultNightMode = when (appTheme) {
            AppTheme.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            AppTheme.DARK -> AppCompatDelegate.MODE_NIGHT_YES
            AppTheme.FOLLOW_SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        AppCompatDelegate.setDefaultNightMode(defaultNightMode)
    }

    fun toggleMessageViewTheme() {
        if (messageViewTheme === Theme.DARK) {
            generalSettingsManager.update { settings ->
                settings.copy(
                    display = settings.display.copy(
                        coreSettings = settings.display.coreSettings.copy(
                            messageViewTheme = SubTheme.LIGHT,
                        ),
                    ),
                )
            }
        } else {
            generalSettingsManager.update { settings ->
                settings.copy(
                    display = settings.display.copy(
                        coreSettings = settings.display.coreSettings.copy(
                            messageViewTheme = SubTheme.DARK,
                        ),
                    ),
                )
            }
        }
    }

    private fun getSubThemeResourceId(subTheme: SubTheme): Int = when (subTheme) {
        SubTheme.LIGHT -> themeProvider.appLightThemeResourceId
        SubTheme.DARK -> themeProvider.appDarkThemeResourceId
        SubTheme.USE_GLOBAL -> themeProvider.appThemeResourceId
    }

    private fun resolveTheme(theme: SubTheme): Theme = when (theme) {
        SubTheme.LIGHT -> Theme.LIGHT
        SubTheme.DARK -> Theme.DARK
        SubTheme.USE_GLOBAL -> appTheme
    }

    private fun getSystemTheme(): Theme {
        return when (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) {
            Configuration.UI_MODE_NIGHT_NO -> Theme.LIGHT
            Configuration.UI_MODE_NIGHT_YES -> Theme.DARK
            else -> Theme.LIGHT
        }
    }

    private companion object {
        const val PLENTY_PREFS = "Prefs"
        const val PLENTY_THEME_MODE = "plenty_theme_mode"
    }
}
