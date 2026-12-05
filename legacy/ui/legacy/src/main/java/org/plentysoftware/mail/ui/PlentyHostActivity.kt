package org.plentysoftware.mail.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import app.k9mail.feature.settings.import.ui.SettingsImportAction
import app.k9mail.feature.settings.import.ui.SettingsImportFragment
import com.fsck.k9.activity.MessageHomeActivity
import com.fsck.k9.ui.R
import com.fsck.k9.ui.base.BaseActivity
import com.fsck.k9.ui.settings.AboutFragment
import com.fsck.k9.ui.settings.export.SettingsExportFragment
import org.plentysoftware.ui.PlentyTopBar

/**
 * One of Thunderbird's own screens (import, export, about) under the Plenty top bar, the way every Plenty page looks:
 * the app-coloured bar with rounded corners, a back arrow and a big title.
 */
class PlentyHostActivity : BaseActivity() {
    private lateinit var top: PlentyTopBar
    private val what get() = intent.getStringExtra(EXTRA_WHAT) ?: IMPORT

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        top = PlentyTopBar(this).apply {
            setTitle(getString(titleFor(what)))
            showBack { onBackPressedDispatcher.onBackPressed() }
        }
        root.addView(top)
        val container = FrameLayout(this).apply { id = R.id.plenty_host_container }
        root.addView(container, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        PlentyChrome.page(this, root)
        setContentView(root)
        PlentyChrome.insets(root, top, container)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().add(R.id.plenty_host_container, fragmentFor(what)).commit()
        }

        // An import that brought in accounts goes on to the mail; anything else just closes.
        supportFragmentManager.setFragmentResultListener(SettingsImportFragment.FRAGMENT_RESULT_KEY, this) { _, result ->
            if (result.getBoolean(SettingsImportFragment.FRAGMENT_RESULT_ACCOUNT_IMPORTED, false)) {
                MessageHomeActivity.launch(this)
            }
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        top.colour()
    }

    private fun fragmentFor(what: String): Fragment = when (what) {
        EXPORT -> SettingsExportFragment()
        ABOUT -> AboutFragment()
        else -> SettingsImportFragment().apply {
            arguments = when {
                intent.data != null -> SettingsImportAction.openFile(intent.data!!)
                what == SCAN -> SettingsImportAction.ScanQrCode.toBundle()
                else -> SettingsImportAction.Overview.toBundle()
            }
        }
    }

    private fun titleFor(what: String) = when (what) {
        EXPORT -> R.string.pm_export_title
        ABOUT -> R.string.pm_about_thunderbird
        SCAN -> R.string.pm_scan_desktop
        else -> R.string.pm_import_title
    }

    companion object {
        private const val EXTRA_WHAT = "what"
        const val IMPORT = "import"
        const val SCAN = "scan"
        const val EXPORT = "export"
        const val ABOUT = "about"

        fun start(context: Context, what: String, file: Uri? = null) {
            context.startActivity(
                Intent(context, PlentyHostActivity::class.java).putExtra(EXTRA_WHAT, what).apply {
                    if (file != null) {
                        data = file
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                },
            )
        }
    }
}

