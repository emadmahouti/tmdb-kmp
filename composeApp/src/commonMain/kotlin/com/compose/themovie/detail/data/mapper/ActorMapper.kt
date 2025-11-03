package com.compose.themovie.detail.data.mapper

import com.compose.themovie.core.util.imageBaseUrl
import com.compose.themovie.detail.data.model.ActorResponse
import com.compose.themovie.detail.data.model.CreditsResponse
import com.compose.themovie.detail.domain.model.ActorEntity
import com.compose.themovie.detail.domain.model.CreditsEntity


fun CreditsResponse.map(): CreditsEntity {
    return CreditsEntity(
        id = this.id,
        items = this.items.map {
            it.map()
        }
    )
}

fun ActorResponse.map(): ActorEntity {
    return ActorEntity(
        id = this.id,
        name = this.name,
        profile = imageBaseUrl + this.profile
    )
}