package com.compose.themovie.core.presentation.util

interface Paginator<in Item> {

    fun load()
    fun nextKey(item: Item)
    fun invalidate()
}