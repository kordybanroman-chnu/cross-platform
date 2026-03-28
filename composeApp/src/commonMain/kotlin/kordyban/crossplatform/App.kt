package kordyban.crossplatform

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator

@Composable
fun App(onExit: () -> Unit = {}) {
    AppTheme {
        Navigator(MainScreen(onExit))
    }
}