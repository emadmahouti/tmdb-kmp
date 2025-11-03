package com.compose.themovie.detail.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class MovieDetailEntity(
    val poster: String,
    val title: String,
    val overview: String,
    val voteAverage: String,
    val genres: List<GenreEntity>,
    val details: List<DetailEntity>
)

data class DetailEntity(
    val name: String,
    val value: String
)
data class GenreEntity(
    val name: String
)