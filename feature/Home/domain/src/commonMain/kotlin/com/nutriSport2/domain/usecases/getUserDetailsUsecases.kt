package com.nutriSport2.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutriSport2.domain.repository.HomeScreenRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

class GetUserDetailsUseCases(
    private val homeScreenRepository: HomeScreenRepository
) {
    suspend operator fun invoke(id : String) : Flow<NetworkResult<Customer>>{
        return homeScreenRepository.getUserDetails(id)
    }
}