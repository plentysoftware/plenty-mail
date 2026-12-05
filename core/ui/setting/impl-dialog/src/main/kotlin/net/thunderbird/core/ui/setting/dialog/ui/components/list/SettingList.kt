package net.thunderbird.core.ui.setting.dialog.ui.components.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import net.thunderbird.components.ui.bolt.theme.BoltTheme
import net.thunderbird.core.ui.setting.Setting
import net.thunderbird.core.ui.setting.SettingDecoration
import net.thunderbird.core.ui.setting.SettingValue
import net.thunderbird.core.ui.setting.Settings

/**
 * Plenty Mail: the settings drawn the Plenty way, each run of settings between two section headers on one rounded
 * card (the card colour on the page colour), with a gap where Thunderbird drew a divider.
 */
@Composable
internal fun SettingList(
    settings: Settings,
    onItemClick: (index: Int, item: Setting) -> Unit,
    onSettingValueChange: (SettingValue<*>) -> Unit,
    modifier: Modifier = Modifier,
) {
    fun isCard(i: Int) = i in settings.indices && settings[i] !is SettingDecoration.SectionHeader &&
        settings[i] !is SettingDecoration.SectionDivider
    LazyColumn(
        modifier = modifier.background(BoltTheme.colors.surface),
    ) {
        itemsIndexed(settings) { index, setting ->
            if (!isCard(index)) {
                SettingItem(
                    setting = setting,
                    onClick = { onItemClick(index, setting) },
                    onSettingValueChange = onSettingValueChange,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = SIDE.dp),
                )
                return@itemsIndexed
            }
            val top = if (!isCard(index - 1)) RADIUS.dp else 0.dp
            val bottom = if (!isCard(index + 1)) RADIUS.dp else 0.dp
            SettingItem(
                setting = setting,
                onClick = { onItemClick(index, setting) },
                onSettingValueChange = onSettingValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = SIDE.dp, end = SIDE.dp, top = if (index == 0) GAP.dp else 0.dp, bottom = if (bottom > 0.dp) GAP.dp else 0.dp)
                    .clip(RoundedCornerShape(topStart = top, topEnd = top, bottomStart = bottom, bottomEnd = bottom))
                    .background(BoltTheme.colors.surfaceContainerLowest),
            )
        }
    }
}

private const val SIDE = 16
private const val RADIUS = 20
private const val GAP = 10
