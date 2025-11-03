package com.compose.themovie.detail.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CreditsResponse(
    @SerialName("id")
    val id: Int,

    @SerialName("cast")
    val items: List<ActorResponse>
)

@Serializable
data class ActorResponse(
    @SerialName("id")
    val id: Int,

    @SerialName("name")
    val name: String,

    @SerialName("profile_path")
    val profile: String
)