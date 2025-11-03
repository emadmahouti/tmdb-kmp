package com.compose.themovie.detail.presentation.intent

import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.detail.domain.model.ActorEntity
import com.compose.themovie.detail.domain.model.MovieDetailEntity
import com.compose.themovie.detail.domain.model.MovieImageEntity

data class MovieDetailState(
    val movieDetail: MovieDetailEntity = MovieDetailEntity("", "",  "","", emptyList(), emptyList()),
    val movieImage: MovieImageEntity = MovieImageEntity(backdrops = emptyList()),
    val actors: List<ActorEntity> = emptyList<ActorEntity>(),
    val uiState: UIState = UIState.Fetching(false)
)