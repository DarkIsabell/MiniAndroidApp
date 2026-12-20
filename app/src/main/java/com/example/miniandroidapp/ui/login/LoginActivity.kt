package com.example.miniandroidapp.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.miniandroidapp.R
import com.example.miniandroidapp.databinding.ActivityLoginBinding
import com.example.miniandroidapp.ui.MainActivity
import com.example.miniandroidapp.ui.user.UserViewModel
import com.example.miniandroidapp.utils.IdleTimerHelper
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val userViewModel: UserViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupSession()
        setupListener()
    }

    private fun setupSession() {
        userViewModel.checkLoginStatus()
        lifecycleScope.launch {
            userViewModel.isLoggedIn.collectLatest { isLogin ->
                if (isLogin == true) {
                    moveToHomeActivity()
                }
            }
        }
    }

    private fun setupListener() {
        binding.btnLogin.setOnClickListener {
            if (validationLogin()) saveSession()
        }
    }

    private fun validationLogin(): Boolean = with(binding) {
        val username = edUsername.text.toString()
        val pass = edPassword.text.toString()
        when {
            username.isEmpty() || username.isBlank() -> {
                showToast(getString(R.string.field_username_must_not_empty))
                return false
            }

            pass.isEmpty() || pass.isBlank() -> {
                showToast(getString(R.string.field_password_must_not_empty))
                return false
            }
        }
        return true
    }

    private fun saveSession() {
        userViewModel.loginUser(binding.edUsername.text.toString()) {
            moveToHomeActivity()
        }
    }

    private fun moveToHomeActivity() {
        IdleTimerHelper.startSession()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
