package com.example.karigarsetu.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.karigarsetu.ui.feed.FeedGridScreen
import com.example.karigarsetu.ui.myworkshop.MyWorkshopScreen
import com.example.karigarsetu.ui.addpost.AddPostScreen

fun NavGraphBuilder.artisanNavGraph(navController: NavController) {
    navigation(
        route = Screen.ArtisanGraph.route,
        startDestination = Screen.FeedGridScreen.route
    ) {
        composable(route = Screen.FeedGridScreen.route) {
            FeedGridScreen()
        }

        composable(route = Screen.MyWorkShopScreen.route) {
            MyWorkshopScreen(navController)
        }
        composable(route = Screen.AddPostScreen.route) {
            AddPostScreen()
        }
    }
}

