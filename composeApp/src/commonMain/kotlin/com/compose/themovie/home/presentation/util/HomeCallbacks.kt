package com.compose.themovie.home.presentation.util

class HomeCallbacks {
    var movieItemClicked: (Int) -> Unit = {}
        private set

    fun onMovieItemClicked(block: (Int) -> Unit ) {
        movieItemClicked = {
            block.invoke(it)
        }
    }
}