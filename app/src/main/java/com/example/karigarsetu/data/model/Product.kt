package com.example.karigarsetu.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Product (

    @set:DocumentId
    var productId: String,

    val productName: String,
    val description: String,
    val price: Double,
    val category: String,
    val deliveryAvailable: Boolean,
    val timestamp: Timestamp = Timestamp.now(),
    val mediaUrl: String,
    val artisanId: String,  // product owner id
    val artisanName: String,  // product owner named
    val call: Int

)
