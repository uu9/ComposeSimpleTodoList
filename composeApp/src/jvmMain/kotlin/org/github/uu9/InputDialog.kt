package org.github.uu9

import androidx.compose.material.minimumInteractiveComponentSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun InputDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
    defaultText: String = ""
) {
    var inputText by remember { mutableStateOf(defaultText) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("添加新项目") },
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
                Text("确认")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}
