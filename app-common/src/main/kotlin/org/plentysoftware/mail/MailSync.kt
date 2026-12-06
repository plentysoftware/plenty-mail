package org.plentysoftware.mail

import android.content.Context
import java.util.UUID
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import org.plentysoftware.sync.PlentySyncSource

/**
 * Mail in Other ways to sync (your other phone, a shared folder): settings only, and only ever locked.
 *
 * Each phone sends its own backup, the same record as its Plenty Connect backup ([MailBackup.sealedForPeers]: locked
 * on the phone with your passphrase, never email, passwords or sign-ins, and never the plain settings, since your
 * accounts are in them). A backup that comes from your other phone is kept as it came, still locked, and shows on
 * Restore your accounts beside your Plenty Connect backups: you bring it in with the passphrase, and Mail's import
 * screen asks for each account's password, the same as a restore from Plenty Connect. Nothing is put in place on its
 * own, so a sync can never add, change or remove an account behind your back.
 */
object MailSync : PlentySyncSource {
    const val COLLECTION = MailBackup.KIND
    private const val OWN = "backup"
    private const val PEER = "peer-"
    private const val PREFS = "plenty_mail_peer_backups"
    private const val MAX_PEERS = 20

    override val collections = listOf(COLLECTION)

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** The backups that came from your other phones (id to the locked record), newest first. */
    fun received(context: Context): List<MailBackup.Backup> = prefs(context).all.mapNotNull { (id, v) ->
        val d = (v as? String)?.let { parse(it) } ?: return@mapNotNull null
        if (!MailBackup.isSealedBackup(d)) null else MailBackup.fromPeer(id, d)
    }.sortedByDescending { it.at }

    private fun parse(text: String): JsonObject? = try {
        Json.parseToJsonElement(text).jsonObject
    } catch (_: Exception) {
        null
    }

    override fun records(context: Context, collection: String): Map<String, JsonObject> {
        if (collection != COLLECTION) return emptyMap()
        val out = LinkedHashMap<String, JsonObject>()
        MailBackup.sealedForPeers(context)?.let { out[OWN] = it }
        prefs(context).all.forEach { (id, v) -> (v as? String)?.let { parse(it) }?.let { out[id] = it } }
        return out
    }

    /** Only this phone's own backup goes out: one from another phone stays here (and isn't deleted there either). */
    override fun include(context: Context, collection: String, localId: String, data: JsonObject) = localId == OWN

    override fun changedOf(collection: String, data: JsonObject): Long? =
        try {
            data["at"]?.jsonPrimitive?.longOrNull?.takeIf { it > 0 }
        } catch (_: IllegalArgumentException) {
            null
        }

    override fun write(context: Context, collection: String, localId: String?, data: JsonObject): String? {
        // only a locked Mail backup is kept; this phone's own backup is never replaced by another phone's
        if (collection != COLLECTION || localId == OWN || !MailBackup.isSealedBackup(data)) return null
        val p = prefs(context)
        if (localId == null && p.all.size >= MAX_PEERS) return null
        val id = localId?.takeIf { it.startsWith(PEER) } ?: (PEER + UUID.randomUUID().toString())
        p.edit().putString(id, data.toString()).commit()
        return id
    }

    override fun delete(context: Context, collection: String, localId: String) {
        // your other phone took its backup away (its passphrase was cleared, or Mail was reset there): it goes here
        // too. This phone's own backup is never deleted by another phone; it's sent again on the next change.
        if (localId.startsWith(PEER)) prefs(context).edit().remove(localId).commit()
    }
}
