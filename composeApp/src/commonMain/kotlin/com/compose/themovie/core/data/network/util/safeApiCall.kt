package com.compose.themovie.core.data.network.util

import com.compose.themovie.core.data.network.model.BaseResponse
import com.compose.themovie.core.data.network.model.DataHolder
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <reified X> safeApiCall(crossinline call: suspend () -> HttpResponse): DataHolder<X> {
    val result = try {
        val response = call.invoke()
        if (response.status.value in 200 until 299) {
            val body = response.body<X>()
            body?.let {
                DataHolder.Success(body, null)
            } ?: run { DataHolder.Error("") }
        }
        else
            DataHolder.Error("")
    } catch (e: Exception) {
        println(e)
        if(e is CancellationException)
            throw e

        if (e is Exception) {
            DataHolder.Error("")
        } else {
            DataHolder.Error("")
        }
    }

    return result
}
