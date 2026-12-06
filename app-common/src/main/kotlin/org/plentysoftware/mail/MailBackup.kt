package org.plentysoftware.mail

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import com.fsck.k9.preferences.SettingsExporter
import java.io.ByteArrayOutputStream
import java.security.KeyStore
import java.security.SecureRandom
import java.util.concurrent.atomic.AtomicBoolean
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import net.thunderbird.app.common.R
import net.thunderbird.core.android.account.LegacyAccountManager
import org.fossify.commons.helpers.ensureBackgroundThread
import org.json.JSONObject
import org.koin.core.context.GlobalContext
import org.plentysoftware.connect.Connect
import org.plentysoftware.connect.ConnectProtocol
import org.plentysoftware.connect.ConnectPush

/**
 * The Plenty Connect backup of Mail's settings. Never email: only what's needed to get a new or reset phone back to
 * where it was (accounts, servers, identities, signatures, folders' settings, every Mail setting, and Make it yours).
 *
 * - Passwords and sign-in tokens are never in it: Thunderbird's settings export leaves them out, and Mail asks for each
 *   one after a restore.
 * - It's locked on the phone before it's sent: AES-256-GCM with a key made from your passphrase (PBKDF2-HMAC-SHA256,
 *   600,000 rounds, a random salt). The server only ever holds the locked box, the time and the phone's name.
 * - The key is kept on the phone wrapped by an Android Keystore key, so backups can happen in the background without
 *   asking for the passphrase each time. The passphrase itself is never stored.
 *
 * The server keeps one record per phone in the "mailsettings" collection (private to you). Until the server has that
 * collection, Mail says so and keeps everything on the phone.
 */
object MailBackup {
    const val KIND = "mailsettings"
    private const val RECORD = "backup"
    private const val PREFS = "plenty_mail_backup"
    private const val KEYSTORE = "AndroidKeyStore"
    private const val WRAP_ALIAS = "plenty_mail_backup_wrap"
    const val ITERATIONS = 600_000
    const val MIN_PASSPHRASE = 10
    private const val GCM_TAG_BITS = 128
    private const val SALT_BYTES = 16
    private const val IV_BYTES = 12
    private const val KEY_BITS = 256

    private val running = AtomicBoolean(false)

    /** True when the server answered but doesn't keep "mailsettings" yet (it needs an update). */
    @Volatile
    var serverTooOld = false
        private set

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** On unless turned off (the same switch the welcome's "Use Plenty Connect?" sets). */
    fun isOn(context: Context) = Connect.sends(context, KIND)
    fun setOn(context: Context, on: Boolean) = Connect.setSends(context, KIND, on)

    fun hasPassphrase(context: Context) = prefs(context).contains(P_KEY)
    fun lastBackup(context: Context) = prefs(context).getLong(P_AT, 0)

    // ------------------------------------------------------------------ the passphrase

    /** Sets (or changes) the passphrase: a new salt and key; the next sync sends a new backup locked with it. */
    fun setPassphrase(context: Context, passphrase: CharArray) {
        require(passphrase.size >= MIN_PASSPHRASE)
        val salt = random(SALT_BYTES)
        val key = derive(passphrase, salt, ITERATIONS)
        val wrapped = wrap(key)
        prefs(context).edit()
            .putString(P_KEY, ConnectProtocol.b64u(wrapped))
            .putString(P_SALT, ConnectProtocol.b64u(salt))
            .putInt(P_ITER, ITERATIONS)
            .remove(P_HASH)
            .apply()
        key.fill(0)
    }

    private fun storedKey(context: Context): ByteArray? {
        val p = prefs(context)
        val wrapped = p.getString(P_KEY, null) ?: return null
        return try {
            unwrap(b64(wrapped))
        } catch (_: Exception) {
            // the Keystore key is gone (a restore from a phone backup, a reset): the passphrase has to be set again
            p.edit().remove(P_KEY).apply()
            null
        }
    }

    // ------------------------------------------------------------------ backing up

    /** The background sync (ConnectSync) and Back up now ([now]: even if nothing changed). */
    fun maybeSync(context: Context, @Suppress("UNUSED_PARAMETER") force: Boolean, done: ((String?) -> Unit)? = null, now: Boolean = false) {
        val app = context.applicationContext
        if (!running.compareAndSet(false, true)) {
            done?.invoke(null)
            return
        }
        ensureBackgroundThread {
            val problem = try {
                sync(app, now)
            } catch (e: Exception) {
                e.message ?: e.javaClass.simpleName
            } finally {
                running.set(false)
            }
            Connect.setLastProblem(app, problem)
            done?.invoke(problem)
        }
    }

    private fun sync(app: Context, now: Boolean): String? {
        val client = Connect.client(app)
        if (!client.isJoined) return null
        if (!isOn(app)) {
            Connect.setLastSync(app, System.currentTimeMillis())
            return null
        }
        // an older server doesn't keep Mail's backup yet: say so, keep everything on the phone
        val known = (client.hello()["collections"] as? JsonArray)?.mapNotNull { it.jsonPrimitive.contentOrNull }
        if (known != null && KIND !in known) {
            serverTooOld = true
            return app.getString(R.string.pm_backup_server_update)
        }
        serverTooOld = false
        val key = storedKey(app) ?: return if (now) app.getString(R.string.pm_backup_need_passphrase) else null
        try {
            val payload = payload(app)
            val hash = ConnectProtocol.b64u(ConnectProtocol.sha256(payload))
            val p = prefs(app)
            if (!now && hash == p.getString(P_HASH, null)) {
                Connect.setLastSync(app, System.currentTimeMillis())
                return null
            }
            val salt = b64(p.getString(P_SALT, null) ?: return app.getString(R.string.pm_backup_need_passphrase))
            val record = seal(key, salt, p.getInt(P_ITER, ITERATIONS), payload, Connect.deviceName(), accountCount())
            val result = ConnectPush(app, client).push(KIND, mapOf(RECORD to record), "private")
            // the server turned it down (it's sent again next time): not counted as backed up
            // with the server's reason when it gave one (your space is full, say)
            if (result.failed > 0) return result.problems.firstOrNull()?.let { app.getString(R.string.pm_backup_refused_why, it.words) }
                ?: app.getString(R.string.pm_backup_refused)
            val at = System.currentTimeMillis()
            p.edit().putString(P_HASH, hash).putLong(P_AT, at).apply()
            Connect.setLastSync(app, at)
            return null
        } finally {
            key.fill(0)
        }
    }

    // ------------------------------------------------------------------ your other phone (Other ways to sync)

    /**
     * This phone's backup, locked, for Other ways to sync (your other phone, a shared folder): the same record as the
     * Plenty Connect backup, never the settings themselves. Null until a passphrase is set. Locked again only when the
     * settings (or the passphrase) changed, so an unchanged backup isn't sent again. Call from a background thread.
     */
    fun sealedForPeers(context: Context): JsonObject? {
        val app = context.applicationContext
        val p = prefs(app)
        val saltText = p.getString(P_SALT, null) ?: return null
        val key = storedKey(app) ?: return null
        try {
            val payload = payload(app)
            val hash = ConnectProtocol.b64u(ConnectProtocol.sha256(payload + saltText.toByteArray(Charsets.UTF_8)))
            if (hash == p.getString(P_PEER_HASH, null)) {
                p.getString(P_PEER_SEALED, null)?.let { cached ->
                    try {
                        return kotlinx.serialization.json.Json.parseToJsonElement(cached).jsonObject
                    } catch (_: Exception) {
                        // locked again below
                    }
                }
            }
            val record = seal(key, b64(saltText), p.getInt(P_ITER, ITERATIONS), payload, Connect.deviceName(), accountCount())
            p.edit().putString(P_PEER_HASH, hash).putString(P_PEER_SEALED, record.toString()).apply()
            return record
        } finally {
            key.fill(0)
        }
    }

    /** Whether [data] looks like a locked Mail backup (and isn't too big to keep). */
    fun isSealedBackup(data: JsonObject): Boolean = try {
        fun has(k: String) = data[k]?.jsonPrimitive?.contentOrNull?.isNotEmpty() == true
        data.toString().length <= MAX_RECORD &&
            data["v"]?.jsonPrimitive?.intOrNull == MailBackupFormat.VERSION &&
            data["at"]?.jsonPrimitive?.longOrNull != null &&
            has("salt") && has("iv") && has("box") && data["iter"]?.jsonPrimitive?.intOrNull != null
    } catch (_: IllegalArgumentException) {
        // a field that isn't a plain value
        false
    }

    /** A backup that came from your other phone, as [Backup] for the restore screen. */
    fun fromPeer(id: String, d: JsonObject) = Backup(
        id = id,
        device = d["device"]?.jsonPrimitive?.contentOrNull ?: "",
        at = d["at"]?.jsonPrimitive?.longOrNull ?: 0,
        accounts = d["accounts"]?.jsonPrimitive?.intOrNull ?: 0,
        data = d,
    )

    /** After leaving the server: forget what was sent (the passphrase stays, for joining again). */
    fun forget(context: Context) {
        prefs(context).edit().remove(P_HASH).remove(P_AT).apply()
        serverTooOld = false
    }

    private fun accountCount() = try {
        GlobalContext.get().get<LegacyAccountManager>().findAll().count { it.isFinishedSetup }
    } catch (_: Exception) {
        0
    }

    /**
     * What's backed up, before it's locked: Thunderbird's settings export of every account and the global settings
     * (passwords left out), and Make it yours.
     */
    private fun payload(context: Context): ByteArray {
        val exporter = GlobalContext.get().get<SettingsExporter>()
        val uuids = GlobalContext.get().get<LegacyAccountManager>().findAll().filter { it.isFinishedSetup }.map { it.id.toString() }.toSet()
        val xml = ByteArrayOutputStream()
        runBlocking { exporter.exportPreferences(xml, true, uuids, false) }
        return MailBackupFormat.payload(xml.toByteArray(), PlentyLook.export(context))
    }

    // ------------------------------------------------------------------ restoring

    class Backup(val id: String, val device: String, val at: Long, val accounts: Int, val data: JsonObject)

    /** Your backups on the server, newest first. Call from a background thread. */
    fun list(context: Context): List<Backup> {
        val client = Connect.client(context)
        val known = (client.hello()["collections"] as? JsonArray)?.mapNotNull { it.jsonPrimitive.contentOrNull }
        if (known != null && KIND !in known) {
            serverTooOld = true
            throw IllegalStateException(context.getString(R.string.pm_backup_server_update))
        }
        val me = client.personId
        val out = ArrayList<Backup>()
        var since = 0L
        repeat(MAX_PAGES) {
            val a = client.call("GET", "/api/v1/sync?c=$KIND&since=$since&limit=1000").jsonObject
            (a["changes"] as? JsonArray).orEmpty().forEach { e ->
                val c = e.jsonObject
                if (c["deleted"]?.jsonPrimitive?.booleanOrNull == true) return@forEach
                val owner = c["owner"]?.jsonPrimitive?.contentOrNull
                if (me != null && owner != null && owner != me) return@forEach
                val d = c["data"] as? JsonObject ?: return@forEach
                val id = c["id"]?.jsonPrimitive?.contentOrNull ?: return@forEach
                out.removeAll { it.id == id }
                out.add(
                    Backup(
                        id = id,
                        device = d["device"]?.jsonPrimitive?.contentOrNull ?: "",
                        at = d["at"]?.jsonPrimitive?.longOrNull ?: 0,
                        accounts = d["accounts"]?.jsonPrimitive?.intOrNull ?: 0,
                        data = d,
                    ),
                )
            }
            since = a["until"]?.jsonPrimitive?.longOrNull ?: since
            if (a["more"]?.jsonPrimitive?.booleanOrNull != true) return out.sortedByDescending { it.at }
        }
        return out.sortedByDescending { it.at }
    }

    /**
     * Unlocks [backup] with [passphrase]: Thunderbird's settings file and Make it yours. Throws [WrongPassphrase] if it
     * doesn't open. Slow on purpose (the key stretching): call from a background thread.
     */
    fun open(backup: Backup, passphrase: CharArray): MailBackupFormat.Contents {
        val plain = MailBackupFormat.open(backup.data, passphrase) ?: throw WrongPassphrase()
        return MailBackupFormat.contents(plain)
    }

    class WrongPassphrase : Exception()

    // ------------------------------------------------------------------ locking

    private fun seal(key: ByteArray, salt: ByteArray, iterations: Int, payload: ByteArray, device: String, accounts: Int) =
        MailBackupFormat.seal(key, salt, iterations, payload, device, accounts, System.currentTimeMillis())

    fun derive(passphrase: CharArray, salt: ByteArray, iterations: Int): ByteArray =
        MailBackupFormat.derive(passphrase, salt, iterations)

    private fun wrappingKey(): SecretKey {
        val ks = KeyStore.getInstance(KEYSTORE).apply { load(null) }
        (ks.getKey(WRAP_ALIAS, null) as? SecretKey)?.let { return it }
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, KEYSTORE)
        gen.init(
            KeyGenParameterSpec.Builder(WRAP_ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(KEY_BITS)
                .build(),
        )
        return gen.generateKey()
    }

    private fun wrap(raw: ByteArray): ByteArray {
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, wrappingKey())
        return c.iv + c.doFinal(raw)
    }

    private fun unwrap(box: ByteArray): ByteArray {
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.DECRYPT_MODE, wrappingKey(), GCMParameterSpec(GCM_TAG_BITS, box.copyOfRange(0, IV_BYTES)))
        return c.doFinal(box.copyOfRange(IV_BYTES, box.size))
    }

    private fun random(n: Int) = ByteArray(n).also { SecureRandom().nextBytes(it) }
    private fun b64(s: String): ByteArray = java.util.Base64.getUrlDecoder().decode(s)

    private const val P_KEY = "key"
    private const val P_SALT = "salt"
    private const val P_ITER = "iter"
    private const val P_HASH = "hash"
    private const val P_AT = "at"
    private const val P_PEER_HASH = "peer_hash"
    private const val P_PEER_SEALED = "peer_sealed"
    private const val MAX_RECORD = 4 * 1024 * 1024
    private const val MAX_PAGES = 20
}

/**
 * The backup's format, kept apart from Android so it can be tested on its own. A record is
 * `{v, at, device, accounts, salt, iter, iv, box}`: the box is AES-256-GCM over the gzipped payload, with the record's
 * header fields as associated data so they can't be swapped between backups.
 */
object MailBackupFormat {
    const val VERSION = 1
    private const val GCM_TAG_BITS = 128
    private const val IV_BYTES = 12
    private const val KEY_BITS = 256
    private const val MAX_PLAIN = 8 * 1024 * 1024
    private const val MIN_ITERATIONS = 100_000
    private const val MAX_ITERATIONS = 5_000_000

    class Contents(val thunderbirdSettings: ByteArray, val look: JSONObject)

    fun derive(passphrase: CharArray, salt: ByteArray, iterations: Int): ByteArray {
        val spec = PBEKeySpec(passphrase, salt, iterations, KEY_BITS)
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
        } finally {
            spec.clearPassword()
        }
    }

    /** The payload: Thunderbird's settings file and Make it yours, as JSON. */
    fun payload(thunderbirdXml: ByteArray, look: JSONObject): ByteArray =
        JSONObject()
            .put("app", "mail")
            .put("v", VERSION)
            .put("thunderbird", String(thunderbirdXml, Charsets.UTF_8))
            .put("look", look)
            .toString()
            .toByteArray(Charsets.UTF_8)

    fun contents(plain: ByteArray): Contents {
        val o = JSONObject(String(plain, Charsets.UTF_8))
        require(o.optString("app") == "mail") { "Not a Mail backup" }
        return Contents(o.optString("thunderbird").toByteArray(Charsets.UTF_8), o.optJSONObject("look") ?: JSONObject())
    }

    private fun header(at: Long, device: String, accounts: Int, salt: String, iterations: Int) =
        "plenty-mail-backup\n$VERSION\n$at\n$device\n$accounts\n$salt\n$iterations".toByteArray(Charsets.UTF_8)

    fun seal(key: ByteArray, salt: ByteArray, iterations: Int, payload: ByteArray, device: String, accounts: Int, at: Long): JsonObject {
        val saltText = b64u(salt)
        val iv = ByteArray(IV_BYTES).also { SecureRandom().nextBytes(it) }
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(GCM_TAG_BITS, iv))
        c.updateAAD(header(at, device, accounts, saltText, iterations))
        val box = c.doFinal(gzip(payload))
        return buildJsonObject {
            put("v", VERSION)
            put("at", at)
            put("device", device)
            put("accounts", accounts)
            put("salt", saltText)
            put("iter", iterations)
            put("iv", b64u(iv))
            put("box", b64u(box))
        }
    }

    /** The payload, or null if [passphrase] doesn't open it (or it's been changed). */
    fun open(record: JsonObject, passphrase: CharArray): ByteArray? {
        fun s(k: String) = record[k]?.jsonPrimitive?.contentOrNull
        val v = record["v"]?.jsonPrimitive?.intOrNull ?: return null
        if (v != VERSION) return null
        val saltText = s("salt") ?: return null
        val iterations = record["iter"]?.jsonPrimitive?.intOrNull ?: return null
        if (iterations !in MIN_ITERATIONS..MAX_ITERATIONS) return null
        val at = record["at"]?.jsonPrimitive?.longOrNull ?: return null
        val device = s("device") ?: ""
        val accounts = record["accounts"]?.jsonPrimitive?.intOrNull ?: 0
        val key = derive(passphrase, unb64(saltText), iterations)
        return try {
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.DECRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(GCM_TAG_BITS, unb64(s("iv") ?: return null)))
            c.updateAAD(header(at, device, accounts, saltText, iterations))
            gunzip(c.doFinal(unb64(s("box") ?: return null)))
        } catch (_: javax.crypto.AEADBadTagException) {
            null
        } catch (_: IllegalArgumentException) {
            null
        } finally {
            key.fill(0)
        }
    }

    private fun gzip(b: ByteArray): ByteArray {
        val out = ByteArrayOutputStream()
        GZIPOutputStream(out).use { it.write(b) }
        return out.toByteArray()
    }

    private fun gunzip(b: ByteArray): ByteArray {
        val out = ByteArrayOutputStream()
        GZIPInputStream(b.inputStream()).use { input ->
            val buf = ByteArray(64 * 1024)
            while (true) {
                val n = input.read(buf)
                if (n < 0) break
                out.write(buf, 0, n)
                require(out.size() <= MAX_PLAIN) { "Backup too big" }
            }
        }
        return out.toByteArray()
    }

    private fun b64u(b: ByteArray) = java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(b)
    private fun unb64(s: String): ByteArray = java.util.Base64.getUrlDecoder().decode(s)
}
