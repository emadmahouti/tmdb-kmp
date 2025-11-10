package com.compose.themovie.home.data.mapper

import com.compose.themovie.Config
import com.compose.themovie.core.util.format
import com.compose.themovie.home.data.model.HomeResponse
import com.compose.themovie.home.domain.model.HomeEntity

fun HomeResponse.map(): HomeEntity {
    return HomeEntity(
        id = this.id,
        originalTitle = this.originalTitle,
        poster = this.poster,
        backdropPath = (Config.basemImageUrl + this.backdropPath),
        voteAverage = this.voteAverage.format(),
        adult = this.adult
    )
}