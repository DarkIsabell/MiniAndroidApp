package com.example.miniandroidapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.miniandroidapp.R
import com.example.miniandroidapp.databinding.FragmentHomeBinding
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.utils.Resource
import com.example.miniandroidapp.ui.user.UserViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModel()
    private val userViewModel: UserViewModel by viewModel()
    private val postAdapter: PostAdapter by lazy { PostAdapter() }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSession()
        setupPostList()
        setupObserver()
    }

    private fun setupSession() {
        userViewModel.getUser()
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                userViewModel.username.collectLatest { username ->
                    binding.tvProfile.text = getString(
                        R.string.welcome_user,
                        username
                    )
                }
            }
        }
    }


    private fun setupPostList() {
        binding.rvDashboard.apply {
            isNestedScrollingEnabled = false
            layoutManager = LinearLayoutManager(
                activity,
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = postAdapter
        }
        postAdapter.setOnItemClickCallback(object : OnItemClickCallback {
            override fun onFavoriteClicked(data: PostDomain) {
                val statusFavorite = !data.isFavorite
                viewModel.setFavoritePost(data, statusFavorite)
            }
        })
    }

    private fun setupObserver() {
        viewModel.posts.observe(viewLifecycleOwner) { posts ->
            if (posts != null) {
                when (posts) {
                    is Resource.Loading -> binding.pbMovie.visibility = View.VISIBLE
                    is Resource.Success -> {
                        binding.pbMovie.visibility = View.GONE
                        val data = posts.data ?: emptyList()
                        if (data.isNotEmpty()) postAdapter.submitList(data)
                    }

                    is Resource.Error -> {
                        binding.pbMovie.visibility = View.GONE
                        binding.viewError.root.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
