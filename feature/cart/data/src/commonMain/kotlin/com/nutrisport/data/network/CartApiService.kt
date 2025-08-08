package com.nutrisport.data.network

import com.shared.app.domain.model.Customer
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse

class CartApiService(
    private val httpClient: HttpClient
) {
    suspend fun deleteItem(customer: Customer) : HttpResponse{
        val response = httpClient.patch("customer/${customer.id}.json"){
            setBody(customer)
        }
        return response
    }

    suspend fun updateCartItemQuantity(customer: Customer): HttpResponse{
        val response = httpClient.patch("customer/${customer.id}.json"){
            setBody(customer)
        }
        return response
    }
}