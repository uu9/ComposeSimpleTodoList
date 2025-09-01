package org.github.uu9

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.*

fun main() = application {
    var alwaysOnTop by remember { mutableStateOf(false)}
    Window(
        state = WindowState(
            position = WindowPosition.Aligned(alignment = Alignment.TopEnd),
            size = DpSize(210.dp, 300.dp)
        ),
        onCloseRequest = ::exitApplication,
        title = "Todo List",
        alwaysOnTop = alwaysOnTop
    ) {
        MenuBar {
            Menu("设置") {
                CheckboxItem(
                    text = "总在最上",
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