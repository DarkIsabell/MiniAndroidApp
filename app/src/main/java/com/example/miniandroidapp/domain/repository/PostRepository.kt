package com.example.miniandroidapp.domain.repository

import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    fun getPosts(): Flow<Resource<List<PostDomain>>>
    fun getFavoritePost(): Flow<List<PostDomain>>
    fun setFavoritePost(post: PostDomain, state: Boolean)
}