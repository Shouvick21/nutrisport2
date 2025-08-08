package com.product_details.domain.usecases

import com.core_network.app.apiResponseHandle.NetworkResult
import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import com.nutrisport.app.shared.domain.CartItem
import com.product_details.domain.repository.ProductDetailsRepository
import com.shared.app.domain.model.Customer
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map



class AddToCartUseCase(
    private val productDetailsRepository: ProductDetailsRepository,
    private val getUserDetailsUseCases: GetUserDetailsUseCases
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    suspend operator fun invoke(id: String, cartItem: CartItem): Flow<NetworkResult<Customer>> {
        return getUserDetailsUseCases(id).flatMapConcat { result ->
            when (result) {
                is NetworkResult.Empty -> flowOf(NetworkResult.Empty)
                is NetworkResult.Error -> flowOf(NetworkResult.Error(errorResponse = result.errorResponse))
                is NetworkResult.Loading -> flowOf(NetworkResult.Loading)
                is NetworkResult.Success -> {
                    val customer = result.data
                    val updatedCart = if (customer.cart.isNotEmpty()) {
                        val selectedItem = customer.cart.find { it.productId == cartItem.productId }
                        if (selectedItem != null) {
                            customer.cart.map {
                                if (it.productId == selectedItem.productId) {
                                    it.copy(quantity = it.quantity + cartItem.quantity)
                                } else {
                                    it
                                }
                            }
                        } else {
                            customer.cart + cartItem
                        }
                    } else {
                        listOf(cartItem)
                    }
                    val updatedCustomer = customer.copy(cart = updatedCart)
                    productDetailsRepository.addToCart(updatedCustomer)
                }
            }
        }
    }
}