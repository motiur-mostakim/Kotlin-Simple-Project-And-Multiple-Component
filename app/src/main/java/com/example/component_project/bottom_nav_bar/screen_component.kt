package com.example.component_project.bottom_nav_bar

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.component_project.AdvancedTimePickerExample
import com.example.component_project.PullToRefreshBasicSample
import com.example.component_project.RadioButtonExample
import com.example.component_project.RadioButtonWithListExample
import com.example.component_project.SimpleTextFieldSample
import com.example.component_project.SwitchWithIconExample
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("DefaultLocale")
@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SongsScreen() {
    var showPicker by remember { mutableStateOf(false) }
    var selectedTime by remember { mutableStateOf("No time selected") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = selectedTime)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { showPicker = true }
            ) {
                Text("Pick Time")
            }
        }

        if (showPicker) {
            AdvancedTimePickerExample(
                onConfirm = { state ->
                    val hour = state.hour
                    val minute = state.minute

                    selectedTime = String.format("%02d:%02d", hour, minute)
                    showPicker = false
                },
                onDismiss = {
                    showPicker = false
                }
            )
        }
    }
}

@Composable
fun HomeScreen() {
    var items by remember { mutableStateOf(List(20) { "Item ${it + 1}" }) }
    var isRefreshing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            PullToRefreshBasicSample(
                items = items,
                isRefreshing = isRefreshing,
                onRefresh = {
                    scope.launch {
                        isRefreshing = true
                        delay(2000)
                        items = listOf("New Item ${items.size + 1}") + items
                        isRefreshing = false
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun SettingsScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Text("Settings Screen")
            RadioButtonWithListExample()
        }
    }
}


@Composable
fun MenuScreen(rootNavController: NavHostController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = {
            rootNavController.navigate(Destination.Menu_Screen.route)
        }) {
            Text("Navigate Screen")
        }
    }
}

