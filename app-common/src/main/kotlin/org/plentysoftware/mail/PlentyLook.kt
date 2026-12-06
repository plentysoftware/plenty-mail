package org.plentysoftware.mail

import android.content.Context
import org.json.JSONObject
import org.plentysoftware.settings.PlentySettingsFile

/**
 * The Plenty settings (Make it yours, Accessibility, Format, App lock's timing and the rest of the shared settings)
 * for Mail's locked backup: the same settings file every Plenty app makes ([PlentySettingsFile]), so the same rules
 * apply both ways: never anything secret (App lock codes, passwords, keys) or about this phone only, and only known
 * settings with values the app can use come back. Mail's own settings (Thunderbird's) travel in Thunderbird's
 * settings file beside it.
 */
object PlentyLook {
    private const val MAIN = PlentySettingsFile.MAIN_FILE
    private const val PREFIX = "plenty_"
    private const val MAX_KEYS = 200

    fun export(context: Context): JSONObject = PlentySettingsFile.toJson(context)

    /**
     * Puts a backup's Plenty settings back. Backups from Mail 0.2.0 kept them as `{key: {t, v}}`; those are turned into
     * a settings file first, so they go through the same checks.
     */
    fun import(context: Context, look: JSONObject): Int = try {
        PlentySettingsFile.fromJson(context, if (look.has("plenty_settings")) look else fromOld(context, look))
    } catch (_: Exception) {
        0
    }

    /** A Mail 0.2.0 backup's look as a settings file (only plenty_ settings, as the expected kinds). */
    internal fun fromOld(context: Context, look: JSONObject): JSONObject {
        val values = JSONObject()
        var n = 0
        look.keys().forEach { k ->
            if (n++ >= MAX_KEYS || !k.startsWith(PREFIX)) return@forEach
            val o = look.optJSONObject(k) ?: return@forEach
            when (o.optString("t")) {
                "b" -> values.put(k, o.optBoolean("v"))
                "i" -> values.put(k, o.optInt("v"))
                "l" -> values.put(k, o.optLong("v"))
                "f" -> values.put(k, o.optDouble("v"))
                "s" -> values.put(k, o.optString("v"))
            }
        }
        return JSONObject()
            .put("plenty_settings", PlentySettingsFile.VERSION)
            .put("app", context.packageName)
            .put(MAIN, values)
    }
}
