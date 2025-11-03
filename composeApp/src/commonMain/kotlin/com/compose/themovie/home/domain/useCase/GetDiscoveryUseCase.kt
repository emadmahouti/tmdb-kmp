package com.compose.themovie.home.domain.useCase

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.core.domain.model.ItemContainer
import com.compose.themovie.home.domain.model.HomeEntity


fun interface GetDiscoveryUseCase: suspend (Int) -> DataHolder<ItemContainer<HomeEntity>>