package kordyban.crossplatform

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import co.touchlab.kermit.Logger

class ComponentsScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        var showDialog by remember { mutableStateOf(false) }
        var showSecondaryWindow by remember { mutableStateOf(false) }
        var isChecked by remember { mutableStateOf(false) }
        var isSwitched by remember { mutableStateOf(false) }
        var selectedRadio by remember { mutableStateOf(1) }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("UI Components") },
                    navigationIcon = {
                        Button(onClick = { navigator.pop() }) { Text("Назад") }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Виклик PlatformAlertDialog
                Button(onClick = {
                    Logger.d { "Opening Simple Dialog" }
                    showDialog = true
                }) { Text("Показати діалог") }

                if (showDialog) {
                    PlatformAlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = "Platform Dialog",
                        content = { Text("This dialog opens in a separate window on Desktop!") },
                        confirmButton = {
                            TextButton(onClick = { showDialog = false }) { Text("Закрити") }
                        }
                    )
                }

                // Виклик багатовіконності
                Button(onClick = {
                    Logger.d { "Opening Secondary Window" }
                    showSecondaryWindow = true
                }) { Text("Відкрити додаткове вікно") }

                PlatformSecondaryWindow(
                    isOpen = showSecondaryWindow,
                    onCloseRequest = { showSecondaryWindow = false },
                    title = "Secondary Window",
                    content = {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Привіт з іншого вікна!", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isChecked, onCheckedChange = {
                        isChecked = it
                        Logger.v { "Checkbox toggled: $it" }
                    })
                    Text("Checkbox")
                }

                AssistChip(onClick = {}, label = { Text("Assist Chip") })
                CircularProgressIndicator()

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Switch: ")
                    Switch(checked = isSwitched, onCheckedChange = {
                        isSwitched = it
                        Logger.v { "Switch toggled: $it" }
                    })
                }
            }
        }
    }
}