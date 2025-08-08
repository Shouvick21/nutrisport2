package com.nutrisport.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.storage.File
import kotlinx.coroutines.flow.Flow

interface ManageProductRepository {

    suspend fun createProduct(product: Product): Flow<NetworkResult<Product>>
    suspend fun uploadImageFile(file: File): String?

    suspend fun deleteImageFile(
        downloadUrl: String, onSuccess: () -> Unit,
        onError: (String) -> Unit
    )

    suspend fun getSingleProduct(id : String) : Flow<NetworkResult<Product>>
    suspend fun updateProduct(product: Product) : Flow<NetworkResult<Product>>
    suspend fun deleteProduct(id : String) : Flow<NetworkResult<String>>
}