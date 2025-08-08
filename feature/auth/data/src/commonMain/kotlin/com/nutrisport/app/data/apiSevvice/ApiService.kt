package com.nutrisport.app.data.apiSevvice

import com.logging.app.Log
import com.shared.app.domain.model.Customer
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse

class ApiService(
    private val httpClient: HttpClient
) {
    suspend fun createUser(
        user: Customer,
    ) : HttpResponse{
        Log.d("tag", "apiService L17 executed")
        val response = httpClient.put("customer/${user.id}.json") {
            setBody(user)
        }
        return response
    }
}