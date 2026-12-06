package org.plentysoftware.mail

import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import net.thunderbird.app.common.R
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor
import org.fossify.commons.helpers.ensureBackgroundThread
import org.plentysoftware.connect.Connect
import org.plentysoftware.mail.ui.PlentyChrome
import org.plentysoftware.mail.ui.PlentyHostActivity
import org.plentysoftware.share.PlentyScanActivity
import org.plentysoftware.sync.PlentySync
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyTopBar
import org.plentysoftware.ui.PlentyUi

/**
 * Restore your accounts: the locked backups your other phone sent (Other ways to sync), and your Mail backups on
 * Plenty Connect (one per phone), newest first. Pick one, type its passphrase, and Mail's import screen opens with its
 * accounts, where you type each account's password.
 */
class MailRestoreActivity : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf<Int>()
    override fun getAppLauncherName() = ""
    override fun getRepositoryName() = null

    private lateinit var top: PlentyTopBar
    private lateinit var page: LinearLayout
    private var backups: List<MailBackup.Backup>? = null
    private var problem: String? = null
    private var picked: String? = null
    private var working = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        top = PlentyTopBar(this).apply {
            setTitle(getString(R.string.pm_restore_page_title))
            showBack { finish() }
        }
        root.addView(top)
        val scroll = ScrollView(this).apply { isFillViewport = true }
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(24))
        }
        scroll.addView(page)
        root.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)
        root.setBackgroundColor(getProperBackgroundColor())
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, insets ->
            ViewCompat.dispatchApplyWindowInsets(top, insets)
            val nav = insets.getInsets(WindowInsetsCompat.Type.navigationBars() or WindowInsetsCompat.Type.ime())
            scroll.setPadding(0, 0, 0, nav.bottom)
            WindowInsetsCompat.CONSUMED
        }
        picked = savedInstanceState?.getString("picked")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("picked", picked)
    }

    override fun onResume() {
        super.onResume()
        top.colour()
        PlentyChrome.statusIcons(this)
        load()
    }

    private fun dp(v: Int) = PlentyUi.dp(this, v)

    private fun load() {
        if (!Connect.client(this).isJoined) {
            backups = emptyList()
            problem = null
            draw()
            return
        }
        if (backups != null) {
            draw()
            return
        }
        draw()
        ensureBackgroundThread {
            val result = try {
                MailBackup.list(applicationContext) to null
            } catch (e: Exception) {
                emptyList<MailBackup.Backup>() to (e.message ?: e.javaClass.simpleName)
            }
            runOnUiThread {
                backups = result.first
                problem = result.second
                if (!isFinishing) draw()
            }
        }
    }

    private fun draw() {
        page.removeAllViews()
        page.addView(PlentyUi.text(this, getString(R.string.pm_restore_page_body), 1f).apply { alpha = 0.85f; setPadding(dp(4), 0, dp(4), dp(12)) })
        // backups your other phone sent (Other ways to sync): no server needed
        val peers = MailSync.received(this)
        if (peers.isNotEmpty() || PlentySync.isSetUp(this)) {
            label(getString(R.string.pm_restore_peers))
            if (peers.isEmpty()) note(getString(R.string.pm_restore_peers_none)) else peers.forEach { backupCard(it) }
            label(getString(R.string.pm_restore_server))
        }
        val joined = Connect.client(this).isJoined
        val list = backups
        when {
            !joined -> {
                note(getString(R.string.pm_restore_not_joined))
                action(getString(R.string.pm_first_join)) { PlentyScanActivity.start(this, PlentyScanActivity.JOIN) }
            }
            list == null -> {
                note(getString(R.string.pm_restore_loading))
                page.addView(
                    ProgressBar(this).apply {
                        isIndeterminate = true
                        contentDescription = getString(R.string.pm_restore_loading)
                    },
                    LinearLayout.LayoutParams(dp(40), dp(40)).apply { gravity = Gravity.CENTER_HORIZONTAL; topMargin = dp(8) },
                )
            }
            problem != null -> note(problem!!)
            list.isEmpty() -> note(getString(R.string.pm_restore_none))
            else -> list.forEach { backupCard(it) }
        }
        action(getString(R.string.pm_restore_file)) { PlentyHostActivity.start(this, PlentyHostActivity.IMPORT) }
        page.addView(PlentyUi.text(this, getString(R.string.pm_backup_no_passwords), 0.9f).apply { alpha = 0.75f; setPadding(dp(4), dp(16), dp(4), 0) })
    }

    private fun label(text: String) {
        page.addView(
            PlentyUi.text(this, text, 0.9f, PlentyTheme.textAccent(this), bold = true).apply {
                setPadding(dp(8), dp(10), 0, dp(8))
                ViewCompat.setAccessibilityHeading(this, true)
            },
        )
    }

    private fun note(text: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            PlentyUi.card(this, 20)
        }
        card.addView(PlentyUi.text(this, text, 0.98f))
        page.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp(10) })
    }

    private fun action(label: String, onClick: () -> Unit) {
        page.addView(
            TextView(this).apply {
                text = label
                gravity = Gravity.CENTER
                setTypeface(typeface, Typeface.BOLD)
                textSize = BUTTON_TEXT
                minHeight = dp(52)
                setTextColor(PlentyTheme.textAccent(this@MailRestoreActivity))
                isClickable = true
                isFocusable = true
                contentDescription = label
                setOnClickListener { onClick() }
            },
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(4) },
        )
    }

    private fun backupCard(b: MailBackup.Backup) {
        val open = picked == b.id
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            PlentyUi.card(this, 20)
            isClickable = true
            isFocusable = true
            minimumHeight = dp(56)
            isSelected = open
            setOnClickListener {
                if (working) return@setOnClickListener
                picked = if (open) null else b.id
                draw()
            }
        }
        val when_ = if (b.at > 0) PlentyUi.ago(this, b.at) else ""
        card.addView(PlentyUi.text(this, b.device.ifBlank { "Phone" }, 1.05f, bold = true))
        card.addView(
            PlentyUi.text(
                this,
                getString(R.string.pm_restore_backup_line, resources.getQuantityString(R.plurals.pm_restore_accounts, b.accounts, b.accounts), when_),
                0.9f,
            ).apply { alpha = 0.8f },
        )
        if (open) {
            val field = EditText(this).apply {
                hint = getString(R.string.pm_restore_passphrase_hint)
                contentDescription = getString(R.string.pm_restore_passphrase_hint)
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                typeface = Typeface.DEFAULT
                imeOptions = EditorInfo.IME_ACTION_DONE
                setTextColor(getProperTextColor())
                PlentyUi.readableHint(this)
                isSingleLine = true
                minHeight = dp(52)
                importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_YES
            }
            card.addView(field, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(10) })
            val status = PlentyUi.text(this, "", 0.92f).apply { visibility = View.GONE }
            card.addView(status)
            val accent = PlentyTheme.buttonColor(this)
            val button = TextView(this).apply {
                text = getString(R.string.pm_restore_button)
                gravity = Gravity.CENTER
                setTypeface(typeface, Typeface.BOLD)
                textSize = BUTTON_TEXT
                minHeight = dp(52)
                setTextColor(PlentyTheme.onColor(accent))
                background = PlentyUi.rounded(this@MailRestoreActivity, accent, 26)
                isClickable = true
                isFocusable = true
            }
            card.addView(button, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(10) })
            val go = {
                val pass = field.text.toString().toCharArray()
                if (pass.isNotEmpty() && !working) {
                    working = true
                    status.visibility = View.VISIBLE
                    status.text = getString(R.string.pm_restore_working)
                    status.announceForAccessibility(status.text)
                    PlentyUi.hideKeyboard(field)
                    restore(b, pass) { problem ->
                        working = false
                        status.text = problem
                        status.announceForAccessibility(problem)
                    }
                }
            }
            button.setOnClickListener { go() }
            field.setOnEditorActionListener { _, _, _ -> go(); true }
            field.requestFocus()
        }
        page.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = dp(10) })
    }

    private fun restore(b: MailBackup.Backup, pass: CharArray, failed: (String) -> Unit) {
        val app = applicationContext
        ensureBackgroundThread {
            val result: Pair<Uri?, String?> = try {
                val contents = MailBackup.open(b, pass)
                PlentyLook.import(app, contents.look)
                // the same passphrase locks this phone's own backups from now on
                if (pass.size >= MailBackup.MIN_PASSPHRASE) MailBackup.setPassphrase(app, pass)
                Uri.fromFile(MailData.stage(app, contents.thunderbirdSettings)) to null
            } catch (_: MailBackup.WrongPassphrase) {
                null to getString(R.string.pm_restore_wrong)
            } catch (e: Exception) {
                null to getString(R.string.pm_restore_failed, e.message ?: e.javaClass.simpleName)
            } finally {
                pass.fill(' ')
            }
            runOnUiThread {
                val file = result.first
                if (file != null) {
                    PlentyHostActivity.start(this, PlentyHostActivity.IMPORT, file)
                    finish()
                } else {
                    failed(result.second ?: "")
                }
            }
        }
    }

    private companion object {
        const val BUTTON_TEXT = 17f
    }
}
