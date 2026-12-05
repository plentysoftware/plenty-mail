package org.plentysoftware.mail.ui

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.graphics.drawable.DrawableCompat
import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.PreferenceGroupAdapter
import androidx.recyclerview.widget.RecyclerView
import com.fsck.k9.ui.R
import com.google.android.material.appbar.AppBarLayout
import org.fossify.commons.extensions.getProperBackgroundColor
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi

/**
 * Thunderbird's settings pages drawn the Plenty way: the app-coloured top bar with rounded corners and a white title,
 * the page colour behind, each group of settings on a rounded card, and group names in the accent colour. Every
 * setting is still Thunderbird's own.
 */
object PlentyPreferences {
    /** The top bar of a Thunderbird settings screen (an AppBarLayout holding a Toolbar). */
    fun bar(activity: AppCompatActivity) {
        val appBar = activity.findViewById<AppBarLayout>(R.id.app_bar_layout) ?: return
        val toolbar = activity.findViewById<Toolbar>(R.id.toolbar)
        val bar = PlentyTheme.shownBarColor(activity)
        val on = PlentyTheme.onColor(bar)
        appBar.background = PlentyUi.rounded(activity, bar, 28, top = false)
        appBar.elevation = 0f
        toolbar?.apply {
            setBackgroundColor(android.graphics.Color.TRANSPARENT)
            setTitleTextColor(on)
            setSubtitleTextColor(on)
            navigationIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            overflowIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            for (i in 0 until menu.size()) menu.getItem(i).icon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            // a TextView title set by the screen itself (account settings' spinner and the like)
            for (i in 0 until childCount) (getChildAt(i) as? TextView)?.setTextColor(on)
        }
        // the screen's own menu (search) is added after this: tint it once it's there
        toolbar?.post {
            toolbar.overflowIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
            for (i in 0 until toolbar.menu.size()) toolbar.menu.getItem(i).icon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
        }
        activity.window.decorView.setBackgroundColor(activity.getProperBackgroundColor())
        PlentyChrome.statusIcons(activity)
    }

    /** The list of settings: page colour behind, groups on cards. Call from onViewCreated. */
    fun list(fragment: PreferenceFragmentCompat) {
        val list = fragment.listView ?: return
        val c = list.context
        list.setBackgroundColor(c.getProperBackgroundColor())
        list.clipToPadding = false
        list.setPadding(0, PlentyUi.dp(c, 8), 0, PlentyUi.dp(c, 24))
        if ((0 until list.itemDecorationCount).none { list.getItemDecorationAt(it) is Cards }) {
            // Thunderbird's own lines between settings go; the cards group them instead
            fragment.setDivider(null)
            list.addItemDecoration(Cards())
        }
    }

    /** Draws a rounded card behind each run of settings between two group names. */
    private class Cards : RecyclerView.ItemDecoration() {
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val rect = RectF()
        private val path = Path()

        private fun item(parent: RecyclerView, position: Int): Preference? =
            (parent.adapter as? PreferenceGroupAdapter)?.takeIf { position in 0 until it.itemCount }?.getItem(position)

        private fun isGroup(parent: RecyclerView, position: Int) = item(parent, position).let { it == null || it is PreferenceCategory }

        override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
            val pos = parent.getChildAdapterPosition(view)
            if (pos == RecyclerView.NO_POSITION) return
            val side = PlentyUi.dp(parent.context, SIDE)
            if (isGroup(parent, pos)) {
                outRect.set(side / 2, if (pos == 0) 0 else PlentyUi.dp(parent.context, GROUP_GAP), side / 2, 0)
                (item(parent, pos) as? PreferenceCategory)?.let { tintTitle(view, parent) }
            } else {
                outRect.set(side, 0, side, if (isGroup(parent, pos + 1)) PlentyUi.dp(parent.context, CARD_GAP) else 0)
            }
        }

        private fun tintTitle(view: View, parent: RecyclerView) {
            (view.findViewById<View>(android.R.id.title) as? TextView)?.apply {
                setTextColor(PlentyTheme.textAccent(parent.context))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
        }

        override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
            val ctx = parent.context
            paint.color = PlentyUi.cardColor(ctx)
            val radius = PlentyUi.dp(ctx, RADIUS).toFloat()
            var i = 0
            while (i < parent.childCount) {
                val first = parent.getChildAt(i)
                val firstPos = parent.getChildAdapterPosition(first)
                if (firstPos == RecyclerView.NO_POSITION || isGroup(parent, firstPos)) {
                    i++
                    continue
                }
                var last = first
                var lastPos = firstPos
                var j = i + 1
                while (j < parent.childCount) {
                    val v = parent.getChildAt(j)
                    val p = parent.getChildAdapterPosition(v)
                    if (p == RecyclerView.NO_POSITION || isGroup(parent, p)) break
                    last = v
                    lastPos = p
                    j++
                }
                val roundTop = isGroup(parent, firstPos - 1)
                val roundBottom = isGroup(parent, lastPos + 1)
                rect.set(first.left.toFloat(), first.top + first.translationY, first.right.toFloat(), last.bottom + last.translationY)
                val radii = floatArrayOf(
                    if (roundTop) radius else 0f, if (roundTop) radius else 0f,
                    if (roundTop) radius else 0f, if (roundTop) radius else 0f,
                    if (roundBottom) radius else 0f, if (roundBottom) radius else 0f,
                    if (roundBottom) radius else 0f, if (roundBottom) radius else 0f,
                )
                path.reset()
                path.addRoundRect(rect, radii, Path.Direction.CW)
                c.drawPath(path, paint)
                i = j
            }
        }

        companion object {
            const val SIDE = 16
            const val GROUP_GAP = 12
            const val CARD_GAP = 4
            const val RADIUS = 20
        }
    }
}
