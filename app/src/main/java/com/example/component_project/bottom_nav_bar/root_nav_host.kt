package com.example.component_project.bottom_nav_bar

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.component_project.api_integrate.CategoryScreen
import com.example.component_project.api_integrate.ProductScreen
import com.example.component_project.screen_design.MenuScreenDesign
import com.example.component_project.screen_design.RewardScreen

@Composable
fun RootNavHost() {
    val rootNavController = rememberNavController()

    NavHost(
        navController = rootNavController,
        startDestination = "bottom_graph"
    ) {
        composable("bottom_graph") {
            MyApp(rootNavController)
        }

        composable(Destination.Menu_Screen.route) {
            MenuScreenDesign(navController = rootNavController)
        }
        composable(Destination.Reward_Screen.route) {
            RewardScreen(navController = rootNavController)
        }
        composable(Destination.Product_Screen.route) {
            ProductScreen()
        }
        composable(Destination.Category_Screen.route) {
            CategoryScreen()
        }
    }
}
