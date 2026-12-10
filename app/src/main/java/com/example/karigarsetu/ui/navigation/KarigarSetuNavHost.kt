package com.example.karigarsetu.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.karigarsetu.ui.onboarding.AuthViewModel
import com.example.karigarsetu.ui.onboarding.LoginScreen
import com.example.karigarsetu.ui.onboarding.RoleSelectionScreen
import com.example.karigarsetu.ui.feed.FeedGridScreen

@Composable
fun KarigarSetuNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
){
    NavHost(
        modifier = Modifier,
        navController = navController,
        startDestination = Screen.RoleSelectionScreen.route
    ){
        composable(route = Screen.RoleSelectionScreen.route){
            RoleSelectionScreen(
                onRoleChoosen = {
                    navController.navigate(Screen.LoginScreen.route)
                }
            )
        }
        composable(route = Screen.LoginScreen.route){ backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Screen.RoleSelectionScreen.route)
            }
            val viewModel: AuthViewModel = hiltViewModel(parentEntry)

            LoginScreen(
                viewModel = viewModel,

                onLoginSuccess = {
                    navController.navigate(Screen.ArtisanGraph.route) {
                        popUpTo(Screen.LoginScreen.route) {
                            inclusive = true
                        }
                    }
                },
                onGuestContinue = {
                    navController.navigate(Screen.ArtisanGraph.route)
                }
            )
        }
//        composable(route = Screen.SignUpScreen.route){
//            SignUpScreen(navController)
//        }

        artisanNavGraph(navController)
        buyerNavGraph(navController)


    }

}
