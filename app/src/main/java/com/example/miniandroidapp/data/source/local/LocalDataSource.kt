package com.example.miniandroidapp.data.source.local

import com.example.miniandroidapp.data.source.local.entity.PostEntity
import com.example.miniandroidapp.data.source.local.room.PostDao
import kotlinx.coroutines.flow.Flow

class LocalDataSource(private val postDao: PostDao) {
    fun getAllPost(): Flow<List<PostEntity>> = postDao.getAllPost()

    fun getFavoritePost(): Flow<List<PostEntity>> = postDao.getFavoritePost()

    suspend fun insertPost(postList: List<PostEntity>) =
        postDao.insertPost(postList)

    fun setFavoritePost(post: PostEntity, newState: Boolean) {
        post.isFavorite = newState
        postDao.updateFavoritePost(post)
    }
}