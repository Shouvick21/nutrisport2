package com.nutrisport.domain.repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.app.shared.domain.Product
import kotlinx.coroutines.flow.Flow

interface AdminPanelRepository {
    suspend fun getLastTenProducts() : Flow<NetworkResult<Map<String, Product>>>
}