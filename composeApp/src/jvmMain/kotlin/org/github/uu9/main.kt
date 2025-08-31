package org.github.uu9

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        state = WindowState(
            position = WindowPosition.Aligned(alignment = Alignment.TopEnd),
            size = DpSize(210.dp, 300.dp)
        ),
        onCloseRequest = ::exitApplication,
        title = "TodoList",
    ) {
        App()
    }
}