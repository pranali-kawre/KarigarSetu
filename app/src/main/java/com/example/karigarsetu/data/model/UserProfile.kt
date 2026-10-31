package com.example.karigarsetu.data.model

import com.example.karigarsetu.ui.common.AvatarImage

data class UserProfile (
    val role: UserRole?=null,
    val userId: String = "",
    val buyerId: String = "",
    val userName: String = "",
    val avatarImage: AvatarImage = AvatarImage(),
    val displayName: String = "",
    val call: String = "",
    val location: String = ""
)
