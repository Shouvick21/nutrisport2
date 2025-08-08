package com.product_details.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.product_details.data.network.ApiService
import com.product_details.domain.repository.ProductDetailsRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductDetailsRepoImpl(
    private val apiService: ApiService
) : ProductDetailsRepository , KtorResponseHandler(){
    override suspend fun addToCart(customer: Customer): Flow<NetworkResult<Customer>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult {
                    apiService.addToCart(customer = customer)
                }
            )
        }
    }
}