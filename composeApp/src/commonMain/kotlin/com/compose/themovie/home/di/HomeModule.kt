package com.compose.themovie.home.di

import com.compose.themovie.home.data.network.repository.HomeRepository
import com.compose.themovie.home.domain.repository.HomeRepositoryImpl
import com.compose.themovie.home.domain.useCase.GetDiscoveryUseCase
import com.compose.themovie.home.domain.useCase.GetPopularUseCase
import com.compose.themovie.home.presentation.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val homeModule = module {
    factory<HomeRepository> { HomeRepositoryImpl(get()) }
    factory { GetDiscoveryUseCase(get<HomeRepository>()::getDiscovery) }
    factory { GetPopularUseCase(get<HomeRepository>()::getPopular) }
    viewModel { HomeViewModel(get(), get()) }
}