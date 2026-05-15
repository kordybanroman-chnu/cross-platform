package kordyban.crossplatform

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import co.touchlab.kermit.Logger

class MainScreen(val onExit: () -> Unit) : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        var menuExpanded by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            Logger.i { "MainScreen displayed" }
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Task Tracker", style = MaterialTheme.typography.titleLarge) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    actions = {
                        TextButton(onClick = { menuExpanded = true }) { Text("МЕНЮ") }
                        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                            DropdownMenuItem(
                                text = { Text("Вихід", color = MaterialTheme.colorScheme.error) },
                                onClick = {
                                    Logger.i { "User clicked Exit" }
                                    menuExpanded = false
                                    onExit()
                                }
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                ElevatedButton(
                    onClick = {
                        Logger.d { "Navigating to ComponentsScreen" }
                        navigator.push(ComponentsScreen())
                    },
                    modifier = Modifier.fillMaxWidth(0.6f).height(50.dp)
                ) {
                    Text("UI Компоненти")
                }
                Spacer(modifier = Modifier.height(16.dp))
                ElevatedButton(
                    onClick = {
                        Logger.d { "Navigating to TimezoneScreen" }
                        navigator.push(TimezoneScreen())
                    },
                    modifier = Modifier.fillMaxWidth(0.6f).height(50.dp)
                ) {
                    Text("Таймзони")
                }
            }
        }
    }
}