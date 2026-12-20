package com.example.miniandroidapp.domain.usecase

interface UserUseCase {
    suspend fun getUser(): String?
    suspend fun isUserLogin(): Boolean
    suspend fun logoutUser()
    suspend fun loginUser(username: String)
}
