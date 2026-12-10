package com.example.karigarsetu.ui.navigation

sealed class Screen(val route: String){
    data object RoleSelectionScreen: Screen("role_selection_screen")
    data object LoginScreen: Screen("login_screen")
    data object SignUpScreen: Screen("sign_up_screen")
    data object MyWorkShopScreen: Screen("my_work_shop_screen")
    data object ArtisanProfileScreen: Screen("artisan_profile_screen/{artisanId}"){
        fun createRoute(artisanId: String) = "artisan_profile_screen/$artisanId"
    }
    data object BuyerProfileScreen: Screen("buyer_profile_screen")
    data object FeedGridScreen: Screen("feed_grid_screen")
    data object AddPostScreen: Screen("add_post_screen")
    data object ProductDetailScreen: Screen("product_detail_screen/{productId{"){
        fun createRoute(productId: String) = "product_detail_screen/$productId"
    }
    data object ArtisanGraph: Screen("artisan_graph")
    data object BuyerGraph: Screen("buyer_graph")
    data object MarketplaceScreen: Screen("marketplace_screen")
    data object CraftStoriesScreen: Screen("craft_stories_screen")
}
