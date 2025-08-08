package com.nutrisport.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.CartItem
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.usecases.DeleteCartItemUseCase
import com.nutrisport.domain.usecases.GetAllCartProductUseCase
import com.nutrisport.domain.usecases.UpdateItemQuantityUseCase
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class CartViewModel(
    private val getAllCartProductUseCase: GetAllCartProductUseCase,
    private val deleteCartItemUseCase: DeleteCartItemUseCase,
    private val updateItemQuantityUseCase: UpdateItemQuantityUseCase
) : ViewModel() {

    var apiState  = MutableStateFlow<UIState>(UIState.Idle)
        private set

    var getAllCartItems = MutableStateFlow<List<Pair<CartItem, Product>>?>(null)
        private set
    fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }

    init {
        getAllCartItem()
    }

    fun getAllCartItem(){
        viewModelScope.launch {
            getCurrentUserId()?.let {
                getAllCartProductUseCase(it).collect { result ->
                    when(result){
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
                            getAllCartItems.value = result.data
                        }
                    }
                }

            }
        }
    }

    fun deleteCartItem(productId : String, onSuccess: () -> Unit, onError: (String) -> Unit){
        viewModelScope.launch {
            getCurrentUserId()?.let {
                deleteCartItemUseCase.invoke(id = it, productId = productId).collect {result ->
                when(result){
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> {
                        apiState.value = UIState.Error(
                            message = result.errorResponse.title ?: "",
                            errorCode = result.errorResponse.statusCode
                        )
                        onError(result.errorResponse.title ?: "")
                    }
                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading

                    }
                    is NetworkResult.Success<*> -> {
                        getAllCartItem()
                        onSuccess()
                    }
                }
                }

            }
        }
    }

    fun updateQuantity(productId: String, quantity : Int, onSuccess: () -> Unit, onError: (String) -> Unit){
        viewModelScope.launch {
            getCurrentUserId()?.let {
                updateItemQuantityUseCase(
                    id = it,
                    productId = productId,
                    quantity = quantity
                ).collect { result ->
                    when(result){
                        is NetworkResult.Empty -> {}
                        is NetworkResult.Error -> {
                            apiState.value = UIState.Error(
                                message = result.errorResponse.title ?: "",
                                errorCode = result.errorResponse.statusCode
                            )
                            onError(result.errorResponse.title ?: "")

                        }
                        is NetworkResult.Loading -> {
                            apiState.value = UIState.Loading

                        }
                        is NetworkResult.Success<*> -> {
                            getAllCartItem()
                            onSuccess()

                        }
                    }
                }
            }

        }

    }
}