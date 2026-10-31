package com.example.karigarsetu.data.firebase

import com.example.karigarsetu.util.Constants
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FcmTokenManager @Inject constructor(private val db: FirebaseFirestore) {
    suspend fun saveTokenFor(uid: String) {
        val token = FirebaseMessaging.getInstance().token.await()
        db.collection(Constants.USERS).document(uid).update("fcmToken", token).await()
    }
}