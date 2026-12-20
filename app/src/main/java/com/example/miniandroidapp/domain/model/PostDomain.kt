package com.example.miniandroidapp.domain.model

data class PostDomain(
    val id: Int,
    val title: String,
    val desc: String,
    val image: String,
    val isFavorite: Boolean
)
