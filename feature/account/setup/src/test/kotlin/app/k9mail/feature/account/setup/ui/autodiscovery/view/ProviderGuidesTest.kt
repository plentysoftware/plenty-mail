package app.k9mail.feature.account.setup.ui.autodiscovery.view

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import assertk.assertions.isTrue
import org.junit.Test

class ProviderGuidesTest {
    @Test
    fun `providers that need an app password get a guide`() {
        assertThat(ProviderGuides.forEmail("someone@gmail.com")?.id).isEqualTo("gmail")
        assertThat(ProviderGuides.forEmail("Someone@GoogleMail.com")?.id).isEqualTo("gmail")
        assertThat(ProviderGuides.forEmail("a@icloud.com")?.id).isEqualTo("icloud")
        assertThat(ProviderGuides.forEmail("a@me.com")?.id).isEqualTo("icloud")
        assertThat(ProviderGuides.forEmail("a@yahoo.com.au")?.id).isEqualTo("yahoo")
        assertThat(ProviderGuides.forEmail("a@aol.com")?.id).isEqualTo("aol")
        assertThat(ProviderGuides.forEmail("a@fastmail.com")?.id).isEqualTo("fastmail")
        assertThat(ProviderGuides.forEmail("a@gmx.net")?.id).isEqualTo("gmx")
    }

    @Test
    fun `outlook and proton explain what to do instead`() {
        assertThat(ProviderGuides.forEmail("a@hotmail.com")?.blocked == true).isTrue()
        assertThat(ProviderGuides.forEmail("a@outlook.com.au")?.id).isEqualTo("outlook")
        assertThat(ProviderGuides.forEmail("a@proton.me")?.id).isEqualTo("proton")
    }

    @Test
    fun `everything else is set up automatically`() {
        assertThat(ProviderGuides.forEmail("support@plentysoftware.org")).isNull()
        assertThat(ProviderGuides.forEmail("a@bigpond.com")).isNull()
        assertThat(ProviderGuides.forEmail("not an address")).isNull()
        assertThat(ProviderGuides.forEmail("half@")).isNull()
        assertThat(ProviderGuides.forEmail("")).isNull()
    }
}
