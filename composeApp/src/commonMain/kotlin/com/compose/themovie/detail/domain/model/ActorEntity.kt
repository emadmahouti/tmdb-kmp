package com.compose.themovie.detail.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


data class CreditsEntity(
    val id: Int,
    val items: List<ActorEntity>
)

data class ActorEntity(
    val id: Int,
    val name: String,
    val profile: String
)