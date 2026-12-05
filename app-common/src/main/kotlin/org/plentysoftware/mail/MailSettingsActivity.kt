package org.plentysoftware.mail

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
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
import org.plentysoftware.ui.PlentyUi
import com.fsck.k9.ui.R as UiR
import org.fossify.commons.R as CommonsR

/**
 * Mail's settings, laid out like every Plenty app's: Mail's own first (accounts and every Thunderbird setting), then
 * Look and feel, Notifications, Plenty Connect, Backups and moving, Privacy and security, Help and About.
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
        id == ABOUT -> about()
        id == ConnectPage.ID -> connectPage()
        id == SharedPages.ADVANCED -> SharedPages.advanced(
            this,
            more = listOf(
                SettingsSection(
                    s(R.string.pm_section_mail),
                    listOf(general(R.string.pm_logs, UiR.drawable.pm_ic_bug, "debug_preferences")),
                ),
            ),
        )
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
                        SettingsRow.Page(s(R.string.pm_accounts), UiR.drawable.pm_ic_accounts, ACCOUNTS, summary = {
                            accounts().size.let { resources.getQuantityString(UiR.plurals.pm_n_accounts, it, it) }
                        }),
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
            connectRows = listOf(
                SettingsRow.Page(s(R.string.pm_backup), CommonsR.drawable.plenty_ic_backup, BACKUP, summary = { backupSummary() }),
            ),
            backupRows = listOf(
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
            // Mail's deleted mail goes to each account's Trash folder, on the mail server
            bin = false,
            helpUrl = "${PlentyMail.REPO}#readme",
            aboutPage = ABOUT,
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
                            AlertDialog.Builder(a)
                                .setMessage(getString(R.string.pm_account_remove_confirm, name(acc)))
                                .setPositiveButton(R.string.pm_account_remove) { _, _ ->
                                    GlobalContext.get().get<BackgroundAccountRemover>().removeAccountAsync(id)
                                    // back to the accounts list (or "Set up your first account" if that was the last)
                                    if (accounts().size <= 1) PlentyMail.next(a)
                                    a.finish()
                                }
                                .setNegativeButton(android.R.string.cancel, null)
                                .show()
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
    private fun connectPage(): SettingsPage {
        val shared = ConnectPage.page(
            activity = this,
            kinds = listOf(MailBackup.KIND to s(R.string.pm_kind_settings)),
            syncNow = { backUpNow() },
            redraw = { redraw() },
        )
        val note = SettingsSection(
            null,
            listOf(
                SettingsRow.Note(s(R.string.pm_backup_not_mail)),
                SettingsRow.Page(s(R.string.pm_backup), CommonsR.drawable.plenty_ic_backup, BACKUP, summary = { backupSummary() }),
            ),
        )
        return SettingsPage(shared.id, shared.title, shared.icon, shared.description, listOf(note) + shared.sections, shared.shape)
    }

    private fun backupSummary(): String? = when {
        !Connect.client(this).isJoined -> null
        !MailBackup.isOn(this) -> s(CommonsR.string.plenty_off)
        !MailBackup.hasPassphrase(this) -> s(R.string.pm_backup_need_passphrase)
        MailBackup.lastBackup(this) > 0 -> PlentyUi.ago(this, MailBackup.lastBackup(this)).toString()
        else -> s(R.string.pm_backup_never)
    }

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
                    s(R.string.pm_backup_passphrase),
                    s(R.string.pm_backup_passphrase_info),
                    value = { s(if (MailBackup.hasPassphrase(this)) R.string.pm_backup_passphrase_set else R.string.pm_backup_passphrase_none) },
                    icon = UiR.drawable.pm_ic_key,
                ) { a -> askPassphrase(a) },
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
        return SettingsPage(
            BACKUP, s(R.string.pm_backup), CommonsR.drawable.plenty_ic_backup, s(R.string.pm_backup_desc),
            listOf(
                SettingsSection(null, listOf(SettingsRow.Note(s(R.string.pm_backup_not_mail)), SettingsRow.Note(s(R.string.pm_backup_no_passwords)))),
                SettingsSection(null, rows),
                SettingsSection(
                    null,
                    listOf(
                        SettingsRow.Action(s(R.string.pm_backup_restore), s(R.string.pm_backup_restore_info), icon = UiR.drawable.pm_ic_restore) { a ->
                            a.startActivity(Intent(a, MailRestoreActivity::class.java))
                        },
                    ),
                ),
            ),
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
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            isSingleLine = true
        }
        val first = field(R.string.pm_backup_passphrase)
        val second = field(R.string.pm_backup_passphrase_again)
        val holder = LinearLayout(a).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(PlentyUi.dp(a, 20), PlentyUi.dp(a, 8), PlentyUi.dp(a, 20), 0)
            addView(PlentyUi.text(a, getString(R.string.pm_backup_passphrase_body), 0.95f))
            addView(first)
            addView(second)
        }
        val dialog = AlertDialog.Builder(a)
            .setTitle(R.string.pm_backup_passphrase_title)
            .setView(holder)
            .setPositiveButton(android.R.string.ok, null)
            .setNegativeButton(android.R.string.cancel, null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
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
                            redraw()
                        }
                    }
                }
                p2.fill(' ')
            }
        }
        dialog.show()
    }

    // ------------------------------------------------------------------ About

    private fun about(): SettingsPage {
        val version = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: ""
        } catch (_: Exception) {
            ""
        }
        return SettingsPage(
            ABOUT, s(CommonsR.string.plenty_about), CommonsR.drawable.plenty_ic_about, s(R.string.pm_about_desc),
            listOf(
                SettingsSection(
                    null,
                    listOf(
                        SettingsRow.Action(s(R.string.pm_version), value = { version }) {},
                        SettingsRow.Action(s(R.string.pm_website), value = { PlentyMail.WEBSITE.removePrefix("https://") }) { SharedPages.openLink(it, PlentyMail.WEBSITE) },
                        SettingsRow.Action(s(R.string.pm_source), value = { PlentyMail.REPO.removePrefix("https://") }) { SharedPages.openLink(it, PlentyMail.REPO) },
                        SettingsRow.Action(s(R.string.pm_privacy_policy)) { SharedPages.openLink(it, PlentyMail.PRIVACY) },
                    ),
                ),
                SettingsSection(
                    s(R.string.pm_about_built_on),
                    listOf(
                        SettingsRow.Note(s(R.string.pm_about_built_on_info)),
                        SettingsRow.Action(s(R.string.pm_about_tb)) { a -> PlentyHostActivity.start(a, PlentyHostActivity.ABOUT) },
                    ),
                ),
            ),
        )
    }

    companion object {
        private const val ACCOUNTS = "mail_accounts"
        private const val ACCOUNT = "mail_account:"
        private const val ENCRYPTION = "mail_encryption"
        private const val BACKUP = "mail_backup"
        private const val ABOUT = "mail_about"

        fun start(context: Context) {
            context.startActivity(Intent(context, MailSettingsActivity::class.java))
        }
    }
}
