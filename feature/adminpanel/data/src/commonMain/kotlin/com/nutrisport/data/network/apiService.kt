package com.nutrisport.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.HttpResponse

class ApiService(
    private val httpClient: HttpClient
){
    suspend fun getTenProduct() : HttpResponse{
        val response = httpClient.get("products.json") {
            parameter("orderBy","\"createdAt\"")
            parameter("limitToLast", 10)
        }
        return response
    }
}