package com.compose.themovie.home.domain.repository

import com.compose.themovie.core.data.network.mapper.map
import com.compose.themovie.core.data.network.model.BaseResponse
import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.core.data.network.model.ItemContainerResponse
import com.compose.themovie.core.data.network.service.KtorService
import com.compose.themovie.core.data.network.util.mapIfSuccess
import com.compose.themovie.core.data.network.util.safeApiCall
import com.compose.themovie.core.domain.model.ItemContainer
import com.compose.themovie.home.data.mapper.map
import com.compose.themovie.home.data.model.HomeResponse
import com.compose.themovie.home.data.network.repository.HomeRepository
import com.compose.themovie.home.domain.model.HomeEntity
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.url

class HomeRepositoryImpl(
    private val ktorService: KtorService
): HomeRepository {


    override suspend fun getDiscovery(page: Int): DataHolder<ItemContainer<HomeEntity>> {
        return safeApiCall<ItemContainerResponse<HomeResponse>> {
            ktorService.client {
                get("discover/movie") {
                    parameter("page", page)
                    parameter("sort_by", "popularity.desc")
                }
            }
        }.mapIfSuccess { response ->
           response.map { it.map() }
        }
    }

    override suspend fun getPopular(): DataHolder<ItemContainer<HomeEntity>> {
        return safeApiCall<ItemContainerResponse<HomeResponse>> {
            ktorService.client {
                get("movie/popular")
            }
        }.mapIfSuccess { response ->
            response.map { it.map() }
        }
    }
}