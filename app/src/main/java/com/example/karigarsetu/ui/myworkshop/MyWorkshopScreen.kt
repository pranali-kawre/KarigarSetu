package com.example.karigarsetu.ui.myworkshop

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.karigarsetu.ui.onboarding.AuthViewModel
import androidx.compose.material3.Text

@Composable
    fun MyWorkshopScreen(
        navController: NavController,
        viewModel: AuthViewModel = hiltViewModel()
    ){
        Text("My Workshop Screen")
    }
