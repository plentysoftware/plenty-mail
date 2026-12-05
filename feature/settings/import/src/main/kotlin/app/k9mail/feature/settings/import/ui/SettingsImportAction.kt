package app.k9mail.feature.settings.import.ui

import android.os.Bundle

enum class SettingsImportAction(private val bundleValue: String) {
    Overview("overview"),
    ScanQrCode("scan_qr_code"),

    // Plenty Mail: read a given settings file straight away (a Plenty Connect backup, a file from the welcome)
    OpenFile("open_file"),
    ;

    fun toBundle(): Bundle {
        return Bundle().apply {
            putString(BUNDLE_KEY_ACTION, bundleValue)
        }
    }

    companion object {
        const val BUNDLE_KEY_ACTION = "action"
        const val BUNDLE_KEY_URI = "uri"

        /** Plenty Mail: the arguments that open [uri] (a settings file) as soon as the screen shows. */
        fun openFile(uri: android.net.Uri): Bundle = OpenFile.toBundle().apply { putParcelable(BUNDLE_KEY_URI, uri) }

        fun fromBundle(bundle: Bundle): SettingsImportAction {
            val actionString = bundle.getString(BUNDLE_KEY_ACTION)
            return entries.find { it.bundleValue == actionString } ?: Overview
        }
    }
}
