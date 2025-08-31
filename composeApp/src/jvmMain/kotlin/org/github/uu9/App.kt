package org.github.uu9

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.github.uu9.reorderable.ReorderableItem
import org.github.uu9.reorderable.detectReorderAfterLongPress
import org.github.uu9.reorderable.rememberReorderableLazyListState
import org.github.uu9.reorderable.reorderable
import org.github.uu9.viewmodels.CheckItem
import org.github.uu9.viewmodels.CheckViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
@Preview
fun App() {
    MaterialTheme {
        VerticalReorderList()
    }
}

@Composable
@Preview
fun VerticalReorderList(viewModel: CheckViewModel = viewModel()) {
    val state = rememberReorderableLazyListState(onMove = { from, to ->
        viewModel.moveItem(from.index, to.index)
    })
    LazyColumn(
        state = state.listState,
        modifier = Modifier
            .reorderable(state)
            .detectReorderAfterLongPress(state)
            .fillMaxSize()
    ) {
        items(viewModel.items, { it }) { item ->
            ReorderableItem(state, key = item) { isDragging ->
                val elevation = animateDpAsState(if (isDragging) 16.dp else 0.dp)
                Column(
                    modifier = Modifier
                        .shadow(elevation.value)
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    CheckEntry(item, onCheckedChange = {})
                }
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
            .clickable { onCheckedChange(!item.isChecked) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = item.isChecked,
            onCheckedChange = onCheckedChange,
        )
        Text(text = item.text)
    }
}