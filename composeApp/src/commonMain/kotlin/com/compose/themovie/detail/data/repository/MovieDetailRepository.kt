package com.compose.themovie.detail.data.repository

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.detail.data.model.CreditsResponse
import com.compose.themovie.detail.data.model.MovieImageResponse
import com.compose.themovie.detail.domain.model.CreditsEntity
import com.compose.themovie.detail.domain.model.MovieDetailEntity
import com.compose.themovie.detail.domain.model.MovieImageEntity

interface MovieDetailRepository {
    suspend fun getMovie(id: Int): DataHolder<MovieDetailEntity>
    suspend fun getImages(id: Int): DataHolder<MovieImageEntity>

    suspend fun getActors(id: Int): DataHolder<CreditsEntity>
}