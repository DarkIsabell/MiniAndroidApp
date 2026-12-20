package com.example.miniandroidapp

import com.example.miniandroidapp.data.source.local.LocalDataSource
import com.example.miniandroidapp.data.source.local.entity.PostEntity
import com.example.miniandroidapp.data.source.local.room.PostDao
import com.example.miniandroidapp.data.source.remote.RemoteDataSource
import com.example.miniandroidapp.data.source.remote.network.ApiResponse
import com.example.miniandroidapp.data.source.remote.network.PostService
import com.example.miniandroidapp.data.source.remote.response.PostResponse
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.*

@ExperimentalCoroutinesApi
class PostDataSourceTest {

    private lateinit var postService: PostService
    private lateinit var remoteDataSource: RemoteDataSource
    private lateinit var postDao: PostDao
    private lateinit var localDataSource: LocalDataSource

    @Before
    fun setUp() {
        postService = mock(PostService::class.java)
        remoteDataSource = RemoteDataSource(postService)

        postDao = mock(PostDao::class.java)
        localDataSource = LocalDataSource(postDao)
    }

    @Test
    fun `test fetch data success`() = runTest {
        val dummyList = listOf(PostResponse(id = 1, title = "Title", body = "Body"))
        `when`(postService.getPosts()).thenReturn(dummyList)

        val response = remoteDataSource.getPosts().first()

        assertTrue(response is ApiResponse.Success)
        assertEquals(1, (response as ApiResponse.Success).data.size)
        assertEquals("Title", response.data[0].title)
    }

    @Test
    fun `test fetch data get error 500`() = runTest {
        `when`(postService.getPosts()).thenThrow(RuntimeException("HTTP 500 Internal Server Error"))

        val response = remoteDataSource.getPosts().first()

        assertTrue(response is ApiResponse.Error)
        assertEquals("HTTP 500 Internal Server Error", (response as ApiResponse.Error).errorMessage)
    }

    @Test
    fun `test save to local room insert post`() = runTest {
        val dummyEntities = listOf(PostEntity(id = 1, title = "Title", desc = "Desc", image = "", isFavorite = false))

        localDataSource.insertPost(dummyEntities)
        verify(postDao).insertPost(dummyEntities)
    }

    @Test
    fun `test local update favorite post`() = runTest {
        val dummyEntity = PostEntity(id = 1, title = "Title", desc = "Desc", image = "", isFavorite = false)

        localDataSource.setFavoritePost(dummyEntity, true)
        verify(postDao).updateFavoritePost(dummyEntity)
        assertTrue(dummyEntity.isFavorite)
    }
}
