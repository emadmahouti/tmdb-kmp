package com.compose.themovie.core.domain.model

sealed class UIState {
    data class Failure(val message: String?): UIState()
    data class Fetching(val isLoading: Boolean): UIState()
    data object NoData: UIState()
}