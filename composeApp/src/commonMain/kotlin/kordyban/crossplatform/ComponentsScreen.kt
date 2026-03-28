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

class ComponentsScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        var showDateDialog by remember { mutableStateOf(false) }
        var showDialog by remember { mutableStateOf(false) }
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
                Button(onClick = {}) { Text("Standard Button") }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isChecked, onCheckedChange = { isChecked = it })
                    Text("Checkbox")
                }

                AssistChip(onClick = {}, label = { Text("Assist Chip") })

                Button(onClick = { showDateDialog = true }) { Text("Show Date Picker") }
                if (showDateDialog) {
                    val dateState = rememberDatePickerState()
                    DatePickerDialog(
                        onDismissRequest = { showDateDialog = false },
                        confirmButton = {
                            TextButton(onClick = { showDateDialog = false }) { Text("OK") }
                        }
                    ) {
                        DatePicker(state = dateState)
                    }
                }

                Button(onClick = { showDialog = true }) { Text("Show Alert Dialog") }
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        confirmButton = { TextButton(onClick = { showDialog = false }) { Text("Close") } },
                        title = { Text("Simple Dialog") },
                        text = { Text("This is a basic alert dialog.") }
                    )
                }

                HorizontalDivider()

                CircularProgressIndicator()

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = selectedRadio == 1, onClick = { selectedRadio = 1 })
                    Text("Option 1")
                    Spacer(modifier = Modifier.width(8.dp))
                    RadioButton(selected = selectedRadio == 2, onClick = { selectedRadio = 2 })
                    Text("Option 2")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Switch: ")
                    Switch(checked = isSwitched, onCheckedChange = { isSwitched = it })
                }

                var showTimeDialog by remember { mutableStateOf(false) }
                Button(onClick = { showTimeDialog = true }) { Text("Show Time Picker") }
                if (showTimeDialog) {
                    AlertDialog(
                        onDismissRequest = { showTimeDialog = false },
                        confirmButton = { TextButton(onClick = { showTimeDialog = false }) { Text("OK") } },
                        text = { Text("Time Picker placeholder") }
                    )
                }
            }
        }
    }
}