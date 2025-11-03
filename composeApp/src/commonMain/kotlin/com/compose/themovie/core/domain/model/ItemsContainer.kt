package com.compose.themovie.core.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class ItemContainer<T>(
    val results: List<T>,
    val page: Int,
    val totalPage: Int,
    val totalResults: Int
)