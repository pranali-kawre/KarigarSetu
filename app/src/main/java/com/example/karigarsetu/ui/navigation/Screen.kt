package com.example.karigarsetu.ui.navigation

sealed class Screen(val route: String){
    data object RoleSelectionScreen: Screen("role_selection_screen")
    data object LoginScreen: Screen("login_screen")
    data object SignUpScreen: Screen("sign_up_screen")
    data object MyWorkShopScreen: Screen("my_work_shop_screen")
    data object ArtisanProfileScreen: Screen("artisan_profile_screen")
    data object BuyerProfileScreen: Screen("buyer_profile_screen")

}