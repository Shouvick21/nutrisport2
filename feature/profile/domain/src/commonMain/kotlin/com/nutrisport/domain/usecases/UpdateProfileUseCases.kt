package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.domain.repository.ProfileRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

class UpdateProfileUseCases(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(customer: Customer) : Flow<NetworkResult<Customer>>{
        return profileRepository.updateProfile(customer)
    }
}