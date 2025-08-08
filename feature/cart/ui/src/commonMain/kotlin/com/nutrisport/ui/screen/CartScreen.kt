package com.nutrisport.ui.screen

import ContentWithMessageBar
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.Surface
import com.nutrisport.app.shared.SurfaceBrand
import com.nutrisport.app.shared.SurfaceError
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared.TextWhite
import com.nutrisport.ui.component.CartItemCard
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.InfoCard
import com.nutrisport2.component.LoadingCard
import org.koin.compose.viewmodel.koinViewModel
import rememberMessageBarState

@Composable
fun CartScreen() {
    val messageBarState = rememberMessageBarState()

    val viewModel = koinViewModel<CartViewModel>()
//    val cartItemsWithProducts by viewModel.cartItemsWithProducts.collectAsState(RequestState.Loading)
    val apiState by viewModel.apiState.collectAsState()
    val allCartItems by viewModel.getAllCartItems.collectAsState()

    LaunchedEffect(Unit){
        viewModel.getAllCartItem()
    }
    ContentWithMessageBar(
        contentBackgroundColor = Surface,
        messageBarState = messageBarState,
        errorMaxLines = 2,
        errorContainerColor = SurfaceError,
        errorContentColor = TextWhite,
        successContainerColor = SurfaceBrand,
        successContentColor = TextPrimary
    ) {
        when(apiState){
            is UIState.Error -> {
                InfoCard(
                    image = Resources.Image.cat,
                    title = "Oops!",
                    subtitle = (apiState as UIState.Error).message
                )
            }
            is UIState.Idle -> {}
            is UIState.Loading -> {
                LoadingCard(modifier = Modifier.fillMaxSize())
            }
            is UIState.Success -> {
                allCartItems?.let { data ->
                    if (data.isNotEmpty()) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                items = data,
                                key = { it.first.id }
                            ) { pair ->
                                CartItemCard(
                                    cartItem = pair.first,
                                    product = pair.second,
                                    onMinusClick = { quantity ->
                                        viewModel.updateQuantity(
                                            productId = pair.first.productId,
                                            quantity = quantity,
                                            onSuccess = {},
                                            onError = { messageBarState.addError(it) }
                                        )
                                    },
                                    onPlusClick = { quantity ->
                                    viewModel.updateQuantity(
                                        productId = pair.first.productId,
                                        quantity = quantity,
                                        onSuccess = {},
                                        onError = { messageBarState.addError(it) }
                                    )
                                    },
                                    onDeleteClick = {
                                    viewModel.deleteCartItem(
                                        productId = pair.first.productId,
                                        onSuccess = {
                                            messageBarState.addSuccess("Item Deleted SuccessFully")
                                        },
                                        onError = { messageBarState.addError(it) }
                                    )
                                    }
                                )
                            }
                        }
                    } else {
                        InfoCard(
                            image = Resources.Image.shoppingCartImage,
                            title = "Empty Cart",
                            subtitle = "Check some of our products."
                        )
                    }

                }
            }
        }


    }


}