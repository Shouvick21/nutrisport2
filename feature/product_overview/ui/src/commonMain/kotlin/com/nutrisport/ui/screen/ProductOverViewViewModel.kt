package com.nutrisport.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.usecases.GetDiscountedProductUseCase
import com.nutrisport.domain.usecases.GetNewProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ProductOverViewViewModel(
    private val getNewProductUseCase: GetNewProductUseCase,
    private val getDiscountedProductUseCase: GetDiscountedProductUseCase
) : ViewModel() {

    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set

    var allNewProducts = MutableStateFlow<List<Product>?>(null)
        private set
    var allDiscountedProducts = MutableStateFlow<List<Product>?>(null)
        private set

    init {
        getNewProducts()
        getDiscountedProducts()
    }

    fun getNewProducts() {
        viewModelScope.launch {
            getNewProductUseCase().collect { result ->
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
                        allNewProducts.value = result.data
                    }
                }
            }
        }
    }

    fun getDiscountedProducts() {
        viewModelScope.launch {
            getDiscountedProductUseCase().collect { result ->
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
                        allDiscountedProducts.value = result.data
                    }
                }
            }
        }
    }


}