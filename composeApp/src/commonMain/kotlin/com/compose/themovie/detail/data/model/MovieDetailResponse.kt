package com.compose.themovie.detail.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDetailResponse(
    @SerialName("backdrop_path")
    val poster: String,

    @SerialName("original_title")
    val title: String,

    @SerialName("release_date")
    val releaseDate: String,

    @SerialName("overview")
    val overview: String,

    @SerialName("vote_average")
    val voteAverage: Float,

    @SerialName("genres")
    val genres: List<GenreResponse>,

    @SerialName("spoken_languages")
    val languages: List<LanguageResponse>,

    @SerialName("production_countries")
    val countries: List<CountryResponse>
)

@Serializable
data class CountryResponse (
    @SerialName("iso_3166_1")
    val name: String
)
@Serializable
data class LanguageResponse(
    @SerialName("english_name")
    val name: String
)

@Serializable
data class GenreResponse(
    @SerialName("name")
    val name: String
)