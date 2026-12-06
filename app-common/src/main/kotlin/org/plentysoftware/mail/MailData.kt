package org.plentysoftware.mail

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.fsck.k9.preferences.SettingsExporter
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.runBlocking
import net.thunderbird.app.common.R
import net.thunderbird.core.android.account.LegacyAccountManager
import org.koin.core.context.GlobalContext
import org.plentysoftware.mail.ui.PlentyHostActivity
import org.plentysoftware.share.PlentyDataSource
import org.plentysoftware.share.PlentyExport

/**
 * Move your data, Export everything and Send to a phone nearby: Mail's accounts and settings as a Thunderbird
 * settings file (the same file K-9 Mail and Thunderbird import). Passwords are left out. Never email: that stays on
 * your mail server.
 */
object MailData : PlentyDataSource {
    override val appName = "Plenty Mail"
    override val kind = "settings"
    private const val MAX_IMPORT = 8 * 1024 * 1024

    override fun export(context: Context): PlentyExport {
        val exporter = GlobalContext.get().get<SettingsExporter>()
        val uuids = GlobalContext.get().get<LegacyAccountManager>().findAll().filter { it.isFinishedSetup }.map { it.id.toString() }.toSet()
        val out = ByteArrayOutputStream()
        // Thunderbird's exporter can fail with an Error (not an Exception), which nothing on the way up catches: it
        // closed Mail during Move to a new phone (household check, 0.20.1). Said in plain words instead, so Move
        // leaves this part out, still moves the rest, and says so.
        try {
            runBlocking { exporter.exportPreferences(out, true, uuids, false) }
        } catch (e: Throwable) {
            if (e is kotlinx.coroutines.CancellationException) throw e
            throw IllegalStateException(context.getString(R.string.pm_export_failed), e)
        }
        val name = "plenty-mail-settings-" + SimpleDateFormat("yyyy-MM-dd-HHmm", Locale.US).format(Date()) + ".k9s"
        return PlentyExport(name, "application/octet-stream", out.toByteArray())
    }

    /** "2 accounts" on the card in Choose what to export (their settings, never email or passwords). */
    override fun partLine(context: Context, part: String): String? = try {
        val n = GlobalContext.get().get<LegacyAccountManager>().findAll().count { it.isFinishedSetup }
        context.resources.getQuantityString(R.plurals.pm_restore_accounts, n, n)
    } catch (_: Exception) {
        null
    }

    /** A settings file: opens Mail's import screen with it, where you pick the accounts and type their passwords. */
    override fun import(context: Context, bytes: ByteArray, name: String?): String? {
        val text = bytes.copyOfRange(0, minOf(bytes.size, HEAD)).toString(Charsets.UTF_8)
        if (bytes.size > MAX_IMPORT || !text.contains("<k9settings")) {
            throw IllegalArgumentException(context.getString(R.string.pm_data_not_mail))
        }
        val file = stage(context, bytes)
        context.startActivity(
            Intent(context, PlentyHostActivity::class.java)
                .putExtra("what", PlentyHostActivity.IMPORT)
                .setData(Uri.fromFile(file))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
        return null
    }

    /** Keeps a settings file in Mail's own cache for the import screen to read (one at a time, replaced each time). */
    fun stage(context: Context, bytes: ByteArray): File {
        val dir = File(context.cacheDir, "plenty_import").apply { mkdirs() }
        dir.listFiles()?.forEach { it.delete() }
        return File(dir, "settings.k9s").apply { writeBytes(bytes) }
    }

    private const val HEAD = 512
}
