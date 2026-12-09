package org.plentysoftware.mail

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import androidx.lifecycle.ProcessLifecycleOwner
import com.fsck.k9.activity.MessageHomeActivity
import net.thunderbird.app.common.R
import net.thunderbird.core.android.account.LegacyAccountManager
import org.fossify.commons.extensions.appLockManager
import org.koin.core.context.GlobalContext
import org.plentysoftware.connect.Connect
import org.plentysoftware.connect.ConnectSync
import org.plentysoftware.settings.PlentyPermissions
import org.plentysoftware.share.PlentyData
import org.plentysoftware.sync.PlentySync
import org.plentysoftware.welcome.PlentyWelcome

/**
 * Plenty Mail's part of Plenty Apps: the first-open screens, App lock, Move your data and the Plenty Connect backup of
 * its settings. Called once from the application's onCreate.
 */
object PlentyMail {
    const val REPO = "https://github.com/plentysoftware/plenty-mail"
    const val WEBSITE = "https://apps.plentysoftware.org/mail/"
    const val PRIVACY = "https://apps.plentysoftware.org/privacy/"

    fun init(app: Application) {
        // What FossifyApp does in every other Plenty app: every app can be locked (Privacy and security, App lock)
        ProcessLifecycleOwner.get().lifecycle.addObserver(app.appLockManager)

        PlentyWelcome.privacyNote = app.getString(R.string.pm_privacy_note_title) to app.getString(R.string.pm_privacy_note)
        PlentyWelcome.connectKinds = listOf(MailBackup.KIND to app.getString(R.string.pm_kind_settings))
        // "Bring in a backup": Mail's own (a Plenty Connect backup or a K-9 Mail / Thunderbird settings file)
        PlentyWelcome.restore = PlentyWelcome.Restore(
            title = app.getString(R.string.pm_restore_title),
            body = app.getString(R.string.pm_restore_body),
            fresh = app.getString(R.string.pm_restore_fresh),
            restore = app.getString(R.string.pm_restore_yes),
        ) { activity -> activity.startActivity(Intent(activity, MailRestoreActivity::class.java)) }
        // After the welcome: set up the first account (or straight to the mail if accounts came back)
        PlentyWelcome.then = { activity -> next(activity) }

        PlentyData.app = MailData
        // Mail keeps its settings on Plenty Connect its own way: one locked backup (MailBackup, "mailsettings")
        org.plentysoftware.connect.ConnectSettingsCopy.enabled = false

        // Once the mail is showing, "Set up your first account" is done with: it goes, so Back leaves Mail instead of
        // landing on it again
        app.registerActivityLifecycleCallbacks(
            object : Application.ActivityLifecycleCallbacks {
                override fun onActivityCreated(activity: Activity, savedInstanceState: android.os.Bundle?) {
                    if (activity is MessageHomeActivity) FirstAccountActivity.finishAll()
                }
                override fun onActivityStarted(activity: Activity) = Unit
                override fun onActivityResumed(activity: Activity) = Unit
                override fun onActivityPaused(activity: Activity) = Unit
                override fun onActivityStopped(activity: Activity) = Unit
                override fun onActivitySaveInstanceState(activity: Activity, outState: android.os.Bundle) = Unit
                override fun onActivityDestroyed(activity: Activity) = Unit
            },
        )

        // The Plenty Connect backup of Mail's settings (never mail): at the phone's sync interval, and soon after a change
        ConnectSync.register(app) { c, force, done -> MailBackup.maybeSync(c, force, done) }
        Connect.onLeft = { c -> MailBackup.forget(c) }
        // Other ways to sync: the same locked backup to your other phone or a shared folder (never the plain settings)
        PlentySync.register(app, MailSync)

        // What Mail uses each permission for (Settings, Permissions)
        PlentyPermissions.why = mapOf(
            PlentyPermissions.NOTIFICATIONS to app.getString(R.string.pm_perm_notifications_why),
            PlentyPermissions.CONTACTS to app.getString(R.string.pm_perm_contacts_why),
            PlentyPermissions.CAMERA to app.getString(R.string.pm_perm_camera_why),
            PlentyPermissions.EXACT_ALARMS to app.getString(R.string.pm_perm_exact_alarms_why),
        )
    }

    /** Whether at least one account is set up and ready. */
    fun hasAccount(): Boolean = try {
        GlobalContext.get().get<LegacyAccountManager>().findAll().any { it.isFinishedSetup }
    } catch (_: Exception) {
        false
    }

    /**
     * Where Mail goes next on opening: the welcome (once), then "Set up your first account" until an account is
     * there, then the mail.
     */
    fun route(activity: Activity) {
        when {
            !PlentyWelcome.done(activity) -> PlentyWelcome.maybeShow(activity)
            !hasAccount() -> FirstAccountActivity.start(activity)
            else -> MessageHomeActivity.launch(activity)
        }
    }

    /** After the welcome or a restore. */
    fun next(context: Context) {
        val intent = if (hasAccount()) {
            Intent(context, MessageHomeActivity::class.java)
        } else {
            Intent(context, FirstAccountActivity::class.java)
        }
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
    }
}
