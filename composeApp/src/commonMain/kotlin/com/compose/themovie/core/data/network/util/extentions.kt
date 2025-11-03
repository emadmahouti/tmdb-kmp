package com.compose.themovie.core.data.network.util

import com.compose.themovie.core.data.network.model.DataHolder

suspend inline fun <T> DataHolder<T>.doOnSuccess(crossinline block: suspend (value: T) -> Unit): DataHolder<T> {
    if (this is DataHolder.Success<T>)
        block.invoke(this.data)

    return this
}

suspend inline fun DataHolder<*>.doOnError(crossinline block: suspend (value: String?) -> Unit): DataHolder<*> {
    if (this is DataHolder.Error)
        block.invoke(this.message)

    return this
}

suspend inline fun<T, R> DataHolder<T>.mapIfSuccess(
    crossinline block: suspend  (T) -> R
): DataHolder<R> {
    if(this is DataHolder.Success<T>)
       return  DataHolder.Success(data = block.invoke(this.data), message = this.message)

    return DataHolder.Error(message = this.message)
}