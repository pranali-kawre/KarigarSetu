package com.example.karigarsetu.data.model

import android.location.Address
import com.example.karigarsetu.ui.common.AvatarImage


//These are data holders

data class ArtisanProfile(
    val artisanId: String,
    val artisanName: String,
    val artisanContact: Int,
    val artisanAvatarImage: AvatarImage,
    val artisanAddress: Address
)