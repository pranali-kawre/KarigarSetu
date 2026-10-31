package com.example.karigarsetu.data.firebase

import android.app.Activity
import android.nfc.Tag
import android.util.Log
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton



@Singleton
class FirebasePhoneAuthManager @Inject constructor(private val auth: FirebaseAuth) {

    private var verificationId: String? = null

    fun sendOtp(
        activity: Activity,
        phone:String,
        onCodeSent: () -> Unit,
        onAutoVerified: (PhoneAuthCredential) -> Unit,
        onError: (String) -> Unit
    ) {
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phone)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(object : PhoneAuthProvider.OnVerificationStateChangedCallbacks()
        {
            override fun onVerificationCompleted(c: PhoneAuthCredential) = onAutoVerified(c)
            override fun onVerificationFailed(e: FirebaseException) = onError(e.message ?: "Verification failed")
            override fun onCodeSent(id: String, t: PhoneAuthProvider.ForceResendingToken){
                verificationId = id; onCodeSent()
            }
        }).build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    suspend fun verifyOtp(code: String): FirebaseUser {
        val id = verificationId ?: error("Request an OTP first")
        return signIn(PhoneAuthProvider.getCredential(id, code))
    }

    suspend fun signIn(credential: PhoneAuthCredential): FirebaseUser =
        auth.signInWithCredential(credential).await().user ?: error("Sign-in failed")


}