package com.compose.themovie.home.presentation.intent

import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.home.domain.model.HomeEntity

data class HomeData (
    val uiState: UIState = UIState.Fetching(false),
    val listState: UIState = UIState.Fetching(false),
    val discovery: List<HomeEntity> = emptyList(),
    val popular: List<HomeEntity> = emptyList()
)