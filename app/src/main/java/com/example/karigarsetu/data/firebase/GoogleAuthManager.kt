package com.example.karigarsetu.data.firebase


import android.util.Log
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.example.karigarsetu.R
import javax.inject.Inject
import android.content.ContentValues.TAG
import dagger.hilt.android.qualifiers.ApplicationContext
import androidx.credentials.CustomCredential


class GoogleAuthManager @Inject constructor(
    @ApplicationContext
    private val auth: FirebaseAuth,
    val firebaseAuthWithGoogle: (String) -> Int,
    baseContext: Any,
    getString: Any.(Any?) -> String
){
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(true)
        .setServerClientId(baseContext.getString(R.string.default_web_client_id))
        .build()

    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()
    suspend fun SignInWithGoogle(credential: Any) {
        if (credential is CustomCredential && credential.type == "953249333995-2a6vq6kqv0r7la8i36qjcoclles84lhk.apps.googleusercontent.com"){
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
            firebaseAuthWithGoogle(googleIdTokenCredential.idToken)
        } else {
            Log.e(TAG, "Credential is not of type Google ID!")
        }
    }

    suspend fun signOut() {
        auth.signOut()

    }
}