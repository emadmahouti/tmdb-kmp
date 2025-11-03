package com.compose.themovie.core.di


import com.compose.themovie.detail.di.movieDetailModule
import com.compose.themovie.home.di.homeModule
import org.koin.dsl.module

val shareModule = module {
    includes(platformModule)
    includes(networkModule)
    includes(homeModule)
    includes(movieDetailModule)
}