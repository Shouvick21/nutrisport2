package com.nutriSport2.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

interface HomeScreenRepository {
    suspend fun getUserDetails(id : String) : Flow<NetworkResult<Customer>>
}