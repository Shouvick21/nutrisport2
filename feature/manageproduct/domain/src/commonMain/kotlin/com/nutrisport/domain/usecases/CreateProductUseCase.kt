package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.repository.ManageProductRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

class CreateProductUseCase(
    private val manageProductRepository: ManageProductRepository
) {
    suspend operator fun invoke(product: Product) : Flow<NetworkResult<Product>>{
        return manageProductRepository.createProduct(product)
    }
}