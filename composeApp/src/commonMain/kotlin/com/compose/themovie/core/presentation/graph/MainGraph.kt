package com.compose.themovie.core.presentation.graph

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavUri
import androidx.navigation.compose.composable
import androidx.navigation.createGraph
import com.compose.themovie.detail.presentation.movieDetailDestination
import com.compose.themovie.home.presentation.HomeDestination
import com.compose.themovie.home.presentation.homeDestination


@Composable
fun mainGraph(navController: NavController): NavGraph {
    return remember {
        navController.createGraph(startDestination = HomeDestination) {

            this.homeDestination {
                onMovieItemClicked { id ->
                    val deepLink = "TheMovie://movie/detail/${id}"
                    navController.navigate(NavUri(deepLink))
                }
            }
            this.movieDetailDestination()
        }
    }
}