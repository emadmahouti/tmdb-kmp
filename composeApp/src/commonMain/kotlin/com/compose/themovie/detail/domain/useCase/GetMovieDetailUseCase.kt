package com.compose.themovie.detail.domain.useCase

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.detail.domain.model.MovieDetailEntity

fun interface GetMovieDetailUseCase: suspend (Int) -> DataHolder<MovieDetailEntity>