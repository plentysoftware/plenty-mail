package net.thunderbird.android.provider

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import net.thunderbird.components.ui.bolt.theme.ThemeColorScheme
import net.thunderbird.components.ui.bolt.theme.thunderbird.ThunderbirdBoltTheme
import net.thunderbird.core.ui.theme.api.FeatureThemeProvider
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi

internal class TbFeatureThemeProvider : FeatureThemeProvider {
    @Composable
    override fun WithTheme(content: @Composable () -> Unit) {
        val context = LocalContext.current
        ThunderbirdBoltTheme(adjustColors = { scheme, _ -> plenty(context, scheme) }) {
            content()
        }
    }

    @Composable
    override fun WithTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
        val context = LocalContext.current
        ThunderbirdBoltTheme(darkTheme = darkTheme, adjustColors = { scheme, _ -> plenty(context, scheme) }) {
            content()
        }
    }

    /**
     * Plenty Mail: Make it yours on Thunderbird's screens. Buttons and switches in the accent, top bars in the app
     * colour, and the page and card colours of every Plenty app.
     */
    private fun plenty(context: Context, scheme: ThemeColorScheme): ThemeColorScheme {
        PlentyTheme.apply(context)
        val bar = PlentyTheme.shownBarColor(context)
        val accent = PlentyTheme.buttonColor(context)
        val page = context.getProperBackgroundColor()
        val text = context.getProperTextColor()
        val card = PlentyUi.cardColor(context)
        // buttons in the accent exactly as chosen, like every Plenty app (High contrast makes it readable on the page)
        val button = if (PlentyTheme.highContrast(context)) PlentyTheme.readableAccent(accent, page, true) else accent
        fun c(argb: Int) = Color(argb)
        return scheme.copy(
            primary = c(button),
            onPrimary = c(PlentyTheme.onColor(button)),
            primaryContainer = c(bar),
            onPrimaryContainer = c(PlentyTheme.onColor(bar)),
            secondaryContainer = c(PlentyTheme.mix(accent, card, SOFT)),
            onSecondaryContainer = c(text),
            surface = c(page),
            surfaceBright = c(page),
            onSurface = c(text),
            surfaceContainerLowest = c(card),
            surfaceContainerLow = c(card),
            surfaceContainer = c(PlentyTheme.mix(card, page, HALF)),
            surfaceContainerHigh = c(PlentyTheme.mix(page, text, TINT)),
            surfaceContainerHighest = c(PlentyTheme.mix(page, text, TINT * 2)),
        )
    }

    private companion object {
        const val SOFT = 0.75f
        const val HALF = 0.5f
        const val TINT = 0.06f
    }
}
