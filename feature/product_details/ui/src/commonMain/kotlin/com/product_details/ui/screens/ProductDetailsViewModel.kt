package com.product_details.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.CartItem
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.usecases.GetSingleProductUseCase
import com.product_details.domain.usecases.AddToCartUseCase
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ProductDetailsViewModel(
    private val getSingleProductUseCase: GetSingleProductUseCase,
    private val addToCartUseCase : AddToCartUseCase,
    private val savedStateHandle: SavedStateHandle,

    ) : ViewModel() {

    fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }
    val productId = savedStateHandle.get<String>("id") ?: ""

    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set
    var product = MutableStateFlow<Product?>(null)
        private set
    var quantity by mutableStateOf(1)
        private set

    var selectedFlavor: String? by mutableStateOf(null)
        private set

    fun updateQuantity(value: Int) {
        quantity = value
    }

    fun updateFlavor(value: String) {
        selectedFlavor = value
    }
    init {
        getSingleProduct(productId)

    }

    fun getSingleProduct(id: String) {
        viewModelScope.launch {

            getSingleProductUseCase(id).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }

                    is NetworkResult.Success -> {
                        apiState.value = UIState.Success
                        product.value = result.data
                    }

                    is NetworkResult.Error -> {
                        apiState.value = UIState.Error(
                            message = result.errorResponse.title ?: "",
                            errorCode = result.errorResponse.statusCode
                        )
                    }
                }
            }
        }
    }

    fun addItemToCart(
        onSuccess : () -> Unit,
        onError: (String) -> Unit
    ){
        viewModelScope.launch {
            val cartItem = CartItem(
                productId = productId,
                flavour = selectedFlavor,
                quantity = quantity
            )
            getCurrentUserId()?.let {
                addToCartUseCase(it, cartItem = cartItem).collect { result ->
                    when(result){
                        is NetworkResult.Empty -> {

                        }
                        is NetworkResult.Error -> {
                           apiState.value = UIState.Idle
                            onError(result.errorResponse.title ?: "")
                        }
                        is NetworkResult.Loading -> {
                            apiState.value = UIState.Loading
                        }
                        is NetworkResult.Success -> {
                            apiState.value = UIState.Success
                            onSuccess()
                        }
                    }

                }
            }

        }

    }
}