package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.domain.repository.CartRepository
import com.shared.app.domain.model.Order
import kotlinx.coroutines.flow.Flow

class CreateOrderItemsUseCase(
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(order: Order) : Flow<NetworkResult<Order>>{
       return cartRepository.createOrderItem(order = order)
    }
}