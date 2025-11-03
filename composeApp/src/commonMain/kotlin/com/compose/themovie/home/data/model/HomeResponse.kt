package com.compose.themovie.home.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class HomeResponse(
    @SerialName("id")
    val id: Int,

    @SerialName("original_title")
    val originalTitle: String,

    @SerialName("poster_path")
    val poster: String?,

    @SerialName("backdrop_path")
    val backdropPath: String?,

    @SerialName("vote_average")
    val voteAverage: Float,

    @SerialName("adult")
    val adult: Boolean
)