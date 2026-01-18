package com.example.component_project

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FloatingActionButtonExample(modifier: Modifier = Modifier) {
    FloatingActionButton(
        onClick = {}) {
        Row(modifier = modifier.padding(horizontal = 20.dp)) {
            Text("This is Motiur-Mostakim")
            Spacer(modifier = modifier.width(16.dp))
            Icon(Icons.Default.ShoppingCart, contentDescription = null)
        }
    }
}

@Composable
fun FloatingActinCircleExample(modifier: Modifier = Modifier) {
    FloatingActionButton(
        shape = CircleShape,
        onClick = {}) {
        Icon(Icons.Default.ShoppingCart, contentDescription = null)
    }
}