package com.example.miniandroidapp.domain.repository

interface UserRepository {
    suspend fun getUser(): String?
    suspend fun isUserLogin(): Boolean
    suspend fun logoutUser()
    suspend fun loginUser(username: String)
}
