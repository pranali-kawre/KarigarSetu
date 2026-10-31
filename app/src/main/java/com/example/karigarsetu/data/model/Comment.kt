package com.example.karigarsetu.data.model

import com.google.firebase.Timestamp

data class Comment(
    val commentOwnerId: Int,
    val commentOwnerName: String = "",
    val postUrl: String = "",
    val comment: String = "",
    val timestamp: Timestamp,
)
