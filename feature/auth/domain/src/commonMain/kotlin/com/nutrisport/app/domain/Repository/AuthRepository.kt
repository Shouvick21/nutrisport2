package com.nutrisport.app.domain.Repository

import com.core_network.app.apiResponseHandle.NetworkResult
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun createCustomer(
        user : Customer,
    ) : Flow<NetworkResult<Customer>>

    fun getCurrentUserId(): String?
}