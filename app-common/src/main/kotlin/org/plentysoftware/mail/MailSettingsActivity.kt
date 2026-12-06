package org.plentysoftware.mail

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import app.k9mail.feature.launcher.FeatureLauncherActivity
import app.k9mail.feature.launcher.FeatureLauncherTarget
import com.fsck.k9.ui.settings.account.AccountSettingsActivity
import com.fsck.k9.ui.settings.general.GeneralSettingsActivity
import net.thunderbird.app.common.R
import net.thunderbird.core.android.account.LegacyAccount
import net.thunderbird.core.android.account.LegacyAccountManager
import net.thunderbird.feature.account.settings.api.BackgroundAccountRemover
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.extensions.getProperTextColor
import org.fossify.commons.extensions.toast
import org.fossify.commons.helpers.ensureBackgroundThread
import org.koin.core.context.GlobalContext
import org.plentysoftware.connect.Connect
import org.plentysoftware.mail.ui.PlentyHostActivity
import org.plentysoftware.settings.ConnectPage
import org.plentysoftware.settings.PlentySettingsScreen
import org.plentysoftware.settings.SettingsPage
import org.plentysoftware.settings.SettingsRow
import org.plentysoftware.settings.SettingsSection
import org.plentysoftware.settings.SharedPages
import org.plentysoftware.sync.PlentySync
import org.plentysoftware.ui.PlentyAlertBuilder
import org.plentysoftware.ui.PlentyDialogs
import org.plentysoftware.ui.PlentyUi
import com.fsck.k9.ui.R as UiR
import org.fossify.commons.R as CommonsR

/**
 * Mail's settings, laid out like every Plenty app's (SharedPages.main): Plenty Connect, Your data and Backups, then
 * Mail's own (accounts and every Thunderbird setting), Notifications, Permissions, Look and feel, Privacy and
 * security, Advanced (Thunderbird's logs), Help and About.
 *
 * Thunderbird's settings pages are the same ones Thunderbird has (nothing is left out); they open from here under the
 * Plenty top bar.
 */
class MailSettingsActivity : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf<Int>()
    override fun getAppLauncherName() = ""
    override fun getRepositoryName() = null

    private lateinit var screen: PlentySettingsScreen

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        screen = PlentySettingsScreen(this, ::page) { row -> if (SharedPages.changesLook(row, this)) recreate() }
        screen.onCreate()
    }

    override fun onResume() {
        super.onResume()
        screen.onResume()
    }

    private fun s(id: Int) = getString(id)
    private fun redraw() = runOnUiThread { if (!isDestroyed) screen.draw() }

    private val accountManager get() = GlobalContext.get().get<LegacyAccountManager>()
    private fun accounts(): List<LegacyAccount> = accountManager.findAll().filter { it.isFinishedSetup }

    private fun page(id: String): SettingsPage? = when {
        id == PlentySettingsScreen.MAIN -> main()
        id == ACCOUNTS -> accountsPage()
        id.startsWith(ACCOUNT) -> accountPage(id.removePrefix(ACCOUNT))
        id == ENCRYPTION -> encryptionPage()
        id == BACKUP -> backupPage()
        id == ConnectPage.ID -> connectPage()
        // Plenty Connect keeps only Mail's settings, never email: said at the top of Your data too
        id == SharedPages.YOUR_DATA -> SharedPages.yourData(this, note = s(R.string.pm_data_note))
        id == SharedPages.PRIVACY -> SharedPages.privacy(
            this,
            { redraw() },
            more = listOf(
                SettingsSection(
                    s(R.string.pm_section_mail),
                    listOf(
                        general(R.string.pm_mail_privacy, UiR.drawable.pm_ic_eye, "privacy_preferences"),
                        SettingsRow.Page(s(R.string.pm_encryption), UiR.drawable.pm_ic_shield, ENCRYPTION),
                    ),
                ),
            ),
        )
        else -> SharedPages.shared(this, id) { redraw() }
    }

    /** A Thunderbird settings page (a screen of general_settings.xml), opened under the Plenty top bar. */
    private fun general(title: Int, icon: Int, rootKey: String) =
        SettingsRow.Action(s(title), icon = icon) { a -> GeneralSettingsActivity.start(a, rootKey) }

    private fun main(): SettingsPage {
        SharedPages.issuesUrl = "${PlentyMail.REPO}/issues"
        return SharedPages.main(
            context = this,
            icon = UiR.drawable.pm_ic_mail,
            description = s(R.string.pm_settings_desc),
            appSections = listOf(
                SettingsSection(
                    s(R.string.pm_section_mail),
                    listOf(
                        SettingsRow.Page(s(R.string.pm_accounts), UiR.drawable.pm_ic_accounts, ACCOUNTS),
                        general(R.string.pm_display, UiR.drawable.pm_ic_display, "display_preferences"),
                        general(R.string.pm_fonts, UiR.drawable.pm_ic_text, "font_size"),
                        general(R.string.pm_interaction, UiR.drawable.pm_ic_hand, "interaction_preferences"),
                        general(R.string.pm_swipe, UiR.drawable.pm_ic_swipe, "swipe_actions"),
                        general(R.string.pm_sync, UiR.drawable.pm_ic_refresh, "network_preferences"),
                    ),
                ),
            ),
            notificationRows = listOf(
                general(R.string.pm_mail_notifications, CommonsR.drawable.plenty_ic_bell, "notification_preferences"),
            ),
            // the Plenty Connect backup, Thunderbird's settings files and restoring: one Backups page
            backupsPage = BACKUP,
            // Mail's deleted mail goes to each account's Trash folder, on the mail server
            bin = false,
            // Thunderbird's logs and debugging: real developer settings
            advanced = listOf(
                SettingsSection(
                    s(R.string.pm_section_mail),
                    listOf(general(R.string.pm_logs, UiR.drawable.pm_ic_bug, "debug_preferences")),
                ),
            ),
            helpUrl = "${PlentyMail.REPO}#help",
            about = SharedPages.AboutInfo(
                sourceUrl = PlentyMail.REPO,
                credits = listOf(
                    s(R.string.pm_credit_thunderbird) to "https://github.com/thunderbird/thunderbird-android",
                    s(R.string.pm_credit_k9) to "https://k9mail.app/",
                ),
                extra = listOf(
                    SettingsRow.Action(s(R.string.pm_website), value = { PlentyMail.WEBSITE.removePrefix("https://").removeSuffix("/") }) {
                        SharedPages.openLink(it, PlentyMail.WEBSITE)
                    },
                    SettingsRow.Action(s(R.string.pm_privacy_policy)) { SharedPages.openLink(it, PlentyMail.PRIVACY) },
                    SettingsRow.Action(s(R.string.pm_about_tb), s(R.string.pm_about_built_on_info)) { a ->
                        PlentyHostActivity.start(a, PlentyHostActivity.ABOUT)
                    },
                ),
            ),
        )
    }

    // ------------------------------------------------------------------ Accounts

    private fun accountsPage() = SettingsPage(
        ACCOUNTS, s(R.string.pm_accounts), UiR.drawable.pm_ic_accounts, s(R.string.pm_accounts_desc),
        listOf(
            SettingsSection(
                null,
                accounts().map { acc ->
                    SettingsRow.Page(name(acc), UiR.drawable.pm_ic_accounts, ACCOUNT + acc.id.toString(), summary = { acc.email.takeIf { it != name(acc) } })
                },
            ),
            SettingsSection(
                null,
                listOf(
                    SettingsRow.Action(s(R.string.pm_add_account), icon = UiR.drawable.pm_ic_plus) { a ->
                        FeatureLauncherActivity.launch(a, FeatureLauncherTarget.AccountSetup)
                    },
                ),
            ),
        ),
    )

    private fun name(acc: LegacyAccount) = acc.profile.name.ifBlank { acc.name?.takeIf { it.isNotBlank() } ?: acc.email }

    private fun accountPage(uuid: String): SettingsPage? {
        val acc = accounts().firstOrNull { it.id.toString() == uuid } ?: return null
        val id = acc.id
        fun launch(target: FeatureLauncherTarget) = { a: Activity -> FeatureLauncherActivity.launch(a, target) }
        fun legacy(screen: String?) = { a: Activity -> AccountSettingsActivity.start(a, uuid, screen) }
        return SettingsPage(
            ACCOUNT + uuid, name(acc), UiR.drawable.pm_ic_accounts, acc.email,
            listOf(
                SettingsSection(
                    s(R.string.pm_account_section_mail),
                    listOf(
                        SettingsRow.Action(s(R.string.pm_account_general), icon = UiR.drawable.pm_ic_identity, onClick = launch(FeatureLauncherTarget.AccountSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_reading), icon = UiR.drawable.pm_ic_eye, onClick = launch(FeatureLauncherTarget.AccountReadingMailSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_composition), icon = UiR.drawable.pm_ic_pen, onClick = launch(FeatureLauncherTarget.AccountCompositionSettings(uuid))),
                        SettingsRow.Action(s(R.string.pm_account_identities), icon = UiR.drawable.pm_ic_identity, onClick = launch(FeatureLauncherTarget.AccountManageIdentities(uuid))),
                        SettingsRow.Action(s(R.string.pm_account_folders), icon = UiR.drawable.pm_ic_folder, onClick = legacy("folders")),
                        SettingsRow.Action(s(R.string.pm_account_search), icon = UiR.drawable.pm_ic_search, onClick = launch(FeatureLauncherTarget.AccountSearchSettings(id))),
                    ),
                ),
                SettingsSection(
                    s(R.string.pm_account_section_server),
                    listOf(
                        SettingsRow.Action(s(R.string.pm_account_fetching), icon = UiR.drawable.pm_ic_server, onClick = launch(FeatureLauncherTarget.AccountEditIncomingSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_fetching_mail), icon = UiR.drawable.pm_ic_inbox, onClick = launch(FeatureLauncherTarget.AccountFetchingMailSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_sending), icon = UiR.drawable.pm_ic_server, onClick = launch(FeatureLauncherTarget.AccountEditOutgoingSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_sending_mail), icon = UiR.drawable.pm_ic_sent, onClick = launch(FeatureLauncherTarget.AccountSendingMailSettings(id))),
                        SettingsRow.Action(s(R.string.pm_account_advanced), icon = CommonsR.drawable.plenty_ic_key, onClick = launch(FeatureLauncherTarget.AccountAdvancedFetchingMailSettings(id))),
                    ),
                ),
                SettingsSection(
                    s(R.string.pm_account_section_more),
                    listOf(
                        SettingsRow.Action(s(R.string.pm_account_sync), icon = CommonsR.drawable.plenty_ic_bell, onClick = launch(FeatureLauncherTarget.AccountSyncAndNotifications(id))),
                        SettingsRow.Action(s(R.string.pm_account_notifications), icon = CommonsR.drawable.plenty_ic_bell, onClick = legacy("notifications")),
                        SettingsRow.Action(s(R.string.pm_account_encryption), icon = UiR.drawable.pm_ic_shield, onClick = legacy("openpgp")),
                    ),
                ),
                SettingsSection(
                    null,
                    listOf(
                        SettingsRow.Action(s(R.string.pm_account_remove), s(R.string.pm_account_remove_info), danger = true) { a ->
                            PlentyDialogs.show(
                                a, s(R.string.pm_account_remove), getString(R.string.pm_account_remove_confirm, name(acc)),
                                s(R.string.pm_account_remove), {
                                    GlobalContext.get().get<BackgroundAccountRemover>().removeAccountAsync(id)
                                    // back to the accounts list (or "Set up your first account" if that was the last)
                                    if (accounts().size <= 1) PlentyMail.next(a)
                                    a.finish()
                                },
                                no = s(CommonsR.string.cancel),
                            )
                        },
                    ),
                ),
            ),
        )
    }

    private fun encryptionPage() = SettingsPage(
        ENCRYPTION, s(R.string.pm_encryption), UiR.drawable.pm_ic_shield, s(R.string.pm_encryption_desc),
        listOf(
            SettingsSection(
                null,
                accounts().map { acc ->
                    SettingsRow.Action(name(acc), value = { acc.email }, icon = UiR.drawable.pm_ic_shield) { a ->
                        AccountSettingsActivity.startCryptoSettings(a, acc.id.toString())
                    }
                },
            ),
        ),
    )

    // ------------------------------------------------------------------ Plenty Connect

    /** The shared Plenty Connect page, with what Mail keeps there said plainly at the top. */
    private fun connectPage(): SettingsPage = ConnectPage.page(
        activity = this,
        kinds = listOf(MailBackup.KIND to s(R.string.pm_kind_settings)),
        syncNow = { backUpNow() },
        redraw = { redraw() },
        note = s(R.string.pm_backup_not_mail),
        // nothing goes until there's a passphrase: the status card says so instead of "Synced"
        waitingFor = { if (MailBackup.hasPassphrase(this)) null else s(R.string.pm_waiting_passphrase) },
    )

    /**
     * Backups: the locked Plenty Connect backup (on or off, its passphrase, Back up now), restoring one (from Plenty
     * Connect or your other phone), and Thunderbird's own settings files (import, scan from a computer, export).
     */
    private fun backupPage(): SettingsPage {
        val joined = Connect.client(this).isJoined
        val rows = ArrayList<SettingsRow>()
        if (!joined) {
            rows.add(SettingsRow.Note(s(R.string.pm_backup_need_join)))
            rows.add(SettingsRow.Page(s(CommonsR.string.plenty_connect), CommonsR.drawable.plenty_ic_sync, ConnectPage.ID))
        } else {
            if (MailBackup.serverTooOld) rows.add(SettingsRow.Note(s(R.string.pm_backup_server_update)))
            rows.add(
                SettingsRow.Toggle(
                    title = s(R.string.pm_backup_on),
                    info = s(R.string.pm_backup_on_info),
                    get = { MailBackup.isOn(this) },
                    set = {
                        MailBackup.setOn(this, it)
                        if (it) MailBackup.maybeSync(this, true)
                    },
                ),
            )
            rows.add(
                SettingsRow.Action(
                    s(R.string.pm_backup_now),
                    value = { MailBackup.lastBackup(this).takeIf { it > 0 }?.let { PlentyUi.ago(this, it).toString() } ?: s(R.string.pm_backup_never) },
                    icon = CommonsR.drawable.plenty_ic_backup,
                    visible = { MailBackup.isOn(this) },
                ) { backUpNow() },
            )
        }
        // the passphrase also locks what goes to your other phone, so it's here joined or not
        rows.add(
            SettingsRow.Action(
                s(R.string.pm_backup_passphrase),
                s(R.string.pm_backup_passphrase_info),
                value = { s(if (MailBackup.hasPassphrase(this)) R.string.pm_backup_passphrase_set else R.string.pm_backup_passphrase_none) },
                icon = UiR.drawable.pm_ic_key,
            ) { a -> askPassphrase(a) },
        )
        return SharedPages.backups(
            this, BACKUP,
            listOf(
                SettingsSection(null, listOf(SettingsRow.Note(s(R.string.pm_backup_not_mail)), SettingsRow.Note(s(R.string.pm_backup_no_passwords)))),
                SettingsSection(s(R.string.pm_backup), rows),
                SettingsSection(
                    null,
                    listOf(
                        SettingsRow.Action(s(R.string.pm_backup_restore), s(R.string.pm_backup_restore_info), icon = UiR.drawable.pm_ic_restore) { a ->
                            a.startActivity(Intent(a, MailRestoreActivity::class.java))
                        },
                    ),
                ),
                SettingsSection(
                    s(R.string.pm_files_section),
                    listOf(
                        SettingsRow.Action(s(R.string.pm_import), s(R.string.pm_import_info), icon = CommonsR.drawable.plenty_ic_import) { a ->
                            PlentyHostActivity.start(a, PlentyHostActivity.IMPORT)
                        },
                        SettingsRow.Action(s(R.string.pm_scan), s(R.string.pm_scan_info), icon = UiR.drawable.pm_ic_qr) { a ->
                            PlentyHostActivity.start(a, PlentyHostActivity.SCAN)
                        },
                        SettingsRow.Action(s(R.string.pm_export), s(R.string.pm_export_info), icon = UiR.drawable.pm_ic_outbox) { a ->
                            PlentyHostActivity.start(a, PlentyHostActivity.EXPORT)
                        },
                    ),
                ),
            ),
            description = s(R.string.pm_backup_desc),
        )
    }

    private fun backUpNow() {
        if (!MailBackup.hasPassphrase(this)) {
            askPassphrase(this)
            return
        }
        toast(R.string.pm_backup_working)
        MailBackup.maybeSync(this, true, done = { problem ->
            runOnUiThread {
                toast(problem ?: s(R.string.pm_backup_done))
                redraw()
            }
        }, now = true)
    }

    /** Set or change the passphrase: typed twice, at least [MailBackup.MIN_PASSPHRASE] characters. */
    private fun askPassphrase(a: Activity) {
        fun field(hint: Int) = EditText(a).apply {
            this.hint = getString(hint)
            contentDescription = getString(hint)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            // a password box switches to a typewriter font: the page's own font, like every Plenty text box
            typeface = android.graphics.Typeface.DEFAULT
            isSingleLine = true
            minHeight = PlentyUi.dp(a, 52)
            importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_NO
            setTextColor(a.getProperTextColor())
            PlentyUi.readableHint(this)
        }
        val first = field(R.string.pm_backup_passphrase).apply { imeOptions = EditorInfo.IME_ACTION_NEXT }
        val second = field(R.string.pm_backup_passphrase_again).apply { imeOptions = EditorInfo.IME_ACTION_DONE }
        val holder = LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(PlentyUi.dp(a, 24), PlentyUi.dp(a, 4), PlentyUi.dp(a, 24), 0)
            addView(PlentyUi.text(a, getString(R.string.pm_backup_passphrase_body), 0.95f))
            addView(first)
            addView(second)
        }
        val dialog = PlentyAlertBuilder(a)
            .setTitle(R.string.pm_backup_passphrase_title)
            .setView(holder)
            .setPositiveButton(CommonsR.string.ok, null)
            .setNegativeButton(CommonsR.string.cancel, null)
            .create()
        dialog.setOnShowListener {
            // this listener replaces PlentyAlertBuilder's, so the Plenty look is put on here
            PlentyDialogs.style(a, dialog)
            val ok = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            second.setOnEditorActionListener { _, _, _ -> ok.performClick(); true }
            ok.setOnClickListener {
                val p1 = first.text.toString().toCharArray()
                val p2 = second.text.toString().toCharArray()
                when {
                    p1.size < MailBackup.MIN_PASSPHRASE -> first.error = getString(R.string.pm_backup_passphrase_short)
                    !p1.contentEquals(p2) -> second.error = getString(R.string.pm_backup_passphrase_mismatch)
                    else -> {
                        dialog.dismiss()
                        val app = applicationContext
                        ensureBackgroundThread {
                            MailBackup.setPassphrase(app, p1)
                            p1.fill(' ')
                            if (Connect.client(app).isJoined && MailBackup.isOn(app)) MailBackup.maybeSync(app, true, now = true)
                            // your other phone gets the newly locked backup soon
                            PlentySync.soon(app)
                            redraw()
                        }
                    }
                }
                p2.fill(' ')
            }
        }
        dialog.show()
    }

    companion object {
        private const val ACCOUNTS = "mail_accounts"
        private const val ACCOUNT = "mail_account:"
        private const val ENCRYPTION = "mail_encryption"
        private const val BACKUP = "mail_backup"

        fun start(context: Context) {
            context.startActivity(Intent(context, MailSettingsActivity::class.java))
        }
    }
}
