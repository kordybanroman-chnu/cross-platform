package kordyban.crossplatform

import androidx.compose.runtime.Composable

@Composable
expect fun PlatformAlertDialog(
    onDismissRequest: () -> Unit,
    title: String,
    content: @Composable () -> Unit,
    confirmButton: @Composable () -> Unit
)

@Composable
expect fun PlatformSecondaryWindow(
    isOpen: Boolean,
    onCloseRequest: () -> Unit,
    title: String,
    content: @Composable () -> Unit
)