package com.example.karigarsetu.data.model

import com.google.firebase.Timestamp

data class OrderInquiry (
    val artisanId: String,
    val buyerId: String,
    val userId: String,
    val message: String,
    val call: Int,
    val timestamp: Timestamp,
    val postUrl: String = ""

    )