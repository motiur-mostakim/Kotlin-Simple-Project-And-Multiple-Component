package com.example.component_project.bottom_nav_bar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    rootNavController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route,
        modifier = modifier
    ) {
        composable(Destination.SONGS.route) {
            SongsScreen()
        }
        composable(Destination.HOME.route) {
            HomeScreen()
        }
        composable(Destination.SETTINGS.route) {
            SettingsScreen()
        }
        composable(Destination.MENU.route) {
            MenuScreen(rootNavController)
        }
    }
}

