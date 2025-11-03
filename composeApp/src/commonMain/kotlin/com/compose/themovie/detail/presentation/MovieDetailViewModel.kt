package com.compose.themovie.detail.presentation

import androidx.lifecycle.viewModelScope
import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.core.presentation.BaseViewModel
import com.compose.themovie.core.presentation.util.catchStateIn
import com.compose.themovie.core.presentation.util.catchStateNoting
import com.compose.themovie.detail.domain.model.ActorEntity
import com.compose.themovie.detail.domain.model.CreditsEntity
import com.compose.themovie.detail.domain.model.MovieDetailEntity
import com.compose.themovie.detail.domain.model.MovieImageEntity
import com.compose.themovie.detail.domain.useCase.GetActorsUseCase
import com.compose.themovie.detail.domain.useCase.GetMovieDetailUseCase
import com.compose.themovie.detail.domain.useCase.GetMovieImagesUseCase
import com.compose.themovie.detail.presentation.intent.MovieDetailState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope

class MovieDetailViewModel(
    private val id: Int,
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val getMovieImagesUseCase: GetMovieImagesUseCase,
    private val getActorsUseCase: GetActorsUseCase
) : BaseViewModel() {

    private val _movieDetailUiState: MutableStateFlow<UIState> =
        MutableStateFlow(UIState.Fetching(true))
    private val _movieDetailFlow =
        MutableStateFlow(MovieDetailEntity("", "", "", "", emptyList(), emptyList()))
    private val _movieImageFlow = MutableStateFlow(MovieImageEntity(backdrops = emptyList()))
    private val _movieActorsFlow = MutableStateFlow<List<ActorEntity>>(emptyList())
    private val _state = MutableStateFlow(MovieDetailState())

    val state: SharedFlow<MovieDetailState> =
        combine(
            _state,
            _movieDetailFlow,
            _movieImageFlow,
            _movieActorsFlow,
            _movieDetailUiState,
        ) { state, movieDetail, movieImage, actors, uiState ->
            state.copy(
                movieDetail = movieDetail,
                movieImage = movieImage,
                actors = actors,
                uiState = uiState
            )
        }.onStart {
            getData(id)
        }
            .shareIn(viewModelScope, SharingStarted.Lazily, replay = 1)


    private fun getData(id: Int) {
        viewModelScope.launch {
            supervisorScope {
                launch {
                    postValue({ getMovieDetailUseCase.invoke(id) }, _movieDetailFlow).catchStateIn(
                        _movieDetailUiState
                    )
                }
                launch {
                    postValue(
                        { getMovieImagesUseCase.invoke(id) },
                        _movieImageFlow
                    ).catchStateNoting()
                }
                launch {
                    postValue({ getActorsUseCase.invoke(id) }, { _movieActorsFlow.emit(it.items) }).catchStateNoting()
                }
            }
        }
    }
}