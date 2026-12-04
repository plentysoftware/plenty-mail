package net.thunderbird.android.auth

import net.thunderbird.core.common.oauth.OAuthConfiguration
import net.thunderbird.core.common.oauth.OAuthConfigurationFactory

/**
 * Plenty Mail signs in with a password (or an app password) everywhere. Signing in with Google, Microsoft, Yahoo or
 * AOL needs the app registered with each of them, which Plenty Mail isn't, so there are none here; account setup then
 * asks for a password, and shows how to make an app password where one is needed.
 */
class TbOAuthConfigurationFactory : OAuthConfigurationFactory {
    override fun createConfigurations(): Map<List<String>, OAuthConfiguration> = emptyMap()
}
