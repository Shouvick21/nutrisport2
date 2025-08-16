package com.nutrisport.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.shared.app.domain.model.Customer
import com.shared.app.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface CartRepository  {
    suspend fun deleteCartItem(customer: Customer) : Flow<NetworkResult<Customer>>
    suspend fun updateCartItemQuantity(customer: Customer) : Flow<NetworkResult<Customer>>
    suspend fun createOrderItem(order: Order) : Flow<NetworkResult<Order>>
    suspend fun getPaypalAccessToken() : Flow<NetworkResult<String>>
}