package com.example.miniandroidapp.ui.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.miniandroidapp.domain.usecase.UserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(private val userUseCase: UserUseCase) : ViewModel() {

    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _isLoggedIn = MutableStateFlow<Boolean?>(null)
    val isLoggedIn: StateFlow<Boolean?> = _isLoggedIn.asStateFlow()

    fun getUser() {
        viewModelScope.launch {
            _username.value = userUseCase.getUser().orEmpty()
        }
    }

    fun checkLoginStatus() {
        viewModelScope.launch {
            _isLoggedIn.value = userUseCase.isUserLogin()
        }
    }

    fun loginUser(username: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            userUseCase.loginUser(username)
            onComplete()
        }
    }

    fun logoutUser(onComplete: () -> Unit) {
        viewModelScope.launch {
            userUseCase.logoutUser()
            onComplete()
        }
    }
}
