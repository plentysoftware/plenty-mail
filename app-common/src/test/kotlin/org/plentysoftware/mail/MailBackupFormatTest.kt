package org.plentysoftware.mail

import assertk.assertThat
import assertk.assertions.contains
import assertk.assertions.doesNotContain
import assertk.assertions.isEqualTo
import assertk.assertions.isNotNull
import assertk.assertions.isNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import net.thunderbird.core.android.testing.RobolectricTest
import org.json.JSONObject
import org.junit.Test

class MailBackupFormatTest : RobolectricTest() {
    // fewer rounds than the app uses, so the test is quick; the format is the same
    private val rounds = 100_000
    private val salt = ByteArray(16) { it.toByte() }
    private val passphrase = "correct horse battery".toCharArray()
    private val xml = "<k9settings format=\"1\" version=\"100\"><accounts><account uuid=\"abc\"><name>Personal</name></account></accounts></k9settings>"

    private fun sealed(): JsonObject {
        val key = MailBackupFormat.derive(passphrase, salt, rounds)
        val payload = MailBackupFormat.payload(xml.toByteArray(), JSONObject().put("plenty_bar_color", JSONObject().put("t", "i").put("v", 123)))
        return MailBackupFormat.seal(key, salt, rounds, payload, "Pixel 6a", 1, 1_765_000_000_000)
    }

    @Test
    fun `a backup opens with its passphrase and gives back the settings and the look`() {
        // Arrange
        val testSubject = sealed()

        // Act
        val plain = MailBackupFormat.open(testSubject, passphrase)

        // Assert
        assertThat(plain).isNotNull()
        val contents = MailBackupFormat.contents(plain!!)
        assertThat(String(contents.thunderbirdSettings)).isEqualTo(xml)
        assertThat(contents.look.getJSONObject("plenty_bar_color").getInt("v")).isEqualTo(123)
    }

    @Test
    fun `the wrong passphrase doesn't open it`() {
        // Arrange
        val testSubject = sealed()

        // Act
        val plain = MailBackupFormat.open(testSubject, "not the passphrase".toCharArray())

        // Assert
        assertThat(plain).isNull()
    }

    @Test
    fun `the server only sees the locked box, the time, the phone and how many accounts`() {
        // Arrange
        val testSubject = sealed()

        // Act
        val text = testSubject.toString()

        // Assert
        assertThat(testSubject.keys).isEqualTo(setOf("v", "at", "device", "accounts", "salt", "iter", "iv", "box"))
        assertThat(text).doesNotContain("Personal")
        assertThat(text).doesNotContain("k9settings")
        assertThat(text).contains("Pixel 6a")
    }

    @Test
    fun `changing the phone name or time on the server breaks the backup instead of fooling it`() {
        // Arrange
        val original = sealed()
        val testSubject = JsonObject(original + ("device" to JsonPrimitive("Someone else's phone")))

        // Act
        val plain = MailBackupFormat.open(testSubject, passphrase)

        // Assert
        assertThat(plain).isNull()
    }

    @Test
    fun `a record with silly key stretching is refused`() {
        // Arrange
        val testSubject = JsonObject(sealed() + ("iter" to JsonPrimitive(10)))

        // Act
        val plain = MailBackupFormat.open(testSubject, passphrase)

        // Assert
        assertThat(plain).isNull()
    }
}
