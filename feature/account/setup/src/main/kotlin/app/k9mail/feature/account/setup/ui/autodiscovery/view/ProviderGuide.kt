package app.k9mail.feature.account.setup.ui.autodiscovery.view

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import app.k9mail.feature.account.setup.R
import net.thunderbird.components.ui.bolt.atom.button.ButtonText
import net.thunderbird.components.ui.bolt.atom.card.CardFilled
import net.thunderbird.components.ui.bolt.atom.text.TextBodyMedium
import net.thunderbird.components.ui.bolt.atom.text.TextTitleMedium
import net.thunderbird.components.ui.bolt.theme.BoltTheme

/**
 * Plenty Mail: step-by-step help for the mail services that need something done on their website before a mail
 * app can sign in. Plenty Mail doesn't register with Google or Microsoft, so it signs in with an app password
 * (or, for Outlook, which only lets approved apps in, explains how to forward the mail to an address that works).
 * Every other provider, self-hosted servers included, is set up automatically and gets no guide.
 */
data class ProviderGuide(
    val id: String,
    @StringRes val title: Int,
    /** An unnumbered line above the steps, when the steps need a reason. */
    @StringRes val intro: Int? = null,
    val steps: List<Int>,
    val link: String?,
    @StringRes val linkLabel: Int,
    /** True when signing in here won't work at all, so the guide is about using another address instead. */
    val blocked: Boolean = false,
)

object ProviderGuides {
    private val gmail = ProviderGuide(
        id = "gmail",
        title = R.string.account_setup_plenty_guide_gmail_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_gmail_1,
            R.string.account_setup_plenty_guide_gmail_2,
            R.string.account_setup_plenty_guide_gmail_3,
            R.string.account_setup_plenty_guide_paste,
        ),
        link = "https://myaccount.google.com/apppasswords",
        linkLabel = R.string.account_setup_plenty_guide_gmail_link,
    )
    private val icloud = ProviderGuide(
        id = "icloud",
        title = R.string.account_setup_plenty_guide_icloud_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_icloud_1,
            R.string.account_setup_plenty_guide_icloud_2,
            R.string.account_setup_plenty_guide_icloud_3,
            R.string.account_setup_plenty_guide_paste,
        ),
        link = "https://account.apple.com/account/manage",
        linkLabel = R.string.account_setup_plenty_guide_icloud_link,
    )
    private val yahoo = ProviderGuide(
        id = "yahoo",
        title = R.string.account_setup_plenty_guide_yahoo_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_yahoo_1,
            R.string.account_setup_plenty_guide_yahoo_2,
            R.string.account_setup_plenty_guide_paste,
        ),
        link = "https://login.yahoo.com/account/security",
        linkLabel = R.string.account_setup_plenty_guide_yahoo_link,
    )
    private val aol = ProviderGuide(
        id = "aol",
        title = R.string.account_setup_plenty_guide_aol_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_aol_1,
            R.string.account_setup_plenty_guide_yahoo_2,
            R.string.account_setup_plenty_guide_paste,
        ),
        link = "https://login.aol.com/account/security",
        linkLabel = R.string.account_setup_plenty_guide_aol_link,
    )
    private val fastmail = ProviderGuide(
        id = "fastmail",
        title = R.string.account_setup_plenty_guide_fastmail_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_fastmail_1,
            R.string.account_setup_plenty_guide_fastmail_2,
            R.string.account_setup_plenty_guide_paste,
        ),
        link = "https://app.fastmail.com/settings/security/apps",
        linkLabel = R.string.account_setup_plenty_guide_fastmail_link,
    )
    private val gmx = ProviderGuide(
        id = "gmx",
        title = R.string.account_setup_plenty_guide_gmx_title,
        steps = listOf(
            R.string.account_setup_plenty_guide_gmx_1,
            R.string.account_setup_plenty_guide_gmx_2,
            R.string.account_setup_plenty_guide_gmx_3,
        ),
        link = null,
        linkLabel = 0,
    )
    private val outlook = ProviderGuide(
        id = "outlook",
        title = R.string.account_setup_plenty_guide_outlook_title,
        intro = R.string.account_setup_plenty_guide_outlook_why,
        steps = listOf(
            R.string.account_setup_plenty_guide_outlook_1,
            R.string.account_setup_plenty_guide_outlook_2,
            R.string.account_setup_plenty_guide_outlook_3,
            R.string.account_setup_plenty_guide_outlook_4,
        ),
        link = "https://outlook.live.com/mail/0/options/mail/forwarding",
        linkLabel = R.string.account_setup_plenty_guide_outlook_link,
        blocked = true,
    )
    private val proton = ProviderGuide(
        id = "proton",
        title = R.string.account_setup_plenty_guide_proton_title,
        intro = R.string.account_setup_plenty_guide_proton_1,
        steps = emptyList(),
        link = null,
        linkLabel = 0,
        blocked = true,
    )

    private val byDomain: Map<String, ProviderGuide> = buildMap {
        listOf("gmail.com", "googlemail.com").forEach { put(it, gmail) }
        listOf("icloud.com", "me.com", "mac.com").forEach { put(it, icloud) }
        listOf(
            "yahoo.com", "yahoo.com.au", "yahoo.co.uk", "yahoo.co.nz", "yahoo.ca", "yahoo.co.in", "yahoo.fr",
            "yahoo.de", "yahoo.es", "yahoo.it", "ymail.com", "rocketmail.com",
        ).forEach { put(it, yahoo) }
        listOf("aol.com", "aim.com").forEach { put(it, aol) }
        listOf("fastmail.com", "fastmail.fm").forEach { put(it, fastmail) }
        listOf("gmx.com", "gmx.net", "gmx.de", "gmx.at", "gmx.ch", "gmx.co.uk").forEach { put(it, gmx) }
        listOf(
            "outlook.com", "outlook.com.au", "hotmail.com", "hotmail.com.au", "hotmail.co.uk", "live.com",
            "live.com.au", "msn.com", "windowslive.com",
        ).forEach { put(it, outlook) }
        listOf("proton.me", "protonmail.com", "protonmail.ch", "pm.me").forEach { put(it, proton) }
    }

    /** The guide for this email address's provider, or null when it can be set up without one. */
    fun forEmail(email: String): ProviderGuide? {
        val at = email.lastIndexOf('@')
        if (at < 0 || at == email.length - 1) return null
        return byDomain[email.substring(at + 1).trim().lowercase()]
    }
}

@Composable
internal fun ProviderGuideView(
    guide: ProviderGuide,
    modifier: Modifier = Modifier,
) {
    val uriHandler = LocalUriHandler.current
    CardFilled(modifier = modifier.testTag("plenty_provider_guide_${guide.id}")) {
        Column(modifier = Modifier.padding(BoltTheme.spacings.double)) {
            TextTitleMedium(text = stringResource(guide.title))
            Spacer(modifier = Modifier.height(BoltTheme.spacings.default))
            guide.intro?.let {
                TextBodyMedium(text = stringResource(it), modifier = Modifier.padding(vertical = BoltTheme.spacings.quarter))
            }
            guide.steps.forEachIndexed { i, step ->
                TextBodyMedium(
                    text = "${i + 1}. ${stringResource(step)}",
                    modifier = Modifier.padding(vertical = BoltTheme.spacings.quarter),
                )
            }
            if (guide.link != null) {
                ButtonText(
                    text = stringResource(guide.linkLabel),
                    onClick = { runCatching { uriHandler.openUri(guide.link) } },
                )
            }
        }
    }
}
