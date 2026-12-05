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

    /** Messages as cards, like the mockups: a gap between them, rounded corners, the page colour around them. */
    fun messageCards(list: androidx.recyclerview.widget.RecyclerView) {
        val c = list.context
        list.setBackgroundColor(c.getProperBackgroundColor())
        list.clipToPadding = false
        val side = org.plentysoftware.ui.PlentyUi.dp(c, CARD_SIDE)
        list.setPadding(side, org.plentysoftware.ui.PlentyUi.dp(c, CARD_GAP * 2), side, list.paddingBottom)
        val radius = org.plentysoftware.ui.PlentyUi.dp(c, CARD_RADIUS).toFloat()
        val rounded = object : android.view.ViewOutlineProvider() {
            override fun getOutline(view: View, outline: android.graphics.Outline) {
                outline.setRoundRect(0, 0, view.width, view.height, radius)
            }
        }
        list.addItemDecoration(object : androidx.recyclerview.widget.RecyclerView.ItemDecoration() {
            override fun getItemOffsets(outRect: android.graphics.Rect, view: View, parent: androidx.recyclerview.widget.RecyclerView, state: androidx.recyclerview.widget.RecyclerView.State) {
                outRect.bottom = org.plentysoftware.ui.PlentyUi.dp(c, CARD_GAP)
                view.outlineProvider = rounded
                view.clipToOutline = true
                if (view.background == null) view.setBackgroundColor(org.plentysoftware.ui.PlentyUi.cardColor(c))
            }
        })
    }

    private const val LIGHT_BAR = 0.4
    private const val FAB_CORNER = 18
    private const val CARD_SIDE = 12
    private const val CARD_GAP = 6
    private const val CARD_RADIUS = 16
}
