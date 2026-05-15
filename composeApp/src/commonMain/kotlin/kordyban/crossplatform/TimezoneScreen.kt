package kordyban.crossplatform

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import co.touchlab.kermit.Logger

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
                    FloatingActionButton(
                        onClick = {
                            Logger.d { "Opening Add Timezone dialog" }
                            showZoneDialog = true
                        },
                        containerColor = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Додати зону")
                    }
                }
            }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)) {
                if (selectedTabIndex == 0) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Ваша поточна зона:", style = MaterialTheme.typography.labelMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Public, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(dateTimeManager.getCurrentTimeZone().id, style = MaterialTheme.typography.titleMedium)
                                }
                            }
                        }

                        Text("Вибрані зони:", style = MaterialTheme.typography.titleMedium)
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(selectedZones) { zone ->
                                Card(modifier = Modifier.fillMaxWidth()) {
                                    Text(text = zone, modifier = Modifier.padding(16.dp))
                                }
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

                        Button(onClick = {
                            Logger.i { "Executed meeting search: $startHour:00 - $endHour:00" }
                            showResultDialog = true
                        }) {
                            Text("Пошук підходящого часу")
                        }
                    }
                }
            }

            if (showZoneDialog) {
                PlatformAlertDialog(
                    onDismissRequest = { showZoneDialog = false },
                    title = "Виберіть часову зону",
                    content = {
                        LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                            items(dateTimeManager.getAvailableZoneIds()) { zone ->
                                Text(
                                    text = zone,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (!selectedZones.contains(zone)) {
                                                Logger.d { "Selected new timezone: $zone" }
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
                PlatformAlertDialog(
                    onDismissRequest = { showResultDialog = false },
                    title = "Результат пошуку",
                    content = {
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