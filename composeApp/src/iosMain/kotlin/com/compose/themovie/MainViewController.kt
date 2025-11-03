package com.compose.themovie

import androidx.compose.ui.window.ComposeUIViewController
import com.compose.themovie.core.di.setupKoin

fun MainViewController() = ComposeUIViewController(configure = {
    setupKoin(null)
}) { App() }