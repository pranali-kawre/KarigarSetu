package com.example.karigarsetu.data.model

import android.location.Location
import com.example.karigarsetu.ui.common.AvatarImage
import com.google.firebase.Timestamp

data class Post (
    val artisanId: String,  //post owner id
    val postUrl: String,
    val caption: String,
    val location: Location,
    val timestamp: Timestamp,
    val artisanName: String,  //post owner name
    val artisanAvatarImage: AvatarImage  // post owner photo url
)
