package com.nutriSport2.data.apiService

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse

class ApiService(
    val httpClient: HttpClient
) {
    suspend fun getCustomerDetails(id : String) : HttpResponse{
        val customer = httpClient.get("customer/${id}.json")
        return customer
    }
}