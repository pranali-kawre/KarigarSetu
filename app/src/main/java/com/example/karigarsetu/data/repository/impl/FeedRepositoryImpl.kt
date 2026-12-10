package com.example.karigarsetu.data.repository.impl

import javax.inject.Inject
import javax.inject.Singleton
import com.example.karigarsetu.data.repository.FeedRepository
import com.example.karigarsetu.data.model.Post
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

@Singleton
class FeedRepositoryImpl @Inject constructor(): FeedRepository {

    private val db = Firebase.firestore

    override suspend fun getFeed(limit: Int): Result<List<Post>> {
        return try {
            val snapshot = db.collection("posts")
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(limit.toLong()).get().await()
            val posts = snapshot.toObjects(Post::class.java)
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getOnePost(postId: String): Result<Post> {
        return try {
            val snapshot = db.collection("posts").document(postId).get().await()
            val post = snapshot.toObject(Post::class.java)
            if (post != null) {
                Result.success(post)
            } else {
                Result.failure(Exception("Post not found"))
            }
        } catch (e: Exception){
        Result.failure(e)
        }
    }

    override suspend fun getPostsByArtisan(artisanId: String): Result<List<Post>> {
        return try {
            val snapshot = db.collection("posts")
                .whereEqualTo("artisanId", artisanId)
                .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get().await()
            val posts = snapshot.toObjects(Post::class.java)
            Result.success(posts)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPostsByIds(postId: List<String>): Result<List<Post>>{
        TODO("Not yet implemented")
    }
}
