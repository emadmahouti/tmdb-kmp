package com.compose.themovie.core.data.network.mapper

import com.compose.themovie.core.data.network.model.ItemContainerResponse
import com.compose.themovie.core.domain.model.ItemContainer

fun<T, R> ItemContainerResponse<T>.map(block: (T) -> R): ItemContainer<R> {
    return ItemContainer(
        results = this.results.map { block(it) },
        page = this.page,
        totalPage = this.totalPage,
        totalResults = this.totalResults
    )
}