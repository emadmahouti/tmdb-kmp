package com.compose.themovie.detail.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieImageResponse(
    @SerialName("backdrops")
    val backdrops: List<BackdropResponse>
)

@Serializable
data class BackdropResponse(
    @SerialName("file_path")
    val path: String
)