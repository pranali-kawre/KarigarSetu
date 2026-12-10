package com.example.karigarsetu.data.model


import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Post (
    @set: DocumentId
    var postId: String = "",
    val artisanId: String = "",  //post owner id
    val mediaUrl: String = "",
    val caption: String = "",
    val likeCount: Int = 0,
    val commentCount: Int = 0,
    val location: String = "",
    val timestamp: Timestamp = Timestamp.now(),
    val artisanName: String = "",  //post owner name
    val artisanAvatarUrl: String = ""  // post owner photo url
)
