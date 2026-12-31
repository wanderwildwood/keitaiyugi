package com.swordfish.lemuroid.app.utils.android.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mudita.mmd.components.switcher.SwitchMMD

/**
 * True on a settings screen ([LemuroidSettingsPage]), where rows are drawn plain: the name larger,
 * a quiet line under it only where there is something to say, the switch on the right, no boxes
 * and no lines. The in-game menu uses the same row functions and keeps its own look.
 */
internal val LocalPlainSettings = staticCompositionLocalOf { false }

/** A group of settings: a small bold heading, then its rows. */
@Composable
fun PlainSettingsGroup(
    title: @Composable (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        if (title != null) {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 2.dp)
                        .semantics(mergeDescendants = true) { heading() },
            ) {
                val style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                ProvideTextStyle(value = style) { title() }
            }
        }
        content()
    }
}

@Composable
internal fun PlainSettingsLink(
    enabled: Boolean,
    title: @Composable () -> Unit,
    subtitle: (@Composable () -> Unit)?,
    action: (@Composable () -> Unit)?,
    onClick: () -> Unit,
) {
    PlainSettingsRow(
        modifier = Modifier.clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        title = title,
        subtitle = subtitle,
        end = action,
    )
}

@Composable
internal fun PlainSettingsSwitch(
    enabled: Boolean,
    checked: Boolean,
    title: @Composable () -> Unit,
    subtitle: (@Composable () -> Unit)?,
    onCheckedChange: (Boolean) -> Unit,
) {
    PlainSettingsRow(
        modifier =
            Modifier.toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange,
            ),
        title = title,
        subtitle = subtitle,
        // The row takes the press, so the switch itself takes none.
        end = { SwitchMMD(checked = checked, onCheckedChange = null, enabled = enabled) },
    )
}

@Composable
private fun PlainSettingsRow(
    modifier: Modifier,
    title: @Composable () -> Unit,
    subtitle: (@Composable () -> Unit)?,
    end: (@Composable () -> Unit)?,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .then(modifier)
                .heightIn(min = 48.dp)
                .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            val name = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Normal)
            ProvideTextStyle(value = name) { title() }
            if (subtitle != null) {
                ProvideTextStyle(value = MaterialTheme.typography.bodySmall) { subtitle() }
            }
        }
        if (end != null) {
            Spacer(Modifier.width(12.dp))
            end()
        }
    }
}
