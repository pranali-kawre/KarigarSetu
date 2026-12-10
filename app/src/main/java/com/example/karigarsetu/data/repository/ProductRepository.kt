package com.example.karigarsetu.data.repository

import com.example.karigarsetu.data.model.Product

interface ProductRepository {

    suspend fun getProducts(): Result<List<Product>>
    suspend fun getProductsByArtisan(artisanId: String): Result<List<Product>>
    suspend fun getProductById(
        productId: String
    ): Result<Product>
//    suspend fun addProduct(
//        product: Product
//    ): Result<Product>
//    suspend fun updateProduct(
//        product: Product
//    ): Result<Product>
//    suspend fun deleteProduct(
//        productId: String
//    ): Result<Unit>
}