package com.example.karigarsetu.ui.onboarding


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.karigarsetu.data.model.UserRole
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.karigarsetu.data.repository.AuthRepository

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    private val _roleSelectionState = MutableStateFlow(RoleSelectionState())
    val roleSelectionState: StateFlow<RoleSelectionState> = _roleSelectionState.asStateFlow()

    fun login(email: String, password: String) {

        if(email.isBlank() || password.isBlank()){
            _loginState.value = LoginState.Error("Email and password cannot be empty")
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _loginState.value = LoginState.Error("Invalid email format")
            return
        }
//        if (password.length < 6) {
//            _loginState.value = LoginState.Error("Password must be at least 6 characters long")
//            return
//        }



        viewModelScope.launch {
            _loginState.value = LoginState.Loading

            val result = authRepository.loginWithEmail(email, password)

            result.fold(
                onSuccess = { profile ->
                    val role = profile.role
                    if (role == null) {
                        _loginState.value = LoginState.Error("Account have no role assigned")
                    } else {
                        _loginState.value = LoginState.Success(role)
                    }
                },
                onFailure = { exception ->
                    _loginState.value = LoginState.Error(exception.message ?: "Login failed")
                }

            )
        }
    }

//    class EmailViewModel : ViewModel() {
//        var email by mutableStateOf("")
//            private set
//
//        val emailHasErrors by derivedStateOf {
//            if (email.isNotEmpty()) {
//                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
//            } else {
//                false
//            }
//        }
//
//        fun updateEmail(input: String) {
//            email = input
//
//        }
//
//    }

    fun selectRole(role: UserRole) {
        _roleSelectionState.value = _roleSelectionState.value.copy(userRole = role)

    }

    fun resetLoginState() {
        _loginState.value = LoginState.Idle
    }


}
