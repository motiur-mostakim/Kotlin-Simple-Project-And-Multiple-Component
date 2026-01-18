package com.example.component_project

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun SwitchExample(modifier: Modifier = Modifier) {
    var checked by rememberSaveable { mutableStateOf(false) }

    Switch(checked = checked, onCheckedChange = {
        checked = it
    })
}

@Composable
fun SwitchWithIconExample(modifier: Modifier = Modifier) {
    var checked by rememberSaveable { mutableStateOf(false) }

    Switch(
        checked = checked, onCheckedChange = {
            checked = it
        },
        colors = SwitchDefaults.colors(
            checkedThumbColor = MaterialTheme.colorScheme.primary,
            checkedTrackColor = MaterialTheme.colorScheme.primaryContainer,
            uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
            uncheckedTrackColor = MaterialTheme.colorScheme.secondaryContainer,
        ),
        thumbContent = {
            if (checked) {
                Icon(
                    imageVector = Icons.Filled.Check, contentDescription = null,
                    tint = Color.White,
                    modifier = modifier.size(
                        SwitchDefaults.IconSize
                    )
                )
            } else {
                null
            }
        }
    )
}