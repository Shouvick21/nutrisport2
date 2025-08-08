package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.repository.ManageProductRepository
import kotlinx.coroutines.flow.Flow

class DeleteProductUseCase(
    private val manageProductRepository: ManageProductRepository
) {
    suspend operator fun invoke(id : String) : Flow<NetworkResult<String>>{
        return manageProductRepository.deleteProduct(id)

    }
}