package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetNewProductUseCase(
    private val getTenProductUseCase: GetTenProductUseCase
) {
    suspend operator fun invoke() : Flow<NetworkResult<List<Product>>>{
       return getTenProductUseCase().map { value ->
            when(value){
                is NetworkResult.Empty -> NetworkResult.Empty
                is NetworkResult.Error -> NetworkResult.Error(value.errorResponse)
                is NetworkResult.Loading -> NetworkResult.Loading
                is NetworkResult.Success -> {
                   val data= value.data.filter { value -> value.isNew }
                    NetworkResult.Success(data)
                }
            }
        }
    }
}