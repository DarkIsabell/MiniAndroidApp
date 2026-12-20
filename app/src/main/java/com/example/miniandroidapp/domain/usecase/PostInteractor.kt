package com.example.miniandroidapp.domain.usecase

import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.repository.PostRepository
import com.example.miniandroidapp.domain.utils.Resource
import kotlinx.coroutines.flow.Flow

class PostInteractor(private val postRepo: PostRepository) : PostUseCase {
    override fun getAllPost(): Flow<Resource<List<PostDomain>>> = postRepo.getPosts()

    override fun getFavoritePost(): Flow<List<PostDomain>> = postRepo.getFavoritePost()

    override fun setFavoritePost(
        post: PostDomain,
        state: Boolean
    ) {
        postRepo.setFavoritePost(post, state)
    }
}