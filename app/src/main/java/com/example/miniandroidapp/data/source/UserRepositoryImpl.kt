package com.example.miniandroidapp.data.source

import com.example.miniandroidapp.domain.repository.UserRepository
import com.example.miniandroidapp.session.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepositoryImpl(private val sessionManager: SessionManager) : UserRepository {
    override suspend fun getUser(): String? = withContext(Dispatchers.IO) {
        sessionManager.getFromPreference(SessionManager.KEY_USERNAME)
    }

    override suspend fun isUserLogin(): Boolean = withContext(Dispatchers.IO) {
        sessionManager.isLogin
    }

    override suspend fun logoutUser() = withContext(Dispatchers.IO) {
        sessionManager.logout()
    }

    override suspend fun loginUser(username: String) {
        withContext(Dispatchers.IO) {
            sessionManager.createLoginSession()
            sessionManager.saveToPreference(SessionManager.KEY_USERNAME, username)
        }
    }
}
