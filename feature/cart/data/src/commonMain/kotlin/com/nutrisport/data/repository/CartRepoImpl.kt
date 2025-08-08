package com.nutrisport.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.data.network.CartApiService
import com.nutrisport.domain.repository.CartRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class CartRepoImpl(
    private val apiService: CartApiService
) : CartRepository, KtorResponseHandler() {
    override suspend fun deleteCartItem(customer: Customer): Flow<NetworkResult<Customer>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(getApiResult<Customer> {
                apiService.deleteItem(customer = customer)
            })
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun updateCartItemQuantity(customer: Customer): Flow<NetworkResult<Customer>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(getApiResult<Customer> {
                apiService.deleteItem(customer = customer)
            })
        }.flowOn(Dispatchers.IO)
    }
}