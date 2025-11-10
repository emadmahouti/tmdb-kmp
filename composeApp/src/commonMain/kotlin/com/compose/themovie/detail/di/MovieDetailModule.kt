package com.compose.themovie.detail.di

import com.compose.themovie.detail.data.repository.MovieDetailRepository
import com.compose.themovie.detail.domain.repository.MovieDetailRepositoryImpl
import com.compose.themovie.detail.domain.useCase.GetActorsUseCase
import com.compose.themovie.detail.domain.useCase.GetMovieDetailUseCase
import com.compose.themovie.detail.domain.useCase.GetMovieImagesUseCase
import com.compose.themovie.detail.presentation.MovieDetailViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val movieDetailModule = module {
    factory<MovieDetailRepository> { MovieDetailRepositoryImpl(get()) }
    factory { GetMovieDetailUseCase(get<MovieDetailRepository>()::getMovie) }
    factory { GetMovieImagesUseCase(get<MovieDetailRepository>()::getImages) }
    factory { GetActorsUseCase(get<MovieDetailRepository>()::getActors) }
    viewModel {param -> MovieDetailViewModel(param.get(), get(),get(), get()) }
}