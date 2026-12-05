package org.plentysoftware.mail.ui

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.lifecycle.lifecycleScope
import app.k9mail.legacy.ui.folder.DisplayFolderRepository
import com.fsck.k9.ui.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import net.thunderbird.core.android.account.LegacyAccount
import net.thunderbird.core.android.account.LegacyAccountManager
import net.thunderbird.feature.mail.folder.FolderRole
import net.thunderbird.feature.mail.folder.FolderType
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor
import org.koin.core.context.GlobalContext
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi

/**
 * The account sheet (the Accounts tab, or the picture at the top left): All inboxes and each account with its unread
 * count, quick folders for the account you're in, Add an account and Manage accounts.
 */
class PlentyAccountSheet(private val activity: AppCompatActivity, private val host: PlentyMailHost) {
    private fun dp(v: Int) = PlentyUi.dp(activity, v)
    private fun s(id: Int) = activity.getString(id)

    private val accountManager get() = GlobalContext.get().get<LegacyAccountManager>()

    fun show(onClosed: () -> Unit) {
        val dialog = BottomSheetDialog(activity)
        val sheet = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(10), dp(16), dp(20))
            background = PlentyUi.rounded(activity, activity.getProperBackgroundColor(), 28, bottom = false)
        }
        sheet.addView(
            View(activity).apply { background = PlentyUi.rounded(activity, PlentyTheme.mix(activity.getProperTextColor(), activity.getProperBackgroundColor(), HANDLE), 3) },
            LinearLayout.LayoutParams(dp(40), dp(5)).apply { gravity = Gravity.CENTER_HORIZONTAL; bottomMargin = dp(8) },
        )
        val head = LinearLayout(activity).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        head.addView(
            PlentyUi.text(activity, s(R.string.pm_accounts_title), 1.45f, bold = true).apply {
                ViewCompat.setAccessibilityHeading(this, true)
                setPadding(dp(4), 0, 0, 0)
            },
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f),
        )
        head.addView(
            PlentyUi.iconButton(activity, org.fossify.commons.R.drawable.ic_cross_vector, s(R.string.pm_close), activity.getProperTextColor()) { dialog.dismiss() },
        )
        sheet.addView(head)

        val accounts = accountManager.findAll().filter { it.isFinishedSetup }
        val shown = host.shownAccountId
        val list = card(sheet)
        val badges = HashMap<String, TextView>()
        if (accounts.size > 1) {
            val b = accountRow(list, s(R.string.pm_all_inboxes), s(R.string.pm_every_account), "All", PlentyTheme.buttonColor(activity), shown == null) {
                dialog.dismiss()
                host.showUnified(FolderRole.INBOX)
            }
            badges[ALL] = b
        }
        accounts.forEach { acc ->
            val b = accountRow(list, name(acc), acc.email, PlentyUi.initials(name(acc)), acc.profile.color or OPAQUE, shown == acc.id) {
                dialog.dismiss()
                host.showAccount(acc.id)
            }
            badges[acc.id.toString()] = b
        }

        // Quick folders for the account you're in (or every account's, from All inboxes)
        val current = accounts.firstOrNull { it.id == shown }
        sheet.addView(
            PlentyUi.text(activity, s(R.string.pm_quick_folders), 0.9f, PlentyTheme.textAccent(activity), bold = true).apply {
                setPadding(dp(8), dp(14), 0, dp(8))
                ViewCompat.setAccessibilityHeading(this, true)
            },
        )
        val chips = FlowRow(activity)
        fun chip(label: String, open: () -> Unit) {
            chips.addView(
                PlentyUi.text(activity, label, 0.9f, bold = true).apply {
                    gravity = Gravity.CENTER
                    minHeight = dp(if (PlentyTheme.bigTouch(activity)) 48 else 40)
                    setPadding(dp(14), 0, dp(14), 0)
                    background = PlentyUi.rounded(activity, PlentyUi.cardColor(activity), 16)
                    contentDescription = label
                    setOnClickListener {
                        dialog.dismiss()
                        open()
                    }
                },
            )
        }
        val roles = listOf(
            FolderRole.INBOX to R.string.pm_unified_inbox,
            FolderRole.DRAFTS to R.string.pm_role_drafts,
            FolderRole.SENT to R.string.pm_role_sent,
            FolderRole.ARCHIVE to R.string.pm_role_archive,
            FolderRole.SPAM to R.string.pm_role_spam,
            FolderRole.TRASH to R.string.pm_role_trash,
        )
        if (current == null) {
            roles.forEach { (role, label) -> chip(s(label)) { host.showUnified(role) } }
        } else {
            val ids = mapOf(
                FolderRole.INBOX to current.inboxFolderId,
                FolderRole.DRAFTS to current.draftsFolderId,
                FolderRole.SENT to current.sentFolderId,
                FolderRole.ARCHIVE to current.archiveFolderId,
                FolderRole.SPAM to current.spamFolderId,
                FolderRole.TRASH to current.trashFolderId,
            )
            roles.forEach { (role, label) ->
                val id = ids[role] ?: return@forEach
                chip(if (role == FolderRole.INBOX) s(R.string.pm_role_inbox) else s(label)) { host.showFolder(current.id, id) }
            }
        }
        sheet.addView(chips, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        val more = card(sheet)
        action(more, R.drawable.pm_ic_plus, s(R.string.pm_add_account)) {
            dialog.dismiss()
            host.addAnAccount()
        }
        action(more, R.drawable.pm_ic_accounts, s(R.string.pm_manage_accounts)) {
            dialog.dismiss()
            activity.startActivity(
                Intent().setClassName(activity, PlentyMailHome.SETTINGS_ACTIVITY).putExtra(SETTINGS_PAGE, ACCOUNTS_PAGE),
            )
        }
        sheet.addView(
            PlentyUi.text(activity, s(R.string.pm_accounts_tip), 0.85f).apply {
                alpha = TIP_ALPHA
                setPadding(dp(6), dp(10), dp(6), 0)
            },
        )

        val scroll = ScrollView(activity).apply { addView(sheet) }
        dialog.setContentView(scroll)
        // the sheet draws its own rounded background
        (scroll.parent as? View)?.setBackgroundColor(Color.TRANSPARENT)
        dialog.behavior.state = BottomSheetBehavior.STATE_EXPANDED
        dialog.setOnDismissListener { onClosed() }
        dialog.show()

        // unread counts, filled in when they're ready
        activity.lifecycleScope.launch {
            val repo = GlobalContext.get().get<DisplayFolderRepository>()
            var total = 0
            accounts.forEach { acc ->
                val n = try {
                    repo.getDisplayFoldersFlow(acc.id).first().filter { it.folder.type == FolderType.INBOX }.sumOf { it.unreadMessageCount }
                } catch (_: Exception) {
                    0
                }
                total += n
                badges[acc.id.toString()]?.let { setBadge(it, n) }
            }
            badges[ALL]?.let { setBadge(it, total) }
        }
    }

    private fun name(acc: LegacyAccount) = acc.profile.name.ifBlank { acc.name?.takeIf { it.isNotBlank() } ?: acc.email }

    private fun card(parent: LinearLayout) = LinearLayout(activity).apply {
        orientation = LinearLayout.VERTICAL
        PlentyUi.card(this, 20)
        clipToOutline = true
        parent.addView(this, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(10) })
    }

    private fun divider(card: LinearLayout, inset: Int) {
        if (card.childCount == 0) return
        card.addView(
            View(activity).apply { setBackgroundColor(PlentyTheme.mix(activity.getProperTextColor(), activity.getProperBackgroundColor(), DIVIDER)) },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1).apply { leftMargin = dp(inset) },
        )
    }

    private fun ripple() = android.util.TypedValue().let { tv ->
        activity.theme.resolveAttribute(android.R.attr.selectableItemBackground, tv, true)
        androidx.core.content.ContextCompat.getDrawable(activity, tv.resourceId)
    }

    private fun accountRow(card: LinearLayout, title: String, sub: String, initials: String, colour: Int, selected: Boolean, onClick: () -> Unit): TextView {
        divider(card, 70)
        val accent = PlentyTheme.buttonColor(activity)
        val line = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(64)
            setPadding(dp(14), dp(8), dp(14), dp(8))
            isClickable = true
            isFocusable = true
            isSelected = selected
            contentDescription = "$title, $sub"
            background = if (selected) PlentyUi.rounded(activity, PlentyTheme.mix(accent, PlentyUi.cardColor(activity), SELECTED), 0) else ripple()
            setOnClickListener { onClick() }
        }
        val avatar = TextView(activity).apply {
            text = initials
            gravity = Gravity.CENTER
            setTextColor(PlentyTheme.onColor(colour))
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            textSize = AVATAR_TEXT
            background = PlentyUi.rounded(activity, colour, 20)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        }
        line.addView(avatar, LinearLayout.LayoutParams(dp(40), dp(40)))
        val texts = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, dp(8), 0)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        }
        texts.addView(PlentyUi.text(activity, title, 1f, bold = true).apply { maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
        texts.addView(PlentyUi.text(activity, sub, 0.82f).apply { alpha = SUB_ALPHA; maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END })
        line.addView(texts, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        val badge = TextView(activity).apply {
            visibility = View.GONE
            gravity = Gravity.CENTER
            minWidth = dp(28)
            setPadding(dp(7), dp(2), dp(7), dp(2))
            textSize = BADGE_TEXT
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            setTextColor(if (selected) PlentyTheme.onColor(accent) else PlentyTheme.textAccent(activity))
            background = PlentyUi.rounded(activity, if (selected) accent else PlentyTheme.mix(accent, PlentyUi.cardColor(activity), BADGE_MIX), 12)
        }
        line.addView(badge)
        card.addView(line, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        return badge
    }

    private fun setBadge(badge: TextView, n: Int) {
        badge.visibility = if (n > 0) View.VISIBLE else View.GONE
        badge.text = if (n > MAX_BADGE) "$MAX_BADGE+" else n.toString()
        (badge.parent as? View)?.let { line ->
            if (n > 0) line.contentDescription = "${line.contentDescription}, " + activity.resources.getQuantityString(R.plurals.pm_n_unread, n, n)
        }
    }

    private fun action(card: LinearLayout, icon: Int, label: String, onClick: () -> Unit) {
        divider(card, 66)
        val accent = PlentyTheme.buttonColor(activity)
        val line = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            minimumHeight = dp(56)
            setPadding(dp(16), dp(6), dp(16), dp(6))
            isClickable = true
            isFocusable = true
            contentDescription = label
            background = ripple()
            setOnClickListener { onClick() }
        }
        val tile = FrameLayout(activity).apply {
            background = PlentyUi.rounded(activity, accent, 10)
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
        }
        tile.addView(
            ImageView(activity).apply {
                setImageResource(icon)
                imageTintList = ColorStateList.valueOf(PlentyTheme.onColor(accent))
            },
            FrameLayout.LayoutParams(dp(20), dp(20), Gravity.CENTER),
        )
        line.addView(tile, LinearLayout.LayoutParams(dp(36), dp(36)))
        line.addView(
            PlentyUi.text(activity, label, 1f).apply {
                setPadding(dp(14), 0, 0, 0)
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            },
        )
        card.addView(line, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }

    private companion object {
        const val ALL = "all"
        const val OPAQUE = 0xFF000000.toInt()
        const val HANDLE = 0.75f
        const val DIVIDER = 0.88f
        const val SELECTED = 0.85f
        const val BADGE_MIX = 0.8f
        const val SUB_ALPHA = 0.75f
        const val TIP_ALPHA = 0.7f
        const val AVATAR_TEXT = 14f
        const val BADGE_TEXT = 12f
        const val MAX_BADGE = 999
        const val SETTINGS_PAGE = "plenty_settings_page"
        const val ACCOUNTS_PAGE = "mail_accounts"
    }
}

/** Chips that wrap onto the next line when they run out of room. */
private class FlowRow(context: android.content.Context) : ViewGroup(context) {
    private val gap = PlentyUi.dp(context, 8)

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        var x = 0
        var y = 0
        var rowHeight = 0
        for (i in 0 until childCount) {
            val c = getChildAt(i)
            measureChild(c, MeasureSpec.makeMeasureSpec(width, MeasureSpec.AT_MOST), heightMeasureSpec)
            if (x > 0 && x + c.measuredWidth > width) {
                x = 0
                y += rowHeight + gap
                rowHeight = 0
            }
            x += c.measuredWidth + gap
            rowHeight = maxOf(rowHeight, c.measuredHeight)
        }
        setMeasuredDimension(width, y + rowHeight)
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        val width = r - l
        var x = 0
        var y = 0
        var rowHeight = 0
        for (i in 0 until childCount) {
            val c = getChildAt(i)
            if (x > 0 && x + c.measuredWidth > width) {
                x = 0
                y += rowHeight + gap
                rowHeight = 0
            }
            c.layout(x, y, x + c.measuredWidth, y + c.measuredHeight)
            x += c.measuredWidth + gap
            rowHeight = maxOf(rowHeight, c.measuredHeight)
        }
    }
}
