package com.example.karigarsetu.ui.myworkshop

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karigarsetu.data.repository.AuthRepository
import com.example.karigarsetu.data.repository.FeedRepository
import com.example.karigarsetu.data.repository.ProductRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyWorkshopViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val feedRepository: FeedRepository,
    private val authRepository: AuthRepository

) : ViewModel() {
    private val _myWorkShopUiState = MutableStateFlow<MyWorkshopUiState>(MyWorkshopUiState.Loading)
    val myWorkShopUiState: StateFlow<MyWorkshopUiState> = _myWorkShopUiState.asStateFlow()

    init {
        loadMyWorkshops()
    }

    fun loadMyWorkshops() {
        viewModelScope.launch {
            _myWorkShopUiState.value = MyWorkshopUiState.Loading

            val currentUser = Firebase.auth.currentUser
            if (currentUser == null) {
                _myWorkShopUiState.value = MyWorkshopUiState.Error("Please login")
                return@launch
            }

            val uid = currentUser.uid
            val profileResult = authRepository.getProfileWithUid(uid)
            val profile = profileResult.getOrNull()

            if (profile == null) {
                _myWorkShopUiState.value = MyWorkshopUiState.Error("User not found")
                return@launch
            }
            Log.d("MyWorkshopTest", "Profile: $profile")

            val productsResult = productRepository.getProductsByArtisan(uid)
            val products = productsResult.getOrNull() ?: emptyList()
            Log.d("MyWorkshopTest", "Products: $products")

            val postsResult = feedRepository.getPostsByArtisan(uid)
            val posts = postsResult.getOrNull()?: emptyList()
            Log.d("MyWorkshopTest", "Posts: $posts.size")

            _myWorkShopUiState.value =
                MyWorkshopUiState.Success(profile = profile, products = products, posts = posts)
        }

    }
}
