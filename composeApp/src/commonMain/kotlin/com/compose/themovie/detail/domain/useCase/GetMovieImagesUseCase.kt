package com.compose.themovie.detail.domain.useCase

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.detail.domain.model.MovieImageEntity

fun interface GetMovieImagesUseCase : suspend (Int) -> DataHolder<MovieImageEntity>