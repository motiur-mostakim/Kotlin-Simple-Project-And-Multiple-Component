package com.example.component_project

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

@Composable
fun AlertDialogExample(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    onConfirmRequest: () -> Unit,
) {
    AlertDialog(
        icon = {
            Icon(Icons.Default.ShoppingCart, contentDescription = null)
        },
        title = {
            Text("Motiur-Mostakim")
        },
        text = {
            Text("This is Motiur-Mostakim")
        },
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(onClick = {
                onConfirmRequest()
            }) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismissRequest()
            }) {
                Text("Dismiss")
            }
        }
    )
}

@Composable
fun OpenDialogButton(modifier: Modifier = Modifier) {
    val openAlertDialog = rememberSaveable { mutableStateOf(false) }
    OutlinedButton(
        onClick = {
            openAlertDialog.value = true
        }
    ) {
        Text("Open Dialog")
    }
    if (openAlertDialog.value) {
        AlertDialogExample(modifier = modifier, onDismissRequest = {
            openAlertDialog.value = false
        }, onConfirmRequest = {
            openAlertDialog.value = false
            println("Confirmation registered")
        })
    }
}