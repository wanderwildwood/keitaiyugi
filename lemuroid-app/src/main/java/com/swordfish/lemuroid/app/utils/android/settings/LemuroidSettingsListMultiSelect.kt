package com.swordfish.lemuroid.app.utils.android.settings

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.alorma.compose.settings.storage.base.SettingValueState
import com.mudita.mmd.components.buttons.OutlinedButtonMMD
import com.mudita.mmd.components.checkbox.CheckboxMMD
import com.mudita.mmd.components.text.TextMMD
import com.swordfish.lemuroid.app.mobile.shared.compose.ui.EInkAlertDialog
import com.swordfish.lemuroid.app.mobile.shared.compose.ui.PagedColumn

@Composable
fun LemuroidSettingsListMultiSelect(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    state: SettingValueState<Set<String>>,
    title: @Composable () -> Unit,
    entryValues: List<String>,
    entries: List<String>,
    icon: @Composable (() -> Unit)? = null,
    confirmButton: String,
    subtitle: @Composable (() -> Unit)? = null,
    onItemsSelected: ((List<String>) -> Unit)? = null,
    action: @Composable (() -> Unit)? = null,
    rowSubtitle: @Composable (() -> Unit)? = subtitle,
) {
    if (entryValues.size != entries.size) {
        throw IllegalArgumentException("entries and entryValues need to have the same size")
    }

    var showDialog by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    LemuroidSettingsMenuLink(
        enabled = enabled,
        icon = icon,
        title = title,
        subtitle = rowSubtitle,
        action = action,
        onClick = { showDialog = true },
    )

    if (!showDialog) return

    val onAdd: (Int) -> Unit = { selectedIndex ->
        val mutable = state.value.toMutableSet()
        mutable.add(entryValues[selectedIndex])
        state.value = mutable
    }
    val onRemove: (Int) -> Unit = { selectedIndex ->
        val mutable = state.value.toMutableSet()
        mutable.remove(entryValues[selectedIndex])
        state.value = mutable
    }

    EInkAlertDialog(
        title = title,
        text = {
            // Paged, not scrolled: MMD's list steps four rows to a swipe and stops, with no
            // scrollbar beside it. Nothing on this panel coasts.
            PagedColumn(Modifier.heightIn(max = 420.dp)) {
                if (subtitle != null) {
                    item {
                        subtitle()
                        Spacer(modifier = Modifier.size(8.dp))
                    }
                }
                itemsIndexed(entryValues) { index, entryValue ->
                    val isSelected by rememberUpdatedState(newValue = state.value.contains(entryValue))
                    Row(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .toggleable(
                                    role = Role.Checkbox,
                                    value = isSelected,
                                    onValueChange = {
                                        if (isSelected) {
                                            onRemove(index)
                                        } else {
                                            onAdd(index)
                                        }
                                    },
                                ),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextMMD(
                            text = entries[index],
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f),
                        )
                        // MMD's box takes the press whatever it is given, so it is given the
                        // same toggle as the row; with null a press on the box did nothing.
                        CheckboxMMD(
                            checked = isSelected,
                            onCheckedChange = {
                                if (isSelected) {
                                    onRemove(index)
                                } else {
                                    onAdd(index)
                                }
                            },
                        )
                    }
                }
            }
        },
        onDismissRequest = { showDialog = false },
        confirmButton = {
            OutlinedButtonMMD(
                onClick = {
                    showDialog = false
                    onItemsSelected?.invoke(entryValues.filter { state.value.contains(it) })
                },
                modifier = Modifier.fillMaxWidth(),
            ) { TextMMD(text = confirmButton) }
        },
    )
}
