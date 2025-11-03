package com.compose.themovie.core.presentation.util

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest

suspend fun <T> Flow<T>.catchStateIn(flow: MutableStateFlow<T>) {
    this.collectLatest {
        flow.emit(it)
    }
}

suspend fun <T> Flow<T>.catchStateNoting() {
    this.collect {}
}

suspend fun <T> Flow<T>.catchStateIn(flow: MutableStateFlow<T>, tryEmit: (T) -> Boolean) {
    this.collectLatest {
        if (tryEmit(it))
            flow.emit(it)
    }
}