package com.example.karigarsetu.data.model

import com.google.firebase.Timestamp

data class Comment(
    val commentId: String = "",
    val commentOwnerId: String = "",
    val commentOwnerName: String = "",
    val mediaUrl: String = "",
    val text: String = "",
    val timestamp: Timestamp = Timestamp.now(),
)
