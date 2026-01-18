package com.example.component_project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BadgeBoxExample(modifier: Modifier = Modifier) {
    BadgedBox(
        badge = {
            Badge(
                containerColor = Color.Red,
                contentColor = Color.White,
                modifier = modifier.offset(x = 0.dp, y = (-6).dp)
            ) {
                Text("5")
            }
        }) {
        Icon(imageVector = Icons.Filled.Email, contentDescription = null)
    }
}

@Composable
fun BadgeBoxItemCountExample(modifier: Modifier = Modifier) {
    var itemCount by remember { mutableIntStateOf(0) }
    Column(
        verticalArrangement = Arrangement.spacedBy(46.dp)
    ) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = Color.Red,
                    contentColor = Color.White,
                    modifier = modifier.offset(x = 0.dp, y = (-6).dp)
                ) {
                    Text("$itemCount")
                }
            }) {
            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null)
        }
        Button(onClick = { itemCount++ }) {
            Text("Add item")
        }
        Button(onClick = { if (itemCount > 0) itemCount-- }) {
            Text("Remove item")
        }
    }
}