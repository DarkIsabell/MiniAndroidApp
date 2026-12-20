package com.example.miniandroidapp.utils

import com.example.miniandroidapp.data.source.local.entity.PostEntity
import com.example.miniandroidapp.data.source.remote.response.PostResponse
import com.example.miniandroidapp.domain.model.PostDomain

object PostMapper {
    fun mapResponsesToEntities(input: List<PostResponse>): List<PostEntity> {
        val postList = ArrayList<PostEntity>()
        input.forEach {
            val post = PostEntity(
                id = it.id ?:0,
                title = it.title.orEmpty(),
                desc = it.body.orEmpty(),
                image = getImageUrl(it.id.toString()),
                isFavorite = false
            )
            postList.add(post)
        }
        return postList
    }
    fun mapEntitiesToDomain(input: List<PostEntity>): List<PostDomain> = input.map {
        PostDomain(
            id = it.id,
            title = it.title,
            desc = it.desc,
            image = it.image,
            isFavorite = it.isFavorite,
        )
    }

    fun mapDomainToEntity(input: PostDomain) = PostEntity(
        id = input.id,
        title = input.title,
        desc = input.desc,
        image = input.image,
        isFavorite = input.isFavorite
    )
}