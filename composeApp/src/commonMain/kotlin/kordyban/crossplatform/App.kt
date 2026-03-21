package kordyban.crossplatform

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import co.touchlab.kermit.Logger
import androidx.compose.runtime.LaunchedEffect

import crossplatform.composeapp.generated.resources.Res
import crossplatform.composeapp.generated.resources.compose_multiplatform

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App(onExit: () -> Unit = {}) {
    MaterialTheme {
        val dateTimeManager = remember { DateTimeManagerImpl() }
        var menuExpanded by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            val currentTime = dateTimeManager.getCurrentTime()
            val timeZone = dateTimeManager.getCurrentTimeZone()
            Logger.i { "Додаток запущено! Поточний час: $currentTime, Зона: $timeZone" }
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Task Tracker") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    actions = {
                        TextButton(onClick = { menuExpanded = true }) {
                            Text("МЕНЮ")
                        }

                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(text = { Text("Створення") }, onClick = { menuExpanded = false })
                            DropdownMenuItem(text = { Text("Зчитування") }, onClick = { menuExpanded = false })
                            DropdownMenuItem(text = { Text("Оновлення") }, onClick = { menuExpanded = false })
                            DropdownMenuItem(text = { Text("Видалення") }, onClick = { menuExpanded = false })
                            DropdownMenuItem(text = { Text("Пошук") }, onClick = { menuExpanded = false })
                            DropdownMenuItem(text = { Text("Сортування") }, onClick = { menuExpanded = false })

                            HorizontalDivider()

                            DropdownMenuItem(
                                text = { Text("Вихід", color = MaterialTheme.colorScheme.error) },
                                onClick = {
                                    menuExpanded = false
                                    onExit()
                                }
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Тут буде список завдань")
            }
        }
    }
}