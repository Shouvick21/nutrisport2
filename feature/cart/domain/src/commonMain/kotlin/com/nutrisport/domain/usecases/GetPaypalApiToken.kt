package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow

class GetPaypalApiToken(
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(): Flow<NetworkResult<String>>{
        return cartRepository.getPaypalAccessToken()

    }
}