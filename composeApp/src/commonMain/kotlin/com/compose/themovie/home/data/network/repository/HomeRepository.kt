package com.compose.themovie.home.data.network.repository

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.core.domain.model.ItemContainer
import com.compose.themovie.home.data.model.HomeResponse
import com.compose.themovie.home.domain.model.HomeEntity

interface HomeRepository {
    suspend fun getDiscovery(page: Int): DataHolder<ItemContainer<HomeEntity>>
    suspend fun getPopular(): DataHolder<ItemContainer<HomeEntity>>
}