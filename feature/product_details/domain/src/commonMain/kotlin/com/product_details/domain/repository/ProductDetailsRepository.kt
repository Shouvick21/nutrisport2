package com.product_details.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

interface ProductDetailsRepository {

    suspend fun addToCart(customer: Customer) : Flow<NetworkResult<Customer>>

}