package com.nutrisport.app.data.repoImpl

import com.core_network.app.apiResponseHandle.KtorResponseHandler
import com.core_network.app.apiResponseHandle.NetworkResult
import com.logging.app.Log
import com.nutrisport.app.data.apiSevvice.ApiService
import com.nutrisport.app.domain.Repository.AuthRepository
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class AuthRepoImpl(
    private val apiService: ApiService
) : AuthRepository , KtorResponseHandler() {
    override suspend fun createCustomer(user: Customer) : Flow<NetworkResult<Customer>>{
        return flow {
            Log.d("tag", "AuthRepoImpl L12 executed")
            emit(NetworkResult.Loading)
            emit(getApiResult{
                apiService.createUser(user)
            })
        }
    }

    override fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }
}