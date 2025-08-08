package com.nutrisport.app.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.logging.app.Log
import com.nutrisport.app.domain.Repository.AuthRepository
import com.nutrisport.app.domain.usecases.CreateCustomerUseCase
import dev.gitlive.firebase.auth.FirebaseUser
import kotlinx.coroutines.launch
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.MutableStateFlow

class AuthViewModel(
    private val createCustomerUseCase: CreateCustomerUseCase
) : ViewModel() {

    var apisate = MutableStateFlow<UIState>(UIState.Idle)
        private set

    fun createUser(
        user: FirebaseUser,
        onSuccess: () -> Unit
    ) {
        Log.d("tag", "viewmodel L15 executed")
        viewModelScope.launch {
            val customer = Customer(
                id = user.uid,
                firstName = user.displayName?.split(" ")?.firstOrNull() ?: "Unknown",
                lastName = user.displayName?.split(" ")?.lastOrNull() ?: "Unknown",
                email = user.email ?: "Unknown",
//                cart = emptyList()
            )
            createCustomerUseCase(customer).collect { networkResult ->
                when (networkResult) {
                    NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {
                        Log.e("tag", "error -> ${networkResult.errorResponse.title}")
                    }

                    NetworkResult.Loading -> {
                        Log.e("tag", "error L42 -> loading")


                        apisate.value = UIState.Loading

                    }

                    is NetworkResult.Success -> {
                        Log.e("tag", "error L49 -> success data is ${networkResult.data}")

                        apisate.value = UIState.Idle
                        onSuccess()

                    }
                }

            }
        }
    }
//    fun getAllData(){
//        viewModelScope.launch {
//
//        }
//    }

}