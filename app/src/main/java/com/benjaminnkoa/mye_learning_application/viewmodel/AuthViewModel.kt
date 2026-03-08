package com.benjaminnkoa.mye_learning_application.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.benjaminnkoa.mye_learning_application.data.AuthRepository
import com.benjaminnkoa.mye_learning_application.model.Result
import com.benjaminnkoa.mye_learning_application.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<Result<User>?>(null)
    val authState: StateFlow<Result<User>?> = _authState

    val isLoggedIn get() = authRepository.currentUser != null

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = Result.Loading
            _authState.value = authRepository.login(email, password)
        }
    }

    fun register(email: String, password: String, name: String) {
        viewModelScope.launch {
            _authState.value = Result.Loading
            _authState.value = authRepository.register(email, password, name)
        }
    }

    fun logout() {
        authRepository.logout()
        _authState.value = null
    }

    fun getCurrentUser() {
        viewModelScope.launch {
            _authState.value = authRepository.getCurrentUserData()
        }
    }
}
