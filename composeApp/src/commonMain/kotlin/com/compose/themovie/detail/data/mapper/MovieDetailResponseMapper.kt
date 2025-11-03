package com.compose.themovie.detail.data.mapper

import com.compose.themovie.core.util.format
import com.compose.themovie.core.util.imageBaseUrl
import com.compose.themovie.detail.data.model.MovieDetailResponse
import com.compose.themovie.detail.domain.model.GenreEntity
import com.compose.themovie.detail.domain.model.MovieDetailEntity

fun MovieDetailResponse.map(): MovieDetailEntity {
    return MovieDetailEntity(
        poster = imageBaseUrl +  this.poster,
        title = this.title,
        overview =this.overview,
        voteAverage = this.voteAverage.format(),
        genres = this.genres.map { GenreEntity(name = it.name) },
        details = this.detailMapper()
    )
}