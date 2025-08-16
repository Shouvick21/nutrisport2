package com.nutrisport.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.data.network.CartApiService
import com.nutrisport.domain.repository.CartRepository
import com.shared.app.domain.model.Customer
import com.shared.app.domain.model.Order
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

    override suspend fun createOrderItem(order: Order): Flow<NetworkResult<Order>> {
        return  flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult <Order>{
                    apiService.createOrderItem(order)
                }
            )
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun getPaypalAccessToken(): Flow<NetworkResult<String>> {
        return flow {
            emit(NetworkResult.Loading)
            getApiResult<String> {
                apiService.getPaypalAccessToken()
            }

        }.flowOn(Dispatchers.IO)
    }
}