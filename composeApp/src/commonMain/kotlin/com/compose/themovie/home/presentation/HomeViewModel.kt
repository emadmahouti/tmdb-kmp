package com.compose.themovie.home.presentation

import androidx.lifecycle.viewModelScope
import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.core.presentation.BaseViewModel
import com.compose.themovie.core.presentation.util.catchStateIn
import com.compose.themovie.home.domain.model.HomeEntity
import com.compose.themovie.home.domain.useCase.GetDiscoveryUseCase
import com.compose.themovie.home.domain.useCase.GetPopularUseCase
import com.compose.themovie.home.presentation.intent.HomeData
import com.compose.themovie.home.presentation.util.HomePaginator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getDiscoveryUseCase: GetDiscoveryUseCase,
    private val getPopularUseCase: GetPopularUseCase
) : BaseViewModel() {
    val paginator = HomePaginator(1 ,this::getDiscovery)

    private val _homeUiStateFlow: MutableStateFlow<UIState> = MutableStateFlow(UIState.Fetching(false))
    private val _homeListUiStateFlow: MutableStateFlow<UIState> = MutableStateFlow(UIState.Fetching(false))
    private val _discoveryFlow = MutableStateFlow<List<HomeEntity>>(emptyList())
    private val _popularFlow = MutableStateFlow<List<HomeEntity>>(emptyList())

    private val _state = MutableStateFlow(HomeData())
    val state = combine(
        _state,
        _discoveryFlow,
        _popularFlow,
        _homeUiStateFlow,
        _homeListUiStateFlow
    ) { state, discovery, popular, uiState, listState ->
        state.copy(
            uiState = uiState,
            discovery = discovery,
            popular = popular,
            listState = listState
        )
    }
        .onStart {
            paginator.load()
            getPopular()
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, HomeData())

    private fun getPopular() {
        viewModelScope.launch {
            postValues({ getPopularUseCase.invoke() }, _popularFlow, null).catchStateIn(_homeUiStateFlow)
        }
    }

    private fun getDiscovery(page: Int) {
        viewModelScope.launch {
            postValues({ getDiscoveryUseCase.invoke(page) }, _discoveryFlow, paginator)
                .catchStateIn(if(page > 1) _homeListUiStateFlow else _homeUiStateFlow)
        }
    }
}