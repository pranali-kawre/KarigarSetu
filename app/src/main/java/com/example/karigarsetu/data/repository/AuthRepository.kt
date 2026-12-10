package com.example.karigarsetu.data.repository


import com.example.karigarsetu.data.model.UserProfile
import com.example.karigarsetu.data.model.UserRole
import kotlinx.coroutines.flow.Flow

//AuthRepository: signs in, tells whether someone is
//logged in, and creates users/{uid}
//(plus artisanProfiles/{uid} for artisans) on first login.



interface AuthRepository{
    suspend fun signUp(
        email: String, password: String,
        displayName: String,
        role: UserRole
    ): Result<UserProfile>

    suspend fun loginWithEmail(email: String, password: String): Result<UserProfile>

    suspend fun updateUserProfile(
        userId: String,
        displayName: String
    ): Result<UserProfile>

    suspend fun logout(): Result<Unit>

    fun observeLoginState(): Flow<UserProfile?>

    suspend fun getProfileWithUid(
        userId: String
    ): Result<UserProfile>

    }
