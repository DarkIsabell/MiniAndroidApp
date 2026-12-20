package com.example.miniandroidapp.ui.logout

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.miniandroidapp.databinding.FragmentLogoutBinding
import com.example.miniandroidapp.ui.login.LoginActivity
import com.example.miniandroidapp.ui.user.UserViewModel
import com.example.miniandroidapp.utils.IdleTimerHelper
import org.koin.androidx.viewmodel.ext.android.viewModel

class LogoutFragment : Fragment() {

    private var _binding: FragmentLogoutBinding? = null
    private val binding get() = _binding!!

    private val userViewModel: UserViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLogoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListener()
    }

    private fun setupListener() {
        binding.btnLogout.setOnClickListener {
            userViewModel.logoutUser {
                moveToLoginActivity()
            }
        }
    }

    private fun moveToLoginActivity() {
        IdleTimerHelper.stopSession()
        startActivity(Intent(activity, LoginActivity::class.java))
        requireActivity().finish()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
