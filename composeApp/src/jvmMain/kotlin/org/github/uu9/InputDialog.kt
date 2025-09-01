package org.github.uu9

import androidx.compose.material3.*
import androidx.compose.runtime.*
import org.jetbrains.compose.resources.stringResource
import todolist.composeapp.generated.resources.Res
import todolist.composeapp.generated.resources.add_item_title
import todolist.composeapp.generated.resources.cancel
import todolist.composeapp.generated.resources.confirm

@Composable
fun InputDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
    defaultText: String = ""
) {
    var inputText by remember { mutableStateOf(defaultText) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.add_item_title)) },
        text = {
            TextField(
                value = inputText,
                onValueChange = { inputText = it },
                singleLine = true
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(inputText)
                    onDismiss()
                }
            ) {
                Text(stringResource(Res.string.confirm))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.cancel))
            }
        }
    )
}
