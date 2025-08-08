package com.nutrisport.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.MFLErrorResponse
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.data.apiService.ApiService
import com.nutrisport.domain.repository.ManageProductRepository
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.storage.File
import dev.gitlive.firebase.storage.storage
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withTimeout
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class ManageProductRepoImpl(
    private val apiService: ApiService
) : ManageProductRepository, KtorResponseHandler() {
    override suspend fun createProduct(product: Product): Flow<NetworkResult<Product>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult<Product> {
                    apiService.createNewProduct(product)
                }
            )
        }.flowOn(Dispatchers.IO)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun uploadImageFile(file: File): String? {
        val storage = Firebase.storage.reference
        val imagePath = storage.child("image/${Uuid.random().toHexString()}")
        return try {
            withTimeout(timeMillis = 20000L) {
                imagePath.putFile(file)
                imagePath.getDownloadUrl()
            }
        } catch (e: Exception) {
            null
        }

    }

    override suspend fun deleteImageFile(
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val storagePath = extractFireBaseStoragePath(downloadUrl)
        try {
            if (storagePath != null) {
                Firebase.storage.reference(storagePath).delete()
                onSuccess()
            }else{
                onError("storage path is null")
            }
        }catch (e : Exception){
            onError("Error while delete the thumbnail $e")
        }
    }

    override suspend fun getSingleProduct(id : String): Flow<NetworkResult<Product>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult<Product> {
                    apiService.getSingleProduct(id)

                }
            )
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun updateProduct(product: Product): Flow<NetworkResult<Product>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(getApiResult <Product>{
                apiService.updateProduct(product)
            })
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun deleteProduct(id: String): Flow<NetworkResult<String>> {
        return flow {
            emit(NetworkResult.Loading)
            try {
                val response = apiService.deleteProduct(id)
                val responseBody = response.bodyAsText()

                if (response.status.isSuccess() && responseBody == "null") {
                    emit(NetworkResult.Success("Product deleted successfully"))
                } else {
                    emit(
                        NetworkResult.Error(
                            errorResponse = MFLErrorResponse(
                                title = "Delete failed: ${response.status.value} - $responseBody"
                            )
                        )
                    )
                }
            } catch (e: Exception) {
                emit(NetworkResult.Error(
                    errorResponse = MFLErrorResponse(
                        title = "Exception: ${e.message}"
                    )
                ))
            }
        }.flowOn(Dispatchers.IO)
    }

    private fun extractFireBaseStoragePath(downloadUrl: String): String? {
        val startIndex = downloadUrl.indexOf("/o/") + 3
        if (startIndex < 3) return null
        val endIndex = downloadUrl.indexOf("?", startIndex)
        val encodedPath = if (endIndex != 1) {
            downloadUrl.substring(startIndex, endIndex)
        } else {
            downloadUrl.substring(startIndex)

        }
        return decodeFirebasePath(encodedPath)
    }


    private fun decodeFirebasePath(encodePath: String): String {
        return encodePath.replace("%2F", "/")
            .replace("%20", " ")
    }
}