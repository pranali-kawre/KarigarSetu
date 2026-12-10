package com.example.karigarsetu.data.repository.impl
//Sign Up function for those who are new user
//login function those who are already registered
//take userId from result
//take All details for userId
//Return the result as success or error
import com.example.karigarsetu.data.model.UserProfile
import com.example.karigarsetu.data.model.UserRole
import com.example.karigarsetu.data.repository.AuthRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {
    private val auth = Firebase.auth

    //private val storage: FirebaseStorage.getInstance()
    private val db = Firebase.firestore

    override suspend fun loginWithEmail(
        email: String, password: String,
    ): Result<UserProfile> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("User not found")

            getProfileWithUid(user.uid)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUserProfile(
         userId: String, displayName: String
    )
            : Result<UserProfile> {
        TODO("Not yet implemented")
    }


    override suspend fun signUp(
        email: String, password: String, displayName: String, role: UserRole
    ): Result<UserProfile> {
        TODO("Not yet implemented")
    }

    override fun observeLoginState(): Flow<UserProfile?> {
        TODO("Not yet implemented")

    }

    override suspend fun getProfileWithUid(userId: String): Result<UserProfile> {
        return try {
            val snapshot = db.collection("users").document(userId).get().await()
            val user = snapshot.toObject(UserProfile::class.java)
            if (user != null) {
                Result.success(user)
            } else {
                Result.failure(Exception("User not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            auth.signOut()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}