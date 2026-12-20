package com.example.miniandroidapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.usecase.PostUseCase

class HomeViewModel(private val postUseCase: PostUseCase) : ViewModel() {
    val posts = postUseCase.getAllPost().asLiveData()

    fun setFavoritePost(newPost: PostDomain, newStatus: Boolean) {
        postUseCase.setFavoritePost(newPost, newStatus)
    }
}