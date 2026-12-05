package org.plentysoftware.mail

import android.content.Context
import org.json.JSONObject

/**
 * Make it yours, Accessibility and the rest of the Plenty look (the shared code keeps them in the "Prefs" file under
 * plenty_ names), for the Plenty Connect backup. App lock and anything secret are never included.
 */
object PlentyLook {
    private const val PREFS = "Prefs"
    private const val PREFIX = "plenty_"
    private val SECRET = Regex("(?i)(password|hash|lock|secret|token|key_)")
    private const val MAX_KEYS = 200

    fun export(context: Context): JSONObject {
        val out = JSONObject()
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).all.forEach { (k, v) ->
            if (!k.startsWith(PREFIX) || SECRET.containsMatchIn(k) || v == null) return@forEach
            val typed = when (v) {
                is Boolean -> JSONObject().put("t", "b").put("v", v)
                is Int -> JSONObject().put("t", "i").put("v", v)
                is Long -> JSONObject().put("t", "l").put("v", v)
                is Float -> JSONObject().put("t", "f").put("v", v.toDouble())
                is String -> JSONObject().put("t", "s").put("v", v)
                else -> null
            }
            if (typed != null) out.put(k, typed)
        }
        return out
    }

    /** Puts a backup's look back (only plenty_ settings that aren't secret, and only the expected types). */
    fun import(context: Context, look: JSONObject) {
        val e = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
        var n = 0
        look.keys().forEach { k ->
            if (n++ >= MAX_KEYS || !k.startsWith(PREFIX) || SECRET.containsMatchIn(k)) return@forEach
            val o = look.optJSONObject(k) ?: return@forEach
            when (o.optString("t")) {
                "b" -> e.putBoolean(k, o.optBoolean("v"))
                "i" -> e.putInt(k, o.optInt("v"))
                "l" -> e.putLong(k, o.optLong("v"))
                "f" -> e.putFloat(k, o.optDouble("v").toFloat())
                "s" -> o.optString("v").takeIf { it.length < MAX_STRING }?.let { e.putString(k, it) }
            }
        }
        e.apply()
    }

    private const val MAX_STRING = 2000
}
