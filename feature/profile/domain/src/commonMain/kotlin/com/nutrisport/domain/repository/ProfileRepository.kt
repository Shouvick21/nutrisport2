package com.nutrisport.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
   fun getCurrentUserId(): String?


   suspend fun updateProfile(customer: Customer) : Flow<NetworkResult<Customer>>
}