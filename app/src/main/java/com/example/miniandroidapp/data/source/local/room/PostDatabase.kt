package com.example.miniandroidapp.data.source.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.miniandroidapp.data.source.local.entity.PostEntity

@Database(entities = [PostEntity::class], version = 1, exportSchema = false)
abstract class PostDatabase : RoomDatabase() {

    abstract fun postDao(): PostDao
}