package com.core_network.app.apiResponseHandle

sealed class NetworkResult<out T> {

    data class Success<out T>(val data: T) : NetworkResult<T>()

    object Loading : NetworkResult<Nothing>()

    data class Error(val errorResponse: MFLErrorResponse) : NetworkResult<Nothing>()

    object Empty : NetworkResult<Nothing> ()
}