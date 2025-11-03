package com.compose.themovie.detail.data.mapper

import com.compose.themovie.core.util.imageBaseUrl
import com.compose.themovie.detail.data.model.MovieDetailResponse
import com.compose.themovie.detail.data.model.MovieImageResponse
import com.compose.themovie.detail.domain.model.BackdropEntity
import com.compose.themovie.detail.domain.model.MovieImageEntity

fun MovieImageResponse.map(): MovieImageEntity {
    return MovieImageEntity(
        backdrops = this.backdrops.map {
            BackdropEntity(path = imageBaseUrl + it.path)
        }
    )
}