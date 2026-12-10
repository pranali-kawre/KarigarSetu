package com.example.karigarsetu.data.repository.impl

import com.example.karigarsetu.data.model.Product
import javax.inject.Inject
import javax.inject.Singleton
import com.example.karigarsetu.data.repository.ProductRepository
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

@Singleton
class ProductRepositoryImpl @Inject constructor() : ProductRepository {
    private val db = Firebase.firestore

    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            val snapshot = db.collection("products").get().await()
            val products = snapshot.toObjects(Product::class.java)
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductById(productId: String): Result<Product> {
        return try {
            val snapshot = db.collection("products").document(productId).get().await()
            val product = snapshot.toObject(Product::class.java)
            if (product != null) {
                Result.success(product)
            } else {
                Result.failure(Exception("Product not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProductsByArtisan(artisanId: String): Result<List<Product>> {
        return try {
            val snapshot =
                db.collection("products").whereEqualTo("artisanId", artisanId).get().await()
            val products = snapshot.toObjects(Product::class.java)
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

