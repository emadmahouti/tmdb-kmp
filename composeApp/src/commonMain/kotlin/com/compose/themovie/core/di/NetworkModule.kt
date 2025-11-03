package com.compose.themovie.core.di

import com.compose.themovie.core.data.network.service.HeaderProvider
import com.compose.themovie.core.data.network.service.KtorService
import io.ktor.client.engine.HttpClientEngine
import org.koin.dsl.module

val networkModule = module {
    single { HeaderProvider() }

    single {KtorService(
        engine = get(),
        header = get()
    )}
}