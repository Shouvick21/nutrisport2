package com.nutrisport.data.repository

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutrisport.data.ApiService
import com.nutrisport.domain.repository.ProfileRepository
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class ProfileRepoImpl(
    private val apiService: ApiService
) : ProfileRepository , KtorResponseHandler() {

    override fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }
    override suspend fun updateProfile(customer: Customer): Flow<NetworkResult<Customer>> {
        return flow {
            emit(NetworkResult.Loading)
            emit(
                getApiResult<Customer> {
                    apiService.updateProfile(customer)
                }
            )
        }.flowOn(Dispatchers.IO)
    }
}