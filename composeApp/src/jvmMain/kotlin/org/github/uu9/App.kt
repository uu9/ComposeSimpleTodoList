package org.github.uu9

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.ContextMenuArea
import androidx.compose.foundation.ContextMenuItem
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.github.uu9.reorderable.ReorderableItem
import org.github.uu9.reorderable.detectReorderAfterLongPress
import org.github.uu9.reorderable.rememberReorderableLazyListState
import org.github.uu9.reorderable.reorderable
import org.github.uu9.viewmodels.CheckItem
import org.github.uu9.viewmodels.CheckViewModel
import org.github.uu9.viewmodels.EditType
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import todolist.composeapp.generated.resources.Res
import todolist.composeapp.generated.resources.add
import todolist.composeapp.generated.resources.delete
import todolist.composeapp.generated.resources.edit


@Composable
@Preview
fun App() {
    MaterialTheme {
        ReorderList()
    }
}

@Composable
@Preview
fun ReorderList(viewModel: CheckViewModel = viewModel()) {
    val state = rememberReorderableLazyListState(onMove = { from, to ->
        viewModel.moveItem(from.index, to.index)
    })
    var dialogMode by remember { mutableStateOf(EditType.None) }
    var dialogInputText by remember { mutableStateOf("") }
    var dialogCurrentItemId by remember { mutableStateOf(0L) }

    val stringAdd = stringResource(Res.string.add)
    val stringEdit = stringResource(Res.string.edit)
    val stringDelete = stringResource(Res.string.delete)

    ContextMenuArea(
        items = {
            listOf(
                ContextMenuItem(stringAdd) {
                    dialogMode = EditType.Add
                    dialogInputText = ""
                }
            )
        }
    ) {
        LazyColumn(
            state = state.listState,
            modifier = Modifier
                .reorderable(state)
                .detectReorderAfterLongPress(state)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer)
        ) {
            items(viewModel.items, { it }) { item ->
                ReorderableItem(state, key = item) { isDragging ->
                    val elevation = animateDpAsState(if (isDragging) 16.dp else 0.dp)
                    ContextMenuArea(
                        items = {
                            listOf(
                                ContextMenuItem(stringAdd) {
                                    dialogMode = EditType.Add
                                    dialogInputText = ""
                                },
                                ContextMenuItem(stringEdit) {
                                    dialogMode = EditType.Edit
                                    dialogInputText = item.text
                                    dialogCurrentItemId = item.id
                                },
                                ContextMenuItem(stringDelete) {
                                    viewModel.removeItem(item.id)
                                }
                            )
                        }
                    ) {
                        Column(modifier = Modifier.shadow(elevation.value)) {
                            CheckEntry(item, onCheckedChange = { viewModel.toggleItem(item.id) })
                        }
                    }
                }
            }
        }
        if (dialogMode != EditType.None) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentSize(align = Alignment.Center)
            ) {
                InputDialog(
                    onDismiss = { dialogMode = EditType.None },
                    onConfirm = { text ->
                        when (dialogMode) {
                            EditType.Add -> viewModel.addItem(text)
                            EditType.Edit -> viewModel.updateItem(dialogCurrentItemId, text)
                            else -> {}
                        }
                        dialogMode = EditType.None
                    },
                    defaultText = dialogInputText
                )
            }
        }
    }
}


@Composable
fun CheckEntry(
    item: CheckItem,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = {}),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.isChecked,
            onCheckedChange = onCheckedChange,
        )
        Text(
            text = item.text,
            textDecoration = if (item.isChecked) {
                TextDecoration.LineThrough
            } else {
                TextDecoration.None
            }
        )
    }
}