package com.example.karigarsetu

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.karigarsetu.ui.navigation.BottomNavBar
import com.example.karigarsetu.ui.navigation.KarigarSetuNavHost
import com.example.karigarsetu.ui.navigation.Screen
import com.example.karigarsetu.ui.navigation.artisanBottomItems

@Composable
fun KarigarSetuApp(
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in listOf(
                    Screen.FeedGridScreen.route,
                    Screen.MyWorkShopScreen.route,
                    Screen.AddPostScreen.route
                )
            ) {
                BottomNavBar(artisanBottomItems, navController)
            }
        }
    ) { innerPadding ->
        KarigarSetuNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}