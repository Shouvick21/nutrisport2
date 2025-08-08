package com.nutriSport2.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutriSport2.data.apiService.ApiService
import com.nutriSport2.domain.repository.HomeScreenRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class HomeScreenRepoImpl(
    private val apiService: ApiService
) : HomeScreenRepository, KtorResponseHandler() {
    override suspend fun getUserDetails(id: String): Flow<NetworkResult<Customer>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult <Customer>{
                    apiService.getCustomerDetails(id)
                }
            )
        }.flowOn(Dispatchers.IO)
    }

}