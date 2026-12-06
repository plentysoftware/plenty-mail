package org.plentysoftware.mail.ui

import android.content.res.ColorStateList
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.lifecycle.lifecycleScope
import app.k9mail.legacy.ui.folder.DisplayFolder
import app.k9mail.legacy.ui.folder.DisplayFolderRepository
import com.fsck.k9.ui.R
import com.fsck.k9.ui.managefolders.ManageFoldersActivity
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import net.thunderbird.core.android.account.LegacyAccount
import net.thunderbird.core.android.account.LegacyAccountManager
import net.thunderbird.feature.account.AccountId
import net.thunderbird.feature.mail.folder.FolderRole
import net.thunderbird.feature.mail.folder.FolderType
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor
import org.koin.core.context.GlobalContext
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi

/**
 * The Folders tab: your accounts as chips across the top (All, then each account), and the folders of the one picked
 * as Plenty cards, with unread counts. "All" shows every account's Inbox, Drafts, Sent and so on together.
 */
class PlentyFoldersPage(
    private val activity: AppCompatActivity,
    private val host: PlentyMailHost,
    private val onOpened: () -> Unit,
) {
    private val scroll = ScrollView(activity).apply { isFillViewport = true }
    private val page = LinearLayout(activity).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(14), dp(16), dp(24))
    }
    val view: View get() = scroll

    /** null: All accounts. */
    private var accountId: AccountId? = null
    private var job: Job? = null
    private var folders: List<DisplayFolder> = emptyList()
    private var loaded = false

    init {
        scroll.addView(page)
    }

    private val accountManager get() = GlobalContext.get().get<LegacyAccountManager>()
    private val repository get() = GlobalContext.get().get<DisplayFolderRepository>()

    private fun dp(v: Int) = PlentyUi.dp(activity, v)
    private fun s(id: Int) = activity.getString(id)

    private fun accounts(): List<LegacyAccount> = accountManager.findAll().filter { it.isFinishedSetup }

    fun show(shown: AccountId?) {
        val all = accounts()
        accountId = when {
            shown != null && all.any { it.id == shown } -> shown
            all.size == 1 -> all.first().id
            else -> null
        }
        load()
    }

    fun refresh() = load()

    fun colour() {
        scroll.setBackgroundColor(activity.getProperBackgroundColor())
        if (scroll.visibility == View.VISIBLE) draw()
    }

    private fun load() {
        job?.cancel()
        loaded = false
        folders = emptyList()
        draw()
        val id = accountId ?: run {
            loaded = true
            draw()
            return
        }
        job = activity.lifecycleScope.launch {
            repository.getDisplayFoldersFlow(id).collect { list ->
                folders = list
                loaded = true
                draw()
            }
        }
    }

    private fun draw() {
        page.removeAllViews()
        scroll.setBackgroundColor(activity.getProperBackgroundColor())
        val all = accounts()
        if (all.size > 1) chips(all)
        val id = accountId
        if (id == null) {
            card(
                listOf(
                    Row(R.drawable.pm_ic_inbox, s(R.string.pm_unified_inbox), 0) { host.showUnified(FolderRole.INBOX) },
                    Row(R.drawable.pm_ic_draft, s(R.string.pm_role_drafts), 0) { host.showUnified(FolderRole.DRAFTS) },
                    Row(R.drawable.pm_ic_sent, s(R.string.pm_role_sent), 0) { host.showUnified(FolderRole.SENT) },
                    Row(R.drawable.pm_ic_archive, s(R.string.pm_role_archive), 0) { host.showUnified(FolderRole.ARCHIVE) },
                    Row(R.drawable.pm_ic_spam, s(R.string.pm_role_spam), 0) { host.showUnified(FolderRole.SPAM) },
                    Row(R.drawable.pm_ic_trash, s(R.string.pm_role_trash), 0) { host.showUnified(FolderRole.TRASH) },
                ),
            )
            note(s(R.string.pm_folders_all_note))
            return
        }
        if (!loaded) return
        if (folders.isEmpty()) {
            note(s(R.string.pm_folders_none))
        } else {
            val (top, rest) = folders.partition { it.isInTopGroup || it.folder.type != FolderType.REGULAR }
            if (top.isNotEmpty()) card(top.map { row(id, it) })
            if (rest.isNotEmpty()) {
                label(s(R.string.pm_folders_more))
                card(rest.map { row(id, it) })
            }
        }
        card(
            listOf(
                Row(R.drawable.pm_ic_folder, s(R.string.pm_folders_manage), 0) {
                    ManageFoldersActivity.launch(activity, id)
                },
            ),
        )
    }

    private class Row(val icon: Int, val name: String, val unread: Int, val onClick: () -> Unit)

    private fun row(accountId: AccountId, f: DisplayFolder) = Row(iconFor(f.folder.type), f.folder.name, f.unreadMessageCount) {
        host.showFolder(accountId, f.folder.id)
    }

    private fun iconFor(type: FolderType) = when (type) {
        FolderType.INBOX -> R.drawable.pm_ic_inbox
        FolderType.OUTBOX -> R.drawable.pm_ic_outbox
        FolderType.SENT -> R.drawable.pm_ic_sent
        FolderType.TRASH -> R.drawable.pm_ic_trash
        FolderType.DRAFTS -> R.drawable.pm_ic_draft
        FolderType.ARCHIVE -> R.drawable.pm_ic_archive
        FolderType.SPAM -> R.drawable.pm_ic_spam
        else -> R.drawable.pm_ic_folder
    }

    private fun chips(all: List<LegacyAccount>) {
        val row = LinearLayout(activity).apply { orientation = LinearLayout.HORIZONTAL }
        fun chip(label: String, on: Boolean, pick: () -> Unit) {
            val accent = PlentyTheme.buttonColor(activity)
            row.addView(
                PlentyUi.text(activity, label, 0.92f, color = if (on) PlentyTheme.onColor(accent) else activity.getProperTextColor(), bold = on).apply {
                    gravity = Gravity.CENTER
                    minHeight = dp(if (PlentyTheme.bigTouch(activity)) 56 else 48)
                    setPadding(dp(16), 0, dp(16), 0)
                    background = PlentyUi.rounded(activity, if (on) accent else PlentyUi.cardColor(activity), 20)
                    isSelected = on
                    contentDescription = label
                    setOnClickListener { pick() }
                },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { rightMargin = dp(8) },
            )
        }
        chip(s(R.string.pm_folders_everything), accountId == null) {
            accountId = null
            load()
        }
        all.forEach { acc ->
            chip(acc.profile.name.ifBlank { acc.email }, accountId == acc.id) {
                accountId = acc.id
                load()
            }
        }
        page.addView(
            HorizontalScrollView(activity).apply {
                isHorizontalScrollBarEnabled = false
                addView(row)
            },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp(12) },
        )
    }

    private fun label(text: String) {
        page.addView(
            PlentyUi.text(activity, text, 0.9f, PlentyTheme.textAccent(activity), bold = true).apply {
                setPadding(dp(8), dp(10), 0, dp(8))
                ViewCompat.setAccessibilityHeading(this, true)
            },
        )
    }

    private fun note(text: String) {
        page.addView(
            PlentyUi.text(activity, text, 0.92f).apply {
                alpha = NOTE_ALPHA
                setPadding(dp(8), dp(4), dp(8), dp(12))
            },
        )
    }

    private fun card(rows: List<Row>) {
        val card = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            PlentyUi.card(this, 20)
            clipToOutline = true
        }
        val text = activity.getProperTextColor()
        val accent = PlentyTheme.textAccent(activity)
        rows.forEachIndexed { i, r ->
            if (i > 0) {
                card.addView(
                    View(activity).apply { setBackgroundColor(PlentyTheme.mix(text, activity.getProperBackgroundColor(), DIVIDER)) },
                    LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1).apply { leftMargin = dp(56) },
                )
            }
            val line = LinearLayout(activity).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                minimumHeight = dp(if (PlentyTheme.bigTouch(activity)) 64 else 56)
                setPadding(dp(16), dp(4), dp(14), dp(4))
                isClickable = true
                isFocusable = true
                contentDescription = if (r.unread > 0) activity.resources.getQuantityString(R.plurals.pm_n_unread, r.unread, r.unread).let { "${r.name}, $it" } else r.name
                background = android.util.TypedValue().let { tv ->
                    activity.theme.resolveAttribute(android.R.attr.selectableItemBackground, tv, true)
                    androidx.core.content.ContextCompat.getDrawable(activity, tv.resourceId)
                }
                setOnClickListener {
                    r.onClick()
                    onOpened()
                }
            }
            line.addView(
                ImageView(activity).apply {
                    setImageResource(r.icon)
                    imageTintList = ColorStateList.valueOf(accent)
                    importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                },
                LinearLayout.LayoutParams(dp(22), dp(22)),
            )
            line.addView(
                PlentyUi.text(activity, r.name, 1f, bold = r.unread > 0).apply {
                    maxLines = 1
                    ellipsize = android.text.TextUtils.TruncateAt.END
                    setPadding(dp(18), 0, dp(8), 0)
                    importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                },
                LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f),
            )
            if (r.unread > 0) line.addView(badge(r.unread))
            card.addView(line, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        }
        page.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp(12) })
    }

    private fun badge(n: Int): View {
        val accent = PlentyTheme.buttonColor(activity)
        return FrameLayout(activity).apply {
            background = PlentyUi.rounded(activity, accent, 12)
            setPadding(dp(8), dp(2), dp(8), dp(2))
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            addView(TextView(activity).apply {
                text = if (n > MAX_BADGE) "$MAX_BADGE+" else n.toString()
                setTextColor(PlentyTheme.onColor(accent))
                textSize = BADGE_TEXT
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })
        }
    }

    private companion object {
        const val NOTE_ALPHA = 0.75f
        const val DIVIDER = 0.88f
        const val MAX_BADGE = 999
        const val BADGE_TEXT = 12f
    }
}
