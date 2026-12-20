package com.example.miniandroidapp.ui.bookmark

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.usecase.PostUseCase

class BookmarkViewModel(private val postUseCase: PostUseCase) : ViewModel() {
    val bookmark = postUseCase.getFavoritePost().asLiveData()

    fun setFavoritePost(newPost: PostDomain, newStatus: Boolean) {
        postUseCase.setFavoritePost(newPost, newStatus)
    }
}
