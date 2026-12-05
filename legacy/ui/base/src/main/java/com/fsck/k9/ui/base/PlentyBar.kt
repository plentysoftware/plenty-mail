package com.fsck.k9.ui.base

import android.app.Activity
import android.graphics.Color
import android.view.Menu
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.core.graphics.drawable.DrawableCompat
import androidx.core.view.WindowCompat
import com.google.android.material.appbar.AppBarLayout
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi

/**
 * Plenty Mail: every Thunderbird screen's top bar (an AppBarLayout with a Toolbar) drawn the Plenty way: the app
 * colour from Make it yours, rounded bottom corners, and the title and icons in white (or black on a light bar), with
 * the status bar icons to match.
 */
internal object PlentyBar {
    fun style(activity: Activity) {
        val appBar = activity.findViewById<AppBarLayout>(R.id.app_bar_layout) ?: return
        val toolbar = activity.findViewById<Toolbar>(R.id.toolbar)
        val bar = PlentyTheme.shownBarColor(activity)
        val on = PlentyTheme.onColor(bar)
        appBar.background = PlentyUi.rounded(activity, bar, CORNER, top = false)
        appBar.elevation = 0f
        toolbar?.apply {
            setBackgroundColor(Color.TRANSPARENT)
            setTitleTextColor(on)
            setSubtitleTextColor(on)
            navigationIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            overflowIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            for (i in 0 until childCount) (getChildAt(i) as? TextView)?.setTextColor(on)
            tint(menu, on)
        }
        WindowCompat.getInsetsController(activity.window, activity.window.decorView).isAppearanceLightStatusBars =
            PlentyTheme.luminance(bar) > LIGHT_BAR
    }

    fun tint(menu: Menu?, on: Int) {
        if (menu == null) return
        for (i in 0 until menu.size()) menu.getItem(i).icon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
    }

    fun tint(activity: Activity, menu: Menu?) {
        if (activity.findViewById<AppBarLayout>(R.id.app_bar_layout) == null) return
        tint(menu, PlentyTheme.onColor(PlentyTheme.shownBarColor(activity)))
        activity.findViewById<Toolbar>(R.id.toolbar)?.overflowIcon?.let {
            DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), PlentyTheme.onColor(PlentyTheme.shownBarColor(activity)))
        }
    }

    private const val CORNER = 28
    private const val LIGHT_BAR = 0.4
}
