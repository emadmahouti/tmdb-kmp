package com.compose.themovie.detail.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.toRoute
import com.compose.themovie.detail.presentation.ui.MovieDetailScreen
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

fun NavGraphBuilder.movieDetailDestination() {
    composable<MovieDetailDestination>(
        deepLinks = listOf(navDeepLink<MovieDetailDestination>(
            basePath = "TheMovie://movie/detail"
        ))
    ) {
        val router = it.toRoute<MovieDetailDestination>()
        MovieDetailScreen(router.id)
    }
}

@Serializable
data class MovieDetailDestination(
    @SerialName("movieId")
    val id: Int
)