package com.example.component_project

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ButtonExample(modifier: Modifier = Modifier) {
    Button(
        shape = RoundedCornerShape(4.dp),
        colors = ButtonColors(
            containerColor = Color(0xFFFF4F5E),
            contentColor = Color(0xFF111111),
            disabledContentColor = Color(0xFFFF4F5E),
            disabledContainerColor = Color(0xFFFF4F5E)
        ),
        modifier = modifier.size(width = 200.dp, height = 46.dp),
        onClick = {

    }) {
        Icon(Icons.Default.ShoppingCart, contentDescription = null)
    }
}

@Composable
fun FilledButtonExample(modifier: Modifier = Modifier) {
    FilledIconButton(
        colors = IconButtonColors(
            containerColor = Color(0xFF2F5596),
            contentColor = Color(0xFFFFFFFF),
            disabledContentColor = Color(0xFFFF4F5E),
            disabledContainerColor = Color(0xFFFF4F5E)
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier.size(height = 46.dp, width = 200.dp),
        onClick = {}) {
        Text("Press")
    }
}

@Composable
fun ElevatedButtonExample(modifier: Modifier = Modifier) {
    ElevatedButton(
        border = BorderStroke(1.dp, color = Color(0xFF2F5596)),
        shape = RoundedCornerShape(8.dp),
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = 0.dp
        ),
        colors = ButtonColors(
            containerColor = Color(0xFFFFFFFF),
            contentColor = Color(0xFF2F5596),
            disabledContentColor = Color(0xFFFF4F5E),
            disabledContainerColor = Color(0xFFFF4F5E)
        ),
        modifier = modifier.size(height = 46.dp, width = 200.dp),
        onClick = {}) {
        Text("Press")
    }
}

@Composable
fun OutlineButtonExample(modifier: Modifier = Modifier) {
    OutlinedButton(
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = 0.dp
        ),
        border = BorderStroke(1.dp, color = Color(0xFF2F5596)),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonColors(
            containerColor = Color(0xFFFFFFFF),
            contentColor = Color(0xFF2F5596),
            disabledContentColor = Color(0xFFFF4F5E),
            disabledContainerColor = Color(0xFFFF4F5E)
        ),
        modifier = modifier.size(height = 46.dp, width = 200.dp),
        onClick = {}) {
        Text("Press")
    }
}