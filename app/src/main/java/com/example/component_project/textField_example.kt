package com.example.component_project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SimpleTextFieldSample() {
    var inputText by remember { mutableStateOf("") }
    var displayText by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        Text(displayText, style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.SemiBold))
        Spacer(modifier = Modifier.height(50.dp))
        OutlinedTextField(
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2F5596),
                unfocusedBorderColor = Color(0xFFd5ddea),
                disabledBorderColor = Color(0xFFFF0000)
            ),
            value = inputText,
            onValueChange = { newText ->
                inputText = newText
            },
            label = { Text("Your name") },
            placeholder = { Text("Enter your name") }
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedButton(onClick = {
            displayText = inputText
            inputText = ""
            focusManager.clearFocus()
        }) {
            Text("Press")
        }
    }
}