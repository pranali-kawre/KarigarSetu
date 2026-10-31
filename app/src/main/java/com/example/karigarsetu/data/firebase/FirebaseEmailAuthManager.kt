package com.example.karigarsetu.data.firebase

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject
import kotlinx.coroutines.tasks.await

class FirebaseEmailAuthManager @Inject constructor (
     private val auth : FirebaseAuth
){
        val currentUser : FirebaseUser?
            get() = auth.currentUser

    suspend fun signUpWithEmail(email: String, password: String): Result<FirebaseUser?> {
       return try {
           val authResult= auth.createUserWithEmailAndPassword(email, password).await()
           Result.success(authResult.user)

        } catch (e: Exception) {
           Result.failure(e)
        }

    }

    suspend fun loginWithEmail(
        email: String,
        password: String
    ):Result<FirebaseUser>{
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user ?:throw Exception("User not found")
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout(){
        auth.signOut()

    }
}