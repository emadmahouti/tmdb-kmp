package com.compose.themovie.core.data.network.service

import com.compose.themovie.core.util.Config
import io.ktor.util.StringValues

class HeaderProvider {
    private val tokenKey = "Authorization"

    operator fun invoke() = run {
        StringValues.build {
            append(tokenKey, "Bearer ${Config.accessToken}")
        }
    }
}