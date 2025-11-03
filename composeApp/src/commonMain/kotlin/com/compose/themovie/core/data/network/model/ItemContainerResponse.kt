package com.compose.themovie.core.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemContainerResponse<T>(
    @SerialName("results")
    val results: List<T>,

    @SerialName("page")
    val page: Int,

    @SerialName("total_pages")
    val totalPage: Int,

    @SerialName("total_results")
    val totalResults: Int
)