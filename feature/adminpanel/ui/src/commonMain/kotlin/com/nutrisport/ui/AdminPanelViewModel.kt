package com.nutrisport.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.logging.app.Log
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.usecases.GetTenProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminPanelViewModel(
    private val getTenProductUseCase : GetTenProductUseCase,
    private val savedStateHandle: SavedStateHandle
    
) : ViewModel() {

    val isRefreshNeeded = savedStateHandle.getMutableStateFlow("isRefreshNeeded",false)
    var apiState = MutableStateFlow<UIState>(UIState.Idle)
        private set
    private val _searchQuery = MutableStateFlow("")
    val searchQuery : StateFlow<String> = _searchQuery

    var listOfProduct = MutableStateFlow<List<Product>?>(null)
        private set

    fun updateSearchQuery(value: String) {
        _searchQuery.value = value
    }
    init {
        getTenProduct()
        viewModelScope.launch {
            isRefreshNeeded.collect {shouldRefresh ->
                Log.d("tag", "isRefreshNeeded flow run L36 shouldRefresh -> $shouldRefresh")
                if(shouldRefresh){
                    Log.d("tag", "isRefreshNeeded flow run L38 shouldRefresh -> $shouldRefresh")
                    getTenProduct()
                    isRefreshNeeded.value = false
                }
            }
        }
    }


    fun getTenProduct(){
        viewModelScope.launch {
            getTenProductUseCase().collect { result ->
                when(result){
                    is NetworkResult.Empty -> {}

                    is NetworkResult.Error -> {
                        result.errorResponse?.let {
                            apiState.value = UIState.Error(
                                message = it.title ?: "",
                                errorCode = it.statusCode
                            )
                        }
                    }

                    is NetworkResult.Loading -> {
                        apiState.value = UIState.Loading
                    }

                    is NetworkResult.Success -> {
                        apiState.value = UIState.Success
                        listOfProduct.value = result.data
                        Log.d("tag", "result -> ${result.data}")

                    }
                }

            }
        }

    }
}