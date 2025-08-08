package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.repository.ManageProductRepository
import kotlinx.coroutines.flow.Flow

class UpdateProductUseCase(
    private val productRepository: ManageProductRepository
) {
    suspend operator fun invoke(product: Product) : Flow<NetworkResult<Product>>{
        return productRepository.updateProduct(product)
    }
}