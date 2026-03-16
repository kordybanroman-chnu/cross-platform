package kordyban.crossplatform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Task Tracker",
    ) {
        App(onExit = { exitApplication() })
    }
}