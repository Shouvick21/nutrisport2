package com.nutrisport.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.data.network.ApiService
import com.nutrisport.domain.repository.AdminPanelRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class AdminPanelRepoImpl(
    private val apiService: ApiService
) : AdminPanelRepository, KtorResponseHandler() {
    override suspend fun getLastTenProducts(): Flow<NetworkResult<Map<String, Product>>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult<Map<String, Product>> {
                    apiService.getTenProduct()
                }
            )
        }.flowOn(Dispatchers.IO)
    }
}