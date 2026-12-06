package org.plentysoftware.mail.ui

import android.content.Intent
import android.content.res.ColorStateList
import android.view.Gravity
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.fsck.k9.ui.R
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.textview.MaterialTextView
import kotlin.math.max
import net.thunderbird.feature.account.AccountId
import net.thunderbird.feature.mail.folder.FolderRole
import org.fossify.commons.extensions.getProperBackgroundColor
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyBottomBar
import org.plentysoftware.ui.PlentyUi

/**
 * What the mail screen needs to do for the Plenty parts of it (the bottom bar, the Folders page, the account sheet).
 * MessageHomeActivity does these the way it always has.
 */
interface PlentyMailHost {
    /** The account being shown, or null for all inboxes together. */
    val shownAccountId: AccountId?

    fun showAccount(accountId: AccountId)
    fun showFolder(accountId: AccountId, folderId: Long)
    fun showUnified(role: FolderRole)
    fun addAnAccount()
    fun searchMail()
}

/**
 * The Plenty look on Mail's main screen, the same as every Plenty app:
 * - the top bar in the app colour with rounded bottom corners, the folder's name big and white, your account on the
 *   left (tap for the account sheet), Filter, Sort and More options on the right, and a search field under it;
 * - the bottom bar: Mail, Folders, Accounts, Settings;
 * - Folders as a page of its own, and Accounts as a sheet.
 * Thunderbird's message list, swipe actions and everything else on the screen work exactly as before.
 */
class PlentyMailHome(private val activity: AppCompatActivity, private val host: PlentyMailHost) {
    private lateinit var appBar: AppBarLayout
    private lateinit var toolbar: Toolbar
    private lateinit var content: View
    private lateinit var bottom: PlentyBottomBar
    private lateinit var searchPill: LinearLayout
    private lateinit var folders: PlentyFoldersPage
    private var installed = false

    /** Search was opened from the field under the title (until Thunderbird's search box closes again). */
    private var searchRequested = false

    /** True while a message is open full screen (no bottom bar, no search field). */
    private var messageShown = false

    fun install() {
        val parent = activity.findViewById<View>(R.id.coordinator_layout) as? RelativeLayout ?: return
        appBar = activity.findViewById(R.id.app_bar_layout)
        toolbar = activity.findViewById(R.id.toolbar)
        content = activity.findViewById(R.id.content_container)

        searchPill = searchPill()
        appBar.addView(searchPill, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            setMargins(dp(16), dp(2), dp(16), dp(14))
        })

        bottom = PlentyBottomBar(activity).apply {
            id = R.id.plenty_bottom_bar
            setTabs(
                listOf(
                    PlentyBottomBar.Tab(MAIL, R.drawable.pm_ic_mail, s(R.string.pm_tab_mail)),
                    PlentyBottomBar.Tab(FOLDERS, R.drawable.pm_ic_folder, s(R.string.pm_tab_folders)),
                    PlentyBottomBar.Tab(ACCOUNTS, R.drawable.pm_ic_accounts, s(R.string.pm_tab_accounts)),
                    PlentyBottomBar.Tab(SETTINGS, org.fossify.commons.R.drawable.ic_settings_cog_vector, s(R.string.pm_tab_settings)),
                ),
                MAIL,
            )
            onSelect = { tab -> onTab(tab) }
            onReselect = { tab -> if (tab == FOLDERS) folders.refresh() else if (tab == ACCOUNTS) openAccounts() }
        }
        parent.addView(bottom, RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
            addRule(RelativeLayout.ALIGN_PARENT_BOTTOM)
        })
        (content.layoutParams as RelativeLayout.LayoutParams).addRule(RelativeLayout.ABOVE, R.id.plenty_bottom_bar)

        folders = PlentyFoldersPage(activity, host) { showMail() }
        folders.view.id = R.id.plenty_folders_page
        folders.view.visibility = View.GONE
        parent.addView(folders.view, RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT).apply {
            addRule(RelativeLayout.BELOW, R.id.app_bar_layout)
            addRule(RelativeLayout.ABOVE, R.id.plenty_bottom_bar)
        })

        // The status bar is drawn over by the top bar; the navigation bar sits under the bottom bar (or the content,
        // while a message is open and the bottom bar is away).
        ViewCompat.setOnApplyWindowInsetsListener(parent) { _, insets ->
            val sys = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
            appBar.updatePadding(top = sys.top, left = sys.left, right = sys.right)
            val barShown = bottom.visibility == View.VISIBLE
            content.updatePadding(left = sys.left, right = sys.right, bottom = if (barShown) ime.bottom else max(sys.bottom, ime.bottom))
            ViewCompat.dispatchApplyWindowInsets(bottom, insets)
            WindowInsetsCompat.CONSUMED
        }
        installed = true
        colour()
    }

    private fun s(id: Int) = activity.getString(id)
    private fun dp(v: Int) = PlentyUi.dp(activity, v)

    /** Paints the bars from Make it yours. Called on resume. */
    fun colour() {
        if (!installed) return
        val bar = PlentyTheme.shownBarColor(activity)
        val on = PlentyTheme.onColor(bar)
        appBar.background = PlentyUi.rounded(activity, bar, 28, top = false)
        appBar.elevation = 0f
        toolbar.setBackgroundColor(android.graphics.Color.TRANSPARENT)
        activity.findViewById<MaterialTextView>(R.id.toolbarTitle)?.apply {
            setTextColor(on)
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        activity.findViewById<MaterialTextView>(R.id.toolbarSubtitle)?.apply {
            setTextColor(on)
            alpha = SUBTITLE_ALPHA
        }
        toolbar.navigationIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
        toolbar.overflowIcon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
        tintMenu(toolbar.menu)
        val pill = PlentyTheme.mix(bar, if (PlentyTheme.luminance(bar) > BAR_LIGHT) android.graphics.Color.BLACK else android.graphics.Color.WHITE, PILL_MIX)
        searchPill.background = PlentyUi.rounded(activity, pill, 24)
        (searchPill.getChildAt(0) as ImageView).imageTintList = ColorStateList.valueOf(on)
        // the search words as a hint, readable on the field (WCAG 4.5:1), the same way as every Plenty search box
        (searchPill.getChildAt(1) as TextView).let { hint ->
            hint.setTextColor(on)
            PlentyUi.readableHint(hint, pill)
        }
        bottom.colour()
        folders.colour()
        PlentyChrome.statusIcons(activity)
        activity.window.decorView.setBackgroundColor(activity.getProperBackgroundColor())
    }

    /** White (or black, on a light bar) icons on the top bar, and Sort on its own Plenty icon. */
    fun tintMenu(menu: Menu?) {
        if (menu == null || !installed) return
        val on = PlentyTheme.onColor(PlentyTheme.shownBarColor(activity))
        for (i in 0 until menu.size()) {
            val item = menu.getItem(i)
            item.icon?.let { DrawableCompat.setTint(DrawableCompat.wrap(it.mutate()), on) }
        }
    }

    /**
     * Plenty's top bar actions: Filter (funnel) and Sort with their own icons, always shown; search lives in the field
     * under the title, so its icon is hidden; compose is the New email button.
     */
    fun prepareMenu(menu: Menu?) {
        if (menu == null || !installed) return
        applyMenu(menu)
        // the message list's own menu is prepared after this: apply again once it's done
        toolbar.post { applyMenu(menu) }
    }

    private fun applyMenu(menu: Menu) {
        // search lives in the field under the title; its icon only shows while searching (Thunderbird's own search
        // box opens in the bar)
        menu.findItem(R.id.search)?.let {
            val box = it.actionView as? androidx.appcompat.widget.SearchView
            val open = box != null && !box.isIconified
            if (!open) searchRequested = false
            val searching = it.isActionViewExpanded || (open && (searchRequested || box!!.hasFocus() || box.query.isNotEmpty()))
            it.isVisible = searching
            // the field under the title gives way while Thunderbird's search box is open in the bar
            if (!messageShown && folders.view.visibility != View.VISIBLE) searchPill.visibility = if (searching) View.GONE else View.VISIBLE
        }
        menu.findItem(R.id.set_sort)?.apply {
            setIcon(R.drawable.pm_ic_sort)
            setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS)
        }
        if (menu.findItem(R.id.plenty_filter) == null && menu.findItem(R.id.set_sort) != null) {
            menu.add(Menu.NONE, R.id.plenty_filter, FILTER_ORDER, R.string.pm_filter).apply {
                setIcon(R.drawable.pm_ic_filter)
                setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS)
            }
        }
        menu.findItem(R.id.plenty_filter)?.isVisible = !messageShown && menu.findItem(R.id.set_sort)?.isVisible == true
        tintMenu(menu)
    }

    private fun searchPill() = LinearLayout(activity).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        minimumHeight = dp(48)
        setPadding(dp(14), 0, dp(14), 0)
        isClickable = true
        isFocusable = true
        contentDescription = s(R.string.pm_search_hint)
        addView(ImageView(activity).apply {
            setImageResource(R.drawable.pm_ic_search)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        }, LinearLayout.LayoutParams(dp(20), dp(20)))
        addView(PlentyUi.text(activity, "", 1f).apply {
            hint = s(R.string.pm_search_hint)
            setPadding(dp(10), 0, 0, 0)
            maxLines = 1
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        })
        setOnClickListener {
            toolbar.menu.findItem(R.id.search)?.isVisible = true
            visibility = View.GONE
            searchRequested = true
            host.searchMail()
        }
    }

    // ------------------------------------------------------------------ tabs

    private fun onTab(tab: String) {
        when (tab) {
            MAIL -> showMail()
            FOLDERS -> showFolders()
            ACCOUNTS -> openAccounts()
            SETTINGS -> openSettings()
        }
    }

    fun showMail() {
        if (!installed) return
        folders.view.visibility = View.GONE
        content.visibility = View.VISIBLE
        searchPill.visibility = if (messageShown) View.GONE else View.VISIBLE
        bottom.select(MAIL)
    }

    private fun showFolders() {
        folders.show(host.shownAccountId)
        folders.view.visibility = View.VISIBLE
        content.visibility = View.INVISIBLE
        searchPill.visibility = View.GONE
        bottom.select(FOLDERS)
    }

    /** The account sheet; the tab that was open stays selected underneath. */
    fun openAccounts() {
        val back = if (folders.view.visibility == View.VISIBLE) FOLDERS else MAIL
        bottom.select(ACCOUNTS)
        PlentyAccountSheet(activity, host).show { bottom.select(back) }
    }

    private fun openSettings() {
        val back = if (folders.view.visibility == View.VISIBLE) FOLDERS else MAIL
        activity.startActivity(Intent().setClassName(activity, SETTINGS_ACTIVITY))
        bottom.select(back)
    }

    /** The message list is showing: bars and search back. */
    fun onListShown() {
        messageShown = false
        if (!installed) return
        bottom.visibility = View.VISIBLE
        if (folders.view.visibility != View.VISIBLE) searchPill.visibility = View.VISIBLE
        ViewCompat.requestApplyInsets(content)
        activity.invalidateOptionsMenu()
    }

    /** A message is open full screen: the reading view gets the room. */
    fun onMessageShown() {
        messageShown = true
        if (!installed) return
        bottom.visibility = View.GONE
        searchPill.visibility = View.GONE
        folders.view.visibility = View.GONE
        content.visibility = View.VISIBLE
        ViewCompat.requestApplyInsets(content)
        activity.invalidateOptionsMenu()
    }

    /** Back on the Folders page goes to Mail first. Returns true if it did. */
    fun handleBack(): Boolean {
        if (installed && folders.view.visibility == View.VISIBLE) {
            showMail()
            return true
        }
        return false
    }

    /** The account picture on the left of the top bar. */
    fun accountIcon() = ContextCompat.getDrawable(activity, R.drawable.pm_ic_accounts)?.mutate()?.also {
        DrawableCompat.setTint(it, PlentyTheme.onColor(PlentyTheme.shownBarColor(activity)))
    }

    companion object {
        const val MAIL = "mail"
        const val FOLDERS = "folders"
        const val ACCOUNTS = "accounts"
        const val SETTINGS = "settings"
        const val SETTINGS_ACTIVITY = "org.plentysoftware.mail.MailSettingsActivity"
        private const val SUBTITLE_ALPHA = 0.85f
        private const val PILL_MIX = 0.16f
        private const val BAR_LIGHT = 0.4
        private const val FILTER_ORDER = 1
    }
}
