package com.example.miniandroidapp.ui.bookmark

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.miniandroidapp.databinding.FragmentBookmarkBinding
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.ui.home.OnItemClickCallback
import com.example.miniandroidapp.ui.home.PostAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class BookmarkFragment : Fragment() {

    private var _binding: FragmentBookmarkBinding? = null
    private val binding get() = _binding!!
    private val bookmarkAdapter: PostAdapter by lazy { PostAdapter() }
    private val viewModel: BookmarkViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookmarkBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupBookmarkList()
        setupObserver()
    }

    private fun setupBookmarkList() {
        binding.rvBookmark.apply {
            isNestedScrollingEnabled = false
            layoutManager = LinearLayoutManager(
                activity,
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = bookmarkAdapter
        }
        bookmarkAdapter.setOnItemClickCallback(object : OnItemClickCallback {
            override fun onFavoriteClicked(data: PostDomain) {
                val statusFavorite = !data.isFavorite
                viewModel.setFavoritePost(data, statusFavorite)
            }
        })
    }

    private fun setupObserver() {
        viewModel.bookmark.observe(viewLifecycleOwner) { posts ->
            bookmarkAdapter.submitList(posts)
            binding.vEmpty.root.visibility = if (posts.isNotEmpty()) View.GONE else View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}