package com.example.miniandroidapp.data.source

import com.example.miniandroidapp.data.source.local.LocalDataSource
import com.example.miniandroidapp.data.source.remote.RemoteDataSource
import com.example.miniandroidapp.data.source.remote.network.ApiResponse
import com.example.miniandroidapp.data.source.remote.response.PostResponse
import com.example.miniandroidapp.domain.model.PostDomain
import com.example.miniandroidapp.domain.repository.PostRepository
import com.example.miniandroidapp.domain.utils.Resource
import com.example.miniandroidapp.utils.AppExecutors
import com.example.miniandroidapp.utils.PostMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PostRepositoryImpl(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource,
    private val appExecutors: AppExecutors,
) : PostRepository {

    override fun getPosts(): Flow<Resource<List<PostDomain>>> =
        object : NetworkBoundResource<List<PostDomain>, List<PostResponse>>() {

            override fun loadFromDB(): Flow<List<PostDomain>> {
                return localDataSource.getAllPost().map {
                    PostMapper.mapEntitiesToDomain(it)
                }
            }

            override fun shouldFetch(data: List<PostDomain>?) =
                data.isNullOrEmpty()

            override suspend fun createCall(): Flow<ApiResponse<List<PostResponse>>> {
                return remoteDataSource.getPosts()
            }

            override suspend fun saveCallResult(data: List<PostResponse>) {
                val postList = PostMapper.mapResponsesToEntities(data)
                localDataSource.insertPost(postList)
            }
        }.asFlow()

    override fun getFavoritePost(): Flow<List<PostDomain>> {
        return localDataSource.getFavoritePost().map {
            PostMapper.mapEntitiesToDomain(it)
        }
    }

    override fun setFavoritePost(
        post: PostDomain,
        state: Boolean
    ) {
        val movieEntity = PostMapper.mapDomainToEntity(post)
        appExecutors.diskIO().execute { localDataSource.setFavoritePost(movieEntity, state) }
    }
}