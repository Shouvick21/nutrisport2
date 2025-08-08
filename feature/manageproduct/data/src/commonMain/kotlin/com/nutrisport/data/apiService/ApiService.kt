package com.nutrisport.data.apiService

import com.nutrisport.app.shared.domain.Product
import dev.gitlive.firebase.storage.File
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse

class ApiService(
    private val httpClient: HttpClient
) {
    suspend fun createNewProduct(product: Product)  : HttpResponse{
        val response = httpClient.patch("products/${product.id}.json") {
            setBody(product)
        }
        return response
    }

    suspend fun getSingleProduct(id : String) : HttpResponse{
        val response = httpClient.get("products/${id}.json")
        return response
    }

    suspend fun updateProduct(product: Product) : HttpResponse{
        val response = httpClient.patch("products/${product.id}.json"){
            setBody(product)
        }
        return response
    }

    suspend fun deleteProduct(id : String) : HttpResponse{
        val response = httpClient.delete("products/${id}.json")
        return response
    }
}