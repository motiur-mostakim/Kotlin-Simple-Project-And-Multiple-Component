package com.example.component_project

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun MenuExample(modifier: Modifier = Modifier) {
    var menuExpended by rememberSaveable { mutableStateOf(false) }

    Box {
        IconButton(onClick = {
            menuExpended = !menuExpended
        }) {
            Icon(Icons.Default.MoreVert, contentDescription = "More Options")
        }
        DropdownMenu(
            expanded = menuExpended,
            onDismissRequest = { menuExpended = false },
            containerColor = Color.White,
        ) {
            DropdownMenuItem(
                text = { Text("Option 1") },
                leadingIcon = { Icon(Icons.Default.ThumbUp, contentDescription = null) },
                onClick = {}
            )
            DropdownMenuItem(
                text = { Text("Option 2") },
                trailingIcon = {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null)
                },
                onClick = {}
            )
        }
    }
}