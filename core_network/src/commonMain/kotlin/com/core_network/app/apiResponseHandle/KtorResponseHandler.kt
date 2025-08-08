package com.core_network.app.apiResponseHandle

import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import io.ktor.util.reflect.typeInfo
import io.ktor.utils.io.errors.IOException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

abstract class KtorResponseHandler {
    suspend inline fun <reified T : Any> getApiResult(
        crossinline apiCall: suspend () -> HttpResponse
    ): NetworkResult<T> {
        return try {
            val response = apiCall()
            if (response.status.isSuccess()) {
                val body = response.body(typeInfo<T>()) as T
                NetworkResult.Success(body)
            } else {
                NetworkResult.Error(getFailureResponse(response))
            }
        } catch (e: Exception) {
            NetworkResult.Error(handleException(e))
        }
    }


    suspend fun getFailureResponse(response: HttpResponse): MFLErrorResponse {
        return try {
            val errorBody = response.bodyAsText()
            Json.decodeFromString<MFLErrorResponse>(errorBody)
        } catch (e: SerializationException) {
            MFLErrorResponse(errorMessage = Constant.INVALID_JSON)
        } catch (e: Exception) {
            MFLErrorResponse(errorMessage = Constant.SOMETHING_WENT_WRONG)
        }
    }

    /**
     * ClientRequestException thrown for 4XX Http response,
     * ServerResponseException thrown for 5XX Http response,
     * RedirectResponseException thrown for 3XX Http response,
     * IOException covers general network error,
     * SerializationException cover Json parsing error
     * */
    fun handleException(e: Exception): MFLErrorResponse {
        return MFLErrorResponse().apply {
            errorMessage = when (e) {
                is ClientRequestException -> Constant.CLIENT_ERROR
                is ServerResponseException -> Constant.SERVER_ERROR
                is RedirectResponseException -> Constant.SERVER_ERROR
                is IOException -> Constant.NO_INTERNET_ERROR
                is SerializationException -> Constant.INVALID_JSON
                else -> Constant.SOMETHING_WENT_WRONG
            }
        }
    }
}


