package com.nutrisport.data.network

import com.nutrisport.app.shared.Constants.PAYPAL_CLIENT_ID
import com.nutrisport.app.shared.Constants.PAYPAL_SECRET_ID
import com.shared.app.domain.model.Customer
import com.shared.app.domain.model.Order
import io.ktor.client.HttpClient
import io.ktor.client.request.header
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.util.encodeBase64
import io.ktor.utils.io.charsets.Charsets
import io.ktor.utils.io.core.toByteArray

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

    suspend fun createOrderItem(order : Order) : HttpResponse{
        val response = httpClient.patch("orders/${order.id}.json"){
            setBody(order)
        }
        return  response
    }

    suspend fun getPaypalAccessToken() : HttpResponse{
        val authKey = "$PAYPAL_CLIENT_ID:$PAYPAL_SECRET_ID"
            .toByteArray(Charsets.UTF_8)
            .encodeBase64()

        val response = httpClient.post("https://api-m.sandbox.paypal.com/v1/oauth2/token") {
            header(HttpHeaders.Authorization, "Basic $authKey")
            header(HttpHeaders.ContentType, ContentType.Application.FormUrlEncoded.toString())
            setBody("grant_type=client_credentials") // raw string body, no extra encoding
        }
        return response
    }
}