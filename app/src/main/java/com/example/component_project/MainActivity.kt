package com.example.component_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.component_project.bottom_nav_bar.AppNavHost
import com.example.component_project.bottom_nav_bar.BottomAppBarExample
import com.example.component_project.bottom_nav_bar.Destination
import com.example.component_project.bottom_nav_bar.HomeAppBar
import com.example.component_project.bottom_nav_bar.MenuAppBar
import com.example.component_project.bottom_nav_bar.MyApp
import com.example.component_project.bottom_nav_bar.RootNavHost
import com.example.component_project.bottom_nav_bar.SettingsAppBar
import com.example.component_project.bottom_nav_bar.SongsAppBar
import com.example.component_project.ui.theme.Component_projectTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RootNavHost()
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    RootNavHost()
}