package com.example.karigarsetu.data.repository

import com.example.karigarsetu.data.model.Post


interface FeedRepository {
    suspend fun getFeed(
        limit: Int
    ): Result<List<Post>>

    suspend fun getOnePost(postId: String): Result<Post>

    suspend fun getPostsByArtisan(
        artisanId: String
    ): Result<List<Post>>

    suspend fun getPostsByIds(
        postId: List<String>
    ): Result<List<Post>>

//suspend fun uploadPost(Post: String):Result<Post>

}