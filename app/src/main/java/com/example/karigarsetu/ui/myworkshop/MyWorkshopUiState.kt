package com.example.karigarsetu.ui.myworkshop

import com.example.karigarsetu.data.model.Post
import com.example.karigarsetu.data.model.Product
import com.example.karigarsetu.data.model.UserProfile

sealed interface MyWorkshopUiState {
    data object Loading: MyWorkshopUiState
    data class Success(
        val posts: List<Post>,
        val profile: UserProfile,
        val products: List<Product>
    ) : MyWorkshopUiState
    data class Error(val message: String): MyWorkshopUiState
}


