package com.compose.themovie.core.data.network.service

//import com.compose.themovie.Config
import com.compose.themovie.Config
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.headers
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class KtorService(
    private val engine: HttpClientEngine,
    private val header: HeaderProvider
) {
    private val _client =
        HttpClient(engine = this.engine) {

            install(ContentNegotiation) {
                json(json = Json {
                    explicitNulls = true
                    ignoreUnknownKeys = true
                    isLenient = true
                    coerceInputValues = true
                })
            }

            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println(message)
                    }
                }
                level = LogLevel.ALL
            }

            defaultRequest {
                contentType(ContentType.Application.Json)
                headers { this.appendAll(header()) }
                url {
                    protocol = URLProtocol.HTTPS
                    host = "api.themoviedb.org"
                    encodedPath = "/3/"
                }
            }
        }


    suspend fun client(block: suspend HttpClient.() -> HttpResponse): HttpResponse {
        return block.invoke(this._client)
    }
}