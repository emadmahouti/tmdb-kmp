package com.compose.themovie.core.di

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

fun setupKoin (koinApplication: (KoinApplication.() -> Unit)? = null) {
    startKoin {
        koinApplication?.invoke(this)
        modules(shareModule)
    }
}