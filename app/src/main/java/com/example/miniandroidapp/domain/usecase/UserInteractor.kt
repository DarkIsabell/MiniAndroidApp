package com.example.miniandroidapp.domain.usecase

import com.example.miniandroidapp.domain.repository.UserRepository

class UserInteractor(private val userRepository: UserRepository) : UserUseCase {
    override suspend fun getUser(): String? = userRepository.getUser()
    override suspend fun isUserLogin(): Boolean = userRepository.isUserLogin()
    override suspend fun logoutUser() = userRepository.logoutUser()
    override suspend fun loginUser(username: String) = userRepository.loginUser(username)
}
