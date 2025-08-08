package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.app.shared.domain.CartItem
import com.nutrisport.app.shared.domain.Product
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf


class GetAllCartProductUseCase(
    private val getUserDetailsUseCases: GetUserDetailsUseCases,
    private val getSingleProductUseCase: GetSingleProductUseCase,
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    suspend operator fun invoke(id: String): Flow<NetworkResult<List<Pair<CartItem, Product>>>> {
        return getUserDetailsUseCases(id).flatMapConcat { result ->
            when (result) {
                is NetworkResult.Empty -> flowOf(NetworkResult.Empty)
                is NetworkResult.Error -> flowOf(NetworkResult.Error(errorResponse = result.errorResponse))
                is NetworkResult.Loading -> flowOf(NetworkResult.Loading)
                is NetworkResult.Success -> {
                    val customer = result.data

                    flow <NetworkResult<List<Pair<CartItem, Product>>>> {
                        val cartWithProducts = mutableListOf<Pair<CartItem, Product>>()

                        for (cartItem in customer.cart) {
                            getSingleProductUseCase(cartItem.productId).collect { productResult ->
                                when (productResult) {
                                    is NetworkResult.Success -> {
                                        cartWithProducts.add(cartItem to productResult.data)
                                    }

                                    is NetworkResult.Error -> {
                                        emit(NetworkResult.Error(productResult.errorResponse))
                                        return@collect
                                    }

                                    is NetworkResult.Loading -> {
                                        // Optional: emit(NetworkResult.Loading)
                                    }

                                    is NetworkResult.Empty -> {
                                        // Optional: skip or handle as needed
                                    }
                                }
                            }
                        }

                        emit(NetworkResult.Success(cartWithProducts))
                    }
                }
            }
        }
    }
}