package com.compose.themovie.home.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class HomeEntity(
    val id: Int,
    val originalTitle: String,
    val poster: String?,
    val backdropPath: String,
    val voteAverage: String,
    val adult: Boolean
)