package com.compose.themovie.detail.domain.repository

import com.compose.themovie.core.data.network.model.BaseResponse
import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.core.data.network.service.KtorService
import com.compose.themovie.core.data.network.util.mapIfSuccess
import com.compose.themovie.core.data.network.util.safeApiCall
import com.compose.themovie.detail.data.mapper.map
import com.compose.themovie.detail.data.model.CreditsResponse
import com.compose.themovie.detail.data.model.MovieDetailResponse
import com.compose.themovie.detail.data.model.MovieImageResponse
import com.compose.themovie.detail.data.repository.MovieDetailRepository
import com.compose.themovie.detail.domain.model.CreditsEntity
import com.compose.themovie.detail.domain.model.MovieDetailEntity
import com.compose.themovie.detail.domain.model.MovieImageEntity
import io.ktor.client.request.get

class MovieDetailRepositoryImpl(private val ktorService: KtorService) : MovieDetailRepository {
    override suspend fun getMovie(id: Int): DataHolder<MovieDetailEntity> {
        return safeApiCall<MovieDetailResponse> {
            ktorService.client {
                get("movie/${id}")
            }
        }.mapIfSuccess { response -> response.map() }
    }

    override suspend fun getImages(id: Int): DataHolder<MovieImageEntity> {
        return safeApiCall<MovieImageResponse> {
            ktorService.client {
                get("movie/${id}/images")
            }
        }.mapIfSuccess { response -> response.map() }    }

    override suspend fun getActors(id: Int): DataHolder<CreditsEntity> {
        return safeApiCall<CreditsResponse> {
            ktorService.client {
                get("movie/${id}/credits")
            }
        }.mapIfSuccess { response ->
            response.map()
        }
    }
}