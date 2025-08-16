package com.nutriSport2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.domain.usecases.GetAllCartProductUseCase
import com.shared.app.domain.model.Customer
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getUserDetailsUseCases: GetUserDetailsUseCases,
    private val getAllCartProductUseCase: GetAllCartProductUseCase
) : ViewModel() {
    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set
    var customer = MutableStateFlow<Customer?>(null)
        private set
    var totalPriceState = MutableStateFlow<Double>(0.00)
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

    fun getAllCartItemTotalPrice(onSuccess: (Double) -> Unit) {
        viewModelScope.launch {
            getCurrentUserId()?.let {
                getAllCartProductUseCase(it).collect { result ->
                    when (result) {
                        is NetworkResult.Empty -> {}
                        is NetworkResult.Error -> {
                            apiState.value = UIState.Error(
                                message = result.errorResponse.title ?: "",
                                errorCode = result.errorResponse.statusCode
                            )
                        }

                        is NetworkResult.Loading -> {
                            apiState.value = UIState.Loading
                        }

                        is NetworkResult.Success -> {
                            apiState.value = UIState.Success

                            val items = result.data
                            val cartItems = items.map { it.first }
                            val products = items.map { it.second }.associateBy { it.id }
                            val totalPrice = cartItems.sumOf { cartItem ->
                                val productPrice =
                                    products[cartItem.productId]?.price ?: 0.0
                                productPrice * cartItem.quantity
                            }
                            totalPriceState.value = totalPrice
                            onSuccess(totalPrice)
                        }
                    }
                }
            }
        }}

//    @OptIn(ExperimentalCoroutinesApi::class)
//    val totalAmountFlow = cartItemsWithProducts
//        .flatMapLatest { data ->
//            if (data.isSuccess()) {
//                val items = data.getSuccessData()
//                val cartItems = items.map { it.first }
//                val products = items.map { it.second }.associateBy { it.id }
//
//                val totalPrice = cartItems.sumOf { cartItem ->
//                    val productPrice = products[cartItem.productId]?.price ?: 0.0
//                    productPrice * cartItem.quantity
//                }
//
//                flowOf(RequestState.Success(totalPrice))
//            } else if (data.isError()) flowOf(RequestState.Error(data.getErrorMessage()))
//            else flowOf(RequestState.Loading)
//        }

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
