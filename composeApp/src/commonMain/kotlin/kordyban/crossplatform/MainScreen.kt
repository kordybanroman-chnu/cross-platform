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

class MainScreen(val onExit: () -> Unit) : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        var menuExpanded by remember { mutableStateOf(false) }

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
                            DropdownMenuItem(text = { Text("Вихід", color = MaterialTheme.colorScheme.error) },
                                onClick = { menuExpanded = false; onExit() }
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = { navigator.push(ComponentsScreen()) }) {
                    Text("Відкрити UI Компоненти")
                }
                Column(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Button(onClick = { navigator.push(ComponentsScreen()) }) {
                        Text("Відкрити UI Компоненти")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { navigator.push(TimezoneScreen()) }) {
                        Text("Відкрити Таймзони (Лаба 4)")
                    }
                }
            }
        }
    }
}