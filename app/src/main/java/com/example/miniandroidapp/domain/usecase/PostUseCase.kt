package com.example.miniandroidapp.domain.usecase

import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PostUseCase {
    fun getAllPost(): Flow<Resource<List<PostDomain>>>
    fun getFavoritePost(): Flow<List<PostDomain>>
    fun setFavoritePost(post: PostDomain, state: Boolean)
}