package com.nutrisport.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.logging.app.Log
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.domain.repository.CartRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DeleteCartItemUseCase(
    private val getUserDetailsUseCases: GetUserDetailsUseCases,
    private val cartRepository: CartRepository
) {
    suspend operator fun invoke(id: String, productId: String): Flow<NetworkResult<Customer>> =
        flow {
            emit(NetworkResult.Loading)

            getUserDetailsUseCases(id).collect { result ->
                when (result) {
                    is NetworkResult.Empty -> emit(NetworkResult.Empty)

                    is NetworkResult.Error -> emit(NetworkResult.Error(result.errorResponse))

                    is NetworkResult.Loading -> emit(NetworkResult.Loading)

                    is NetworkResult.Success -> {
                        val customer = result.data
                        val updatedCart = customer.cart.filter { it.productId != productId }
                        Log.d("tag", "productId -> $productId,updatedCart -> $updatedCart")
                        val updatedCustomer = customer.copy(cart = updatedCart)

                        // Call repository to delete/update the cart
                        cartRepository.deleteCartItem(updatedCustomer).collect { result ->
                            emit(result)
                        }
                    }
                }
            }
        }
}