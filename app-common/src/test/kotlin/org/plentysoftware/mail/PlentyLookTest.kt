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
    fun `the Plenty settings are backed up as a settings file, App lock never is`() {
        // Arrange
        prefs.edit().clear()
            .putInt("plenty_bar_color", 42)
            .putBoolean("plenty_true_black", true)
            .putString("app_password_hash", "secret")
            .putBoolean("app_password_protection", true)
            .apply()

        // Act
        val testSubject = PlentyLook.export(context)

        // Assert
        assertThat(testSubject.has("plenty_settings")).isTrue()
        val main = testSubject.getJSONObject("Prefs")
        assertThat(main.getInt("plenty_bar_color")).isEqualTo(42)
        assertThat(main.getBoolean("plenty_true_black")).isTrue()
        assertThat(main.has("app_password_hash")).isFalse()
        assertThat(main.has("app_password_protection")).isFalse()
    }

    @Test
    fun `restoring puts back the Plenty settings and never App lock`() {
        // Arrange
        prefs.edit().clear().apply()
        val look = JSONObject()
            .put("plenty_settings", 1)
            .put("Prefs", JSONObject().put("plenty_bar_color", 7).put("app_password_hash", "x"))

        // Act
        PlentyLook.import(context, look)

        // Assert
        assertThat(prefs.getInt("plenty_bar_color", 0)).isEqualTo(7)
        assertThat(prefs.contains("app_password_hash")).isFalse()
    }

    @Test
    fun `a backup from Mail 0_2_0 still brings its look back, through the same checks`() {
        // Arrange
        prefs.edit().clear().apply()
        val old = JSONObject()
            .put("plenty_bar_color", JSONObject().put("t", "i").put("v", 9))
            .put("app_password_hash", JSONObject().put("t", "s").put("v", "x"))
            .put("plenty_lock_hash", JSONObject().put("t", "s").put("v", "x"))

        // Act
        PlentyLook.import(context, old)

        // Assert
        assertThat(prefs.getInt("plenty_bar_color", 0)).isEqualTo(9)
        assertThat(prefs.contains("app_password_hash")).isFalse()
        assertThat(prefs.contains("plenty_lock_hash")).isFalse()
    }
}
