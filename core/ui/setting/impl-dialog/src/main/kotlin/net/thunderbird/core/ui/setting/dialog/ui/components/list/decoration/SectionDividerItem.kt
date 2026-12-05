package net.thunderbird.core.ui.setting.dialog.ui.components.list.decoration

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Plenty Mail: the gap between two cards of settings (the cards themselves separate the groups). */
@Composable
internal fun SectionDividerItem(
    modifier: Modifier = Modifier,
) {
    Spacer(modifier = modifier.height(4.dp))
}
