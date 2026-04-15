package kordyban.crossplatform

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow

class TimezoneScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val dateTimeManager = remember { DateTimeManagerImpl() }

        var selectedTabIndex by remember { mutableStateOf(0) }
        val tabs = listOf("Часові зони", "Пошук зустрічі")

        var selectedZones by remember { mutableStateOf(listOf<String>()) }

        var showZoneDialog by remember { mutableStateOf(false) }
        var showResultDialog by remember { mutableStateOf(false) }

        var startHour by remember { mutableStateOf(9) }
        var endHour by remember { mutableStateOf(10) }

        Scaffold(
            topBar = {
                Column {
                    TopAppBar(
                        title = { Text("Timezone App") },
                        navigationIcon = {
                            Button(onClick = { navigator.pop() }) { Text("Назад") }
                        }
                    )
                    TabRow(selectedTabIndex = selectedTabIndex) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTabIndex == index,
                                onClick = { selectedTabIndex = index },
                                text = { Text(title) }
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                if (selectedTabIndex == 0) {
                    FloatingActionButton(onClick = { showZoneDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Додати зону")
                    }
                }
            }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)) {
                if (selectedTabIndex == 0) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Ваша поточна зона:", style = MaterialTheme.typography.labelMedium)
                                Text(dateTimeManager.getCurrentTimeZone().id, style = MaterialTheme.typography.titleMedium)
                            }
                        }

                        Text("Вибрані зони:", style = MaterialTheme.typography.titleMedium)
                        LazyColumn {
                            items(selectedZones) { zone ->
                                Text(
                                    text = zone,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                                )
                                HorizontalDivider()
                            }
                        }
                    }
                } else {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Виберіть інтервал зустрічі", style = MaterialTheme.typography.titleMedium)

                        CustomTimeSelector(label = "Початок", hour = startHour) { startHour = it }

                        CustomTimeSelector(label = "Кінець", hour = endHour) { endHour = it }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(onClick = { showResultDialog = true }) {
                            Text("Пошук підходящого часу")
                        }
                    }
                }
            }

            if (showZoneDialog) {
                AlertDialog(
                    onDismissRequest = { showZoneDialog = false },
                    title = { Text("Виберіть часову зону") },
                    text = {
                        LazyColumn(modifier = Modifier.fillMaxHeight(0.5f)) {
                            items(dateTimeManager.getAvailableZoneIds()) { zone ->
                                Text(
                                    text = zone,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (!selectedZones.contains(zone)) {
                                                selectedZones = selectedZones + zone
                                            }
                                            showZoneDialog = false
                                        }
                                        .padding(16.dp)
                                )
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showZoneDialog = false }) { Text("Закрити") }
                    }
                )
            }

            if (showResultDialog) {
                AlertDialog(
                    onDismissRequest = { showResultDialog = false },
                    title = { Text("Результат пошуку") },
                    text = {
                        Text("Заплановано зустріч з $startHour:00 до $endHour:00.\n\nВраховуючи ваші вибрані зони (${selectedZones.size} шт.), цей час є прийнятним для зустрічі.")
                    },
                    confirmButton = {
                        TextButton(onClick = { showResultDialog = false }) { Text("ОК") }
                    }
                )
            }
        }
    }
}

@Composable
fun CustomTimeSelector(label: String, hour: Int, onHourChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(label, modifier = Modifier.width(80.dp))
        Button(onClick = { if (hour > 0) onHourChange(hour - 1) }) { Text("-") }
        Text(text = "$hour:00", style = MaterialTheme.typography.titleMedium)
        Button(onClick = { if (hour < 23) onHourChange(hour + 1) }) { Text("+") }
    }
}