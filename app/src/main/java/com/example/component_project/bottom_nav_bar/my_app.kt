package com.example.component_project.bottom_nav_bar

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.component_project.NavigationDrawerExample
import com.example.component_project.ui.theme.Component_projectTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp(rootNavController: NavHostController) {

    val navController = rememberNavController()
    val startDestination = Destination.HOME
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    Component_projectTheme {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = { NavigationDrawerExample() }
        ) {
            Scaffold(
                topBar = {
                    when (currentRoute) {
                        Destination.HOME.route -> HomeAppBar {
                            scope.launch { drawerState.open() }
                        }
                        Destination.MENU.route -> MenuAppBar()
                        Destination.SONGS.route -> SongsAppBar()
                        Destination.SETTINGS.route -> SettingsAppBar()
                    }
                },
                bottomBar = {
                    BottomAppBarExample(
                        navController = navController,
                        startDestination = startDestination
                    )
                }
            ) { padding ->
                AppNavHost(
                    navController = navController,
                    rootNavController = rootNavController,
                    startDestination = startDestination,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}
