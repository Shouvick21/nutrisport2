package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.repository.AdminPanelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetTenProductUseCase(
    private val adminPanelRepository: AdminPanelRepository
) {
    suspend operator fun invoke(): Flow<NetworkResult<List<Product>>> {
        return adminPanelRepository.getLastTenProducts().map { value ->
            when (value) {
                is NetworkResult.Empty -> NetworkResult.Empty
                is NetworkResult.Error -> NetworkResult.Error(value.errorResponse)
                is NetworkResult.Loading -> NetworkResult.Loading
                is NetworkResult.Success -> {
                    val productList = value.data.values.toList()
                    NetworkResult.Success(productList)
                }
            }
        }
    }
}