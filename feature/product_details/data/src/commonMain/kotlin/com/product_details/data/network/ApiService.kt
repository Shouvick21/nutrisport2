package com.product_details.data.network

import com.shared.app.domain.model.Customer
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse

 class ApiService(
    private val httpClient: HttpClient
) {
    suspend fun addToCart(customer: Customer) : HttpResponse{
        val response = httpClient.patch("customer/${customer.id}.json") {
            setBody(customer)
        }
        return response
    }

}