package com.nutriSport2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getUserDetailsUseCases: GetUserDetailsUseCases
) : ViewModel() {
    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set
    var customer = MutableStateFlow<Customer?>(null)
        private set

    fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }

    init {
        getCurrentUserId()?.let {
            getUserDetails(it)
        }
    }

    fun getUserDetails(id: String) {
        viewModelScope.launch {
            getUserDetailsUseCases(id).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {

                    }

                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }

                    is NetworkResult.Success -> {
                        result?.data?.let {
                            customer.value = it

                        }
                    }
                }
            }
        }
    }

    fun signOut(onSuccess: () -> Unit, onError: (String?) -> Unit) {
        viewModelScope.launch {
            try {
                Firebase.auth.signOut()
                onSuccess()

            } catch (e: Exception) {
                onError(e.message)

            }
        }

    }


}