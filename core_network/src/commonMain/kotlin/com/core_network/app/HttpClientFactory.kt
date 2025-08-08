package com.core_network.app

import com.logging.app.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {
    fun create(engine: HttpClientEngine) : HttpClient {
        return HttpClient(engine){
            install(ContentNegotiation){
                json(
                    json = Json{
                        ignoreUnknownKeys = true
                    }
                )
            }
            install(DefaultRequest){
                url {
                    host = "nutrisport-466407-default-rtdb.asia-southeast1.firebasedatabase.app"
                    protocol = URLProtocol.HTTPS
                    contentType(ContentType.Application.Json)
                    accept(ContentType.Application.Json)
                }
            }
            install(HttpTimeout){
                socketTimeoutMillis = 20_000L
                requestTimeoutMillis = 20_000L
            }
            install(Logging){
                logger = object : Logger{
                    override fun log(message: String) {
                        Log.d("ApiCall", message)
                    }
                }
                level = LogLevel.ALL
            }
        }
    }
}