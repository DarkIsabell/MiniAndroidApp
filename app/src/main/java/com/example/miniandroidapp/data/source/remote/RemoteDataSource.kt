package com.example.miniandroidapp.data.source.remote

import com.example.miniandroidapp.data.source.remote.network.ApiResponse
import com.example.miniandroidapp.data.source.remote.network.PostService
import com.example.miniandroidapp.data.source.remote.response.PostResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class RemoteDataSource(private val service: PostService) {
    fun getPosts(): Flow<ApiResponse<List<PostResponse>>> {
        return flow {
            try {
                val response = service.getPosts()
                if (response.isNotEmpty()) {
                    emit(ApiResponse.Success(response))
                } else {
                    emit(ApiResponse.Empty)
                }
            } catch (e: Exception) {
                emit(ApiResponse.Error(e.message.toString()))
            }
        }.flowOn(Dispatchers.IO)
    }
}