package com.nutriSport2.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.core_network.app.apiResponseHandle.NetworkResult
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.domain.Product
import com.nutrisport.domain.usecases.GetTenProductUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategorySearchViewModel(
    private val  getTenProductUseCase:  GetTenProductUseCase,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {


    private var _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _apiState = MutableStateFlow<UIState>(UIState.Idle)
    val apiState = _apiState.asStateFlow()

    private val _products = MutableStateFlow<List<Product>?>(null)
    val products = _products.asStateFlow()

    private val _filteredproducts = MutableStateFlow<List<Product>?>(null)
    val filteredproducts = _filteredproducts.asStateFlow()

    fun updateSearchQuery(value: String) {
        _searchQuery.value = value
        filterProduct(value)
    }

    val category = savedStateHandle.get<String>("category")

    init {
        getSpecificCategoryProduct(category = category ?: "")
    }

    fun getSpecificCategoryProduct(category : String){
        viewModelScope.launch {
            getTenProductUseCase().collect{result ->
                when(result){
                    is NetworkResult.Empty -> {

                    }
                    is NetworkResult.Error -> {
                        _apiState.value = UIState.Error(
                            message = result.errorResponse.title ?:"",
                            errorCode = result.errorResponse.statusCode
                        )
                    }
                    is NetworkResult.Loading -> {
                        _apiState.value = UIState.Loading
                    }
                    is NetworkResult.Success -> {
                        _apiState.value = UIState.Success
                        result.data?.let {
                            val data = it.filter {it.category == category}
                            _products.value = data
                            _filteredproducts.value = data
                        }

                    }
                }
            }
        }
    }

    fun filterProduct(title : String){
        val data = _products.value?.filter { it.title.contains(title) }
        if(title.isBlank() || title.isEmpty()){
            _filteredproducts.value = _products.value
        }else{
            _filteredproducts.value = data

        }

    }

}