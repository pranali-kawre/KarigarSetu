package com.example.karigarsetu.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)
val artisanBottomItems = listOf(
    BottomNavItem(Screen.FeedGridScreen.route, "Community Hub", Icons.Default.Home),
    BottomNavItem(Screen.AddPostScreen.route, "New Post", Icons.Default.Add),
    BottomNavItem(Screen.MyWorkShopScreen.route, "My Workshop", Icons.Default.Person)
)
@Composable
fun BottomNavBar (
    items: List<BottomNavItem>,
    navController: NavController,

){
   val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar() {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(Screen.FeedGridScreen.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = {
                    Text(text = item.label)
                }
            )
        }
    }
    }

