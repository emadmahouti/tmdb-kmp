package com.compose.themovie.detail.domain.useCase

import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.detail.domain.model.CreditsEntity


fun interface GetActorsUseCase: suspend (Int) -> DataHolder<CreditsEntity>