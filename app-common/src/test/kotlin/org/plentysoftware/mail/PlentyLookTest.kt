package org.plentysoftware.mail

import android.content.Context
import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isTrue
import net.thunderbird.core.android.testing.RobolectricTest
import org.json.JSONObject
import org.junit.Test
import org.robolectric.RuntimeEnvironment

class PlentyLookTest : RobolectricTest() {
    private val context = RuntimeEnvironment.getApplication()
    private val prefs = context.getSharedPreferences("Prefs", Context.MODE_PRIVATE)

    @Test
    fun `the look is backed up, App lock and other apps' settings never are`() {
        // Arrange
        prefs.edit().clear()
            .putInt("plenty_bar_color", 42)
            .putBoolean("plenty_true_black", true)
            .putString("app_password_hash", "secret")
            .putString("plenty_lock_hash", "secret")
            .apply()

        // Act
        val testSubject = PlentyLook.export(context)

        // Assert
        assertThat(testSubject.has("plenty_bar_color")).isTrue()
        assertThat(testSubject.has("plenty_true_black")).isTrue()
        assertThat(testSubject.has("app_password_hash")).isFalse()
        assertThat(testSubject.has("plenty_lock_hash")).isFalse()
    }

    @Test
    fun `restoring the look puts back only plenty settings`() {
        // Arrange
        prefs.edit().clear().apply()
        val look = JSONObject()
            .put("plenty_bar_color", JSONObject().put("t", "i").put("v", 7))
            .put("app_password_hash", JSONObject().put("t", "s").put("v", "x"))

        // Act
        PlentyLook.import(context, look)

        // Assert
        assertThat(prefs.getInt("plenty_bar_color", 0)).isEqualTo(7)
        assertThat(prefs.contains("app_password_hash")).isFalse()
    }
}
