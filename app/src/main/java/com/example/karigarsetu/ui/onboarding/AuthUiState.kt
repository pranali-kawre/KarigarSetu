package com.example.karigarsetu.ui.onboarding
import android.os.Message
import com.example.karigarsetu.data.model.UserRole

data class RoleSelectionState (
    val userRole: UserRole? = null,
    val artisanLabel: String = "Artisan",
    val buyerLabel: String = "Buyer",
    val guestLabel: String = "GUEST",
    val success: Boolean = false,
    val error: Boolean = false,
    val loading: Boolean = false
)
sealed interface LoginState {
    data object Idle: LoginState
    data object Loading: LoginState
    data class Success(val userRole: UserRole): LoginState
    data class Error(val message: String) : LoginState

}
//sealed interface SignUpState {
//    data object Idle: SignUpState
//    data object Loading: SignUpState
//    data class Success(val userRole: UserRole): SignUpState
//    data class Error(val message: String) : SignUpState
