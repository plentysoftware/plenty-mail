package org.plentysoftware.mail.ui

import android.app.Activity
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import org.fossify.commons.extensions.getProperBackgroundColor
import org.plentysoftware.theme.PlentyTheme

/**
 * The Plenty look for Mail's screens: the page colour from Make it yours behind everything, the status bar drawn over
 * by the app-coloured top bar (light icons on a dark bar), and the content kept clear of the navigation bar.
 */
object PlentyChrome {
    fun page(activity: Activity, root: View) {
        root.setBackgroundColor(activity.getProperBackgroundColor())
        statusIcons(activity)
    }

    /** Status bar icons light on a dark top bar, dark on a light one. */
    fun statusIcons(activity: Activity) {
        val bar = PlentyTheme.shownBarColor(activity)
        WindowCompat.getInsetsController(activity.window, activity.window.decorView).isAppearanceLightStatusBars =
            PlentyTheme.luminance(bar) > LIGHT_BAR
    }

    /** Pads [content] for the navigation bar and the keyboard; [top] pads itself for the status bar. */
    fun insets(root: View, top: View, content: View) {
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, insets ->
            ViewCompat.dispatchApplyWindowInsets(top, insets)
            val sys = insets.getInsets(WindowInsetsCompat.Type.navigationBars() or WindowInsetsCompat.Type.ime())
            val cut = insets.getInsets(WindowInsetsCompat.Type.displayCutout())
            content.updatePadding(left = cut.left, right = cut.right, bottom = sys.bottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    /** The compose button: accent colour, rounded corners, its icon in white or black (whichever reads). */
    fun fab(fab: com.google.android.material.floatingactionbutton.FloatingActionButton) {
        val c = fab.context
        val accent = PlentyTheme.buttonColor(c)
        fab.backgroundTintList = android.content.res.ColorStateList.valueOf(accent)
        fab.imageTintList = android.content.res.ColorStateList.valueOf(PlentyTheme.onColor(accent))
        fab.shapeAppearanceModel = fab.shapeAppearanceModel.toBuilder()
            .setAllCorners(com.google.android.material.shape.CornerFamily.ROUNDED, org.plentysoftware.ui.PlentyUi.dp(c, FAB_CORNER).toFloat())
            .build()
        fab.setImageResource(com.fsck.k9.ui.R.drawable.pm_ic_compose)
    }

    private const val LIGHT_BAR = 0.4
    private const val FAB_CORNER = 18
}
