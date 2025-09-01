package org.github.uu9

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.*
import org.jetbrains.compose.resources.stringResource
import todolist.composeapp.generated.resources.Res
import todolist.composeapp.generated.resources.always_on_top
import todolist.composeapp.generated.resources.app_name
import todolist.composeapp.generated.resources.settings

fun main() = application {
    var alwaysOnTop by remember { mutableStateOf(false)}
    Window(
        state = WindowState(
            position = WindowPosition.Aligned(alignment = Alignment.TopEnd),
            size = DpSize(210.dp, 300.dp)
        ),
        onCloseRequest = ::exitApplication,
        title = stringResource(Res.string.app_name),
        alwaysOnTop = alwaysOnTop
    ) {
        MenuBar {
            Menu(stringResource(Res.string.settings)) {
                CheckboxItem(
                    text = stringResource(Res.string.always_on_top),
                    checked = alwaysOnTop,
                    onCheckedChange = {
                        alwaysOnTop = it
                    }
                )
            }
        }
        App()
    }
}