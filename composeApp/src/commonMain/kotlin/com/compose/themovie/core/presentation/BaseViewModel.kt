package com.compose.themovie.core.presentation

import androidx.lifecycle.ViewModel
import com.compose.themovie.core.data.network.model.DataHolder
import com.compose.themovie.core.data.network.util.doOnError
import com.compose.themovie.core.data.network.util.doOnSuccess
import com.compose.themovie.core.domain.model.ItemContainer
import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.core.presentation.util.Paginator
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

open class BaseViewModel : ViewModel() {
    inline fun <T> postValue(
        crossinline block: suspend () -> DataHolder<T>,
        crossinline submitBlock: suspend (T) -> Unit
    ) = handleRequest<T>(block) { value ->
        submitBlock.invoke(value)
    }

    inline fun <T> postValues(
        crossinline block: suspend () -> DataHolder<List<T>>,
        flow: MutableSharedFlow<List<T>>,
    ) = handleRequest(block) { value ->

        if (value.isEmpty()) {
            send(UIState.NoData)
        }

        flow.emit(value)
    }

    inline fun <T> postValues(
        crossinline block: suspend () -> DataHolder<ItemContainer<T>>,
        flow: MutableStateFlow<List<T>>,
        paging: Paginator<ItemContainer<*>>? = null
    ) = handleRequest(block) { value ->
        paging?.nextKey(value)

        if (value.results.isEmpty()) {
            send(UIState.NoData)
        }

        flow.update {
            it + value.results
        }
    }

    inline fun <T> postValue(
        crossinline block: suspend () -> DataHolder<T>,
        flow: MutableSharedFlow<T>
    ): Flow<UIState> {
        return handleRequest(block) { value ->
            flow.emit(value)
        }
    }


    inline fun <T> handleRequest(
        crossinline data: suspend () -> DataHolder<T>,
        crossinline block: suspend ProducerScope<UIState>.(value: T) -> Unit
    ) = channelFlow {

        val job = launch {
            delay(500)
            send(UIState.Fetching(true))
        }

        val result = data.invoke()


        result.doOnSuccess { value ->
            job.cancel()
            send(UIState.Fetching(false))
            block.invoke(this, value)
        }

        result.doOnError { message ->
            job.cancel()
            send(UIState.Failure(message))
        }
    }
}