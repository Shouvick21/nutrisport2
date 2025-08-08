package com.nutrisport.app.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.domain.Repository.AuthRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

class CreateCustomerUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(user : Customer) :Flow<NetworkResult<Customer>> {
        return authRepository.createCustomer(user)
    }
}