package com.example.karigarsetu.data.model

data class Product (
    val productId: String,
    val productName: String,
    val productImage: String,
    val artisanId: String,  // product owner id
    val artisanName: String,  // product owner named
    val call: Int

)
