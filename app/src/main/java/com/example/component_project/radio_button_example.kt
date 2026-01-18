package com.example.component_project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RadioButtonExample(modifier: Modifier = Modifier) {

    val selectedOption = rememberSaveable { mutableStateOf("Calls") }

    Column(
        modifier
            .selectableGroup()
            .padding(horizontal = 24.dp)
    ) {

        Spacer(modifier = modifier.height(30.dp))

        Text(
            text = "Selected: ${selectedOption.value}",
            style = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
        )

        Spacer(modifier = modifier.height(30.dp))

        Row(
            modifier = modifier
                .fillMaxWidth()
                .selectable(
                    selected = selectedOption.value == "Calls",
                    onClick = { selectedOption.value = "Calls" }
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Calls")
            RadioButton(
                selected = selectedOption.value == "Calls",
                onClick = { selectedOption.value = "Calls" }
            )
        }

        Row(
            modifier = modifier
                .fillMaxWidth()
                .selectable(
                    selected = selectedOption.value == "Missed",
                    onClick = { selectedOption.value = "Missed" }
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Missed")
            RadioButton(
                selected = selectedOption.value == "Missed",
                onClick = { selectedOption.value = "Missed" }
            )
        }

        Row(
            modifier = modifier
                .fillMaxWidth()
                .selectable(
                    onClick = { selectedOption.value = "Motiur-Mostakim" },
                    selected = selectedOption.value == "Motiur-Mostakim"
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Motiur-Mostakim")
            RadioButton(onClick = {
                selectedOption.value = "Motiur-Mostakim"
            }, selected = selectedOption.value == "Motiur-Mostakim")
        }

        Spacer(modifier = modifier.height(30.dp))

        OutlinedButton(onClick = {

        }) {
            Text("Press")
        }
    }
}


@Composable
fun RadioButtonWithListExample(modifier: Modifier = Modifier) {
    val selectedOption = remember { mutableStateOf(RadioOptionClass.Calls) }
    Column(
        modifier
            .selectableGroup()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = modifier.height(30.dp))
        Text(
            "Selected: ${selectedOption.value}",
            style = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
        )
        Spacer(modifier = modifier.height(30.dp))
        RadioOptionClass.entries.forEach { options ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .selectable(
                        selected = (selectedOption.value == options),
                        onClick = { selectedOption.value = options },
                        role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (selectedOption.value == options),
                    onClick = { selectedOption.value = options }
                )
                Text(
                    text = options.name,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
        Spacer(modifier = modifier.height(30.dp))
        OutlinedButton(onClick = {

        }) {
            Text("Press")
        }
    }
}
