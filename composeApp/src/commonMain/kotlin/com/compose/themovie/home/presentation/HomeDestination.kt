package com.compose.themovie.home.presentation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.compose.themovie.home.presentation.ui.HomeScreen
import com.compose.themovie.home.presentation.util.HomeCallbacks
import kotlinx.serialization.Serializable

fun NavGraphBuilder.homeDestination(callback: HomeCallbacks.() -> Unit) {
    composable<HomeDestination> {
        HomeScreen(callback = HomeCallbacks().apply(callback) )
    }
}

@Serializable
object HomeDestination