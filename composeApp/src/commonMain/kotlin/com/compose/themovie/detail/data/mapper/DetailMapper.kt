package com.compose.themovie.detail.data.mapper

import com.compose.themovie.core.util.format
import com.compose.themovie.detail.data.model.MovieDetailResponse
import com.compose.themovie.detail.domain.model.DetailEntity
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.DateTimeFormat

fun MovieDetailResponse.detailMapper(): List<DetailEntity> {

    val year = LocalDate.parse(this.releaseDate).year
    val countries = this.countries
        .take(2)
        .joinToString { it.name }
    val languages = this.languages
        .take(2)
        .joinToString { it.name }

    return listOf<DetailEntity>(
        DetailEntity(name = "IMDB", value = voteAverage.format().toString()),
        DetailEntity(name = "Language", value = languages),
        DetailEntity(name = "Date", value = year.toString()),
//        DetailEntity(name = "Country", value = countries),
    )
}