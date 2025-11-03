package com.compose.themovie

import android.app.Application
import com.compose.themovie.core.di.setupKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.component.KoinComponent

class MyApplication: Application(), KoinComponent {
    override fun onCreate() {
        super.onCreate()
        setupKoin {
            androidContext(this@MyApplication)
        }
    }
}