package com.example.component_project.bottom_nav_bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController

@Composable
fun BottomAppBarExample(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier,
) {
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }
    BottomAppBar(
        containerColor = Color.White,
    ) {
        NavigationBar(
            containerColor = Color.White,
            windowInsets = NavigationBarDefaults.windowInsets
        ) {
            Destination.entries
                .filter { it.isBottomBar }
                .forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        icon = {
                            destination.icon?.let {
                                Icon(
                                    it,
                                    contentDescription = null
                                )
                            }
                        },
                        label = { Text(destination.label) }
                    )
                }
        }
    }
}

enum class Destination(
    val label: String,
    val icon: ImageVector?,
    val route: String,
    val isBottomBar: Boolean = true,
) {
    HOME("Home", Icons.Default.Home, "home"),
    SONGS("Songs", Icons.Default.Face, "songs"),
    SETTINGS("Settings", Icons.Default.Settings, "settings"),
    MENU("Menu", Icons.Default.Menu, "menu"),
    Menu_Screen("Menu Screen", null, "menu_screen", false),
    Reward_Screen("Reward Screen", null, "reward_screen", false),

    Product_Screen("Product Screen", null, "product_screen", false),
    Category_Screen("Category Screen", null, "category_screen", false)
}