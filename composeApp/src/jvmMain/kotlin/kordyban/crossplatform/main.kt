package kordyban.crossplatform

import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyShortcut
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import co.touchlab.kermit.Logger

fun main() = application {
    Logger.i { "Starting Desktop Application" }

    Window(
        onCloseRequest = ::exitApplication,
        title = "Task Tracker",
    ) {
        MenuBar {
            Menu("Файл") {
                Item(
                    "Вихід",
                    shortcut = KeyShortcut(Key.Q, ctrl = true)
                ) {
                    Logger.i { "Exit initiated via hotkey (Ctrl+Q)" }
                    exitApplication()
                }
            }
            Menu("Допомога") {
                Item(
                    "Про застосунок",
                    shortcut = KeyShortcut(Key.H, ctrl = true)
                ) {
                    Logger.i { "About opened via hotkey (Ctrl+H)" }
                }
            }
        }

        App(onExit = { exitApplication() })
    }
}