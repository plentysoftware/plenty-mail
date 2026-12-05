package net.thunderbird.core.ui.setting.dialog.ui.components.list.decoration

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.takeOrElse
import net.thunderbird.components.ui.bolt.atom.text.TextTitleMedium
import net.thunderbird.components.ui.bolt.theme.BoltTheme
import net.thunderbird.core.ui.setting.SettingDecoration

@Composable
internal fun SectionHeaderItem(
    setting: SettingDecoration.SectionHeader,
    modifier: Modifier = Modifier,
) {
    // Plenty Mail: section names in the app colour, just above their card
    Column(modifier = modifier.padding(start = BoltTheme.spacings.default, top = BoltTheme.spacings.double, bottom = BoltTheme.spacings.default)) {
        TextTitleMedium(
            text = setting.title(),
            color = setting.color().takeOrElse { BoltTheme.colors.primaryContainer },
        )
    }
}
