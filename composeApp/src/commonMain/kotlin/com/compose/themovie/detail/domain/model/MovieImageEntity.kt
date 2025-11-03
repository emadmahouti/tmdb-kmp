package com.compose.themovie.detail.domain.model

data class MovieImageEntity(
    val backdrops: List<BackdropEntity>
)

data class BackdropEntity(
    val path: String
)