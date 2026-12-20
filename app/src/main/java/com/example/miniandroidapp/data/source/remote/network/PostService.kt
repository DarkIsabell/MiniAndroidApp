package com.example.miniandroidapp.data.source.remote.network

import com.example.miniandroidapp.data.source.remote.response.PostResponse
import retrofit2.http.GET

interface PostService {
    @GET("posts")
    suspend fun getPosts(): List<PostResponse>
}