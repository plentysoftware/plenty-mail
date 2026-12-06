package org.plentysoftware.mail

import android.content.Context
import assertk.assertThat
import assertk.assertions.hasSize
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isNotNull
import assertk.assertions.isNull
import assertk.assertions.isTrue
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import net.thunderbird.core.android.testing.RobolectricTest
import org.json.JSONObject
import org.junit.Test
import org.robolectric.RuntimeEnvironment

class MailSyncTest : RobolectricTest() {
    private val context = RuntimeEnvironment.getApplication()
    private val passphrase = "correct horse battery".toCharArray()
    private val salt = ByteArray(16) { it.toByte() }

    private fun sealed(device: String = "Pixel 6a", at: Long = 1_765_000_000_000) =
        MailBackupFormat.seal(
            MailBackupFormat.derive(passphrase, salt, 100_000),
            salt,
            100_000,
            MailBackupFormat.payload("<k9settings/>".toByteArray(), JSONObject()),
            device,
            2,
            at,
        )

    private fun clear() = context.getSharedPreferences("plenty_mail_peer_backups", Context.MODE_PRIVATE).edit().clear().commit()

    @Test
    fun `a locked backup from the other phone is kept as it came, and shows for restoring`() {
        // Arrange
        clear()
        val record = sealed()

        // Act
        val id = MailSync.write(context, MailSync.COLLECTION, null, record)

        // Assert
        assertThat(id).isNotNull()
        val received = MailSync.received(context)
        assertThat(received).hasSize(1)
        assertThat(received[0].device).isEqualTo("Pixel 6a")
        assertThat(received[0].accounts).isEqualTo(2)
        // still locked: it opens only with the passphrase
        assertThat(MailBackupFormat.open(received[0].data, passphrase)).isNotNull()
    }

    @Test
    fun `plain settings or anything that isn't a locked backup is refused`() {
        // Arrange
        clear()
        val plain = buildJsonObject {
            put("v", 1)
            put("thunderbird", "<k9settings/>")
        }

        // Act
        val testSubject = MailSync.write(context, MailSync.COLLECTION, null, plain)

        // Assert
        assertThat(testSubject).isNull()
        assertThat(MailSync.received(context)).hasSize(0)
    }

    @Test
    fun `this phone's own backup is never replaced by another phone's, nor sent on from here`() {
        // Arrange
        clear()

        // Act
        val written = MailSync.write(context, MailSync.COLLECTION, "backup", sealed())

        // Assert
        assertThat(written).isNull()
        assertThat(MailSync.include(context, MailSync.COLLECTION, "backup", sealed())).isTrue()
        assertThat(MailSync.include(context, MailSync.COLLECTION, "peer-x", sealed())).isFalse()
    }

    @Test
    fun `the other phone taking its backup away removes it here, never this phone's own`() {
        // Arrange
        clear()
        val id = MailSync.write(context, MailSync.COLLECTION, null, sealed())!!

        // Act
        MailSync.delete(context, MailSync.COLLECTION, "backup")
        MailSync.delete(context, MailSync.COLLECTION, id)

        // Assert
        assertThat(MailSync.received(context)).hasSize(0)
    }

    @Test
    fun `when a backup was made counts as when it changed`() {
        // Arrange
        val record = sealed(at = 1234L)

        // Act
        val testSubject = MailSync.changedOf(MailSync.COLLECTION, record)

        // Assert
        assertThat(testSubject).isEqualTo(1234L)
        assertThat(MailSync.changedOf(MailSync.COLLECTION, buildJsonObject { put("at", JsonPrimitive("x")) })).isNull()
    }
}
