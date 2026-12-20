package com.example.miniandroidapp.data.source.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.example.miniandroidapp.data.source.local.entity.PostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
    @Query("SELECT * FROM post")
    fun getAllPost(): Flow<List<PostEntity>>

    @Query("SELECT * FROM post where isFavorite = 1")
    fun getFavoritePost(): Flow<List<PostEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: List<PostEntity>)

    @Upsert
    fun updateFavoritePost(post: PostEntity)
}