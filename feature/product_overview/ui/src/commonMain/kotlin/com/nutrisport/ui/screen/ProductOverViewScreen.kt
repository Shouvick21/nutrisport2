package com.nutrisport.ui.screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.core_network.app.apiResponseHandle.UIState
import com.nutrisport.app.shared.Alpha
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.ui.component.MainProductCard
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.InfoCard
import com.nutrisport2.component.LoadingCard
import com.nutrisport2.component.ProductCard
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProductOverViewScreen(
    navigateToDetails: (String) -> Unit,
) {
    val viewModel = koinViewModel<ProductOverViewViewModel>()
    val newProducts by viewModel.allNewProducts.collectAsState()
    val discountedProducts by viewModel.allDiscountedProducts.collectAsState()
    val apiState by viewModel.apiState.collectAsState()
    val listState = rememberLazyListState()
    val centeredIndex: Int? by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val viewportCenter = layoutInfo.viewportStartOffset + layoutInfo.viewportEndOffset / 2
            layoutInfo.visibleItemsInfo.minByOrNull { item ->
                val itemCenter = item.offset + item.size / 2
                kotlin.math.abs(itemCenter - viewportCenter)
            }?.index
        }
    }

    when (apiState) {
        is UIState.Error -> {
            InfoCard(
                image = Resources.Image.cat,
                title = "Oops!",
                subtitle = (apiState as UIState.Error).message
            )
        }

        is UIState.Idle -> {}
        is UIState.Loading -> {
            LoadingCard(
                modifier = Modifier.fillMaxSize()
            )
        }

        is UIState.Success -> {
            Column {
                Spacer(modifier = Modifier.height(12.dp))
                AnimatedContent(
                    targetState = newProducts
                ) { products ->
                    if (products != null) {
                        Column {                         LazyRow(
                            state = listState,
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            itemsIndexed(
                                items = products
                                    .filter { it.isNew == true }
                                    .sortedBy { it.createdAt }
                                    .take(6),
                                key = { index, item -> item.id }
                            ) { index, product ->
                                val isLarge = index == centeredIndex
                                val animatedScale by animateFloatAsState(
                                    targetValue = if (isLarge) 1f else 0.8f,
                                    animationSpec = tween(300)
                                )
                                MainProductCard(
                                    modifier = Modifier
                                        .scale(animatedScale)
                                        .height(250.dp)
                                        .fillParentMaxWidth(0.6f),
                                    product = product,
                                    isLarge = isLarge,
                                    onclick = {
//                                        AppLogger.d("tag", "productoverViewScreen ->${product.id}")
                                        navigateToDetails(it)
                                    }
                                )
                            }
                        }
                        }

                    } else {
                        InfoCard(
                            image = Resources.Image.cat,
                            title = "Nothing here",
                            subtitle = "Empty product list."
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                AnimatedContent(
//                    modifier = Modifier.background(Color.Red),
                    targetState = discountedProducts
                ) { products ->
                    if (products != null) {
                        Column {
                            Text(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .alpha(Alpha.HALF),
                                text = "Discounted Products",
                                fontSize = FontSize.EXTRA_REGULAR,
                                color = TextPrimary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            LazyColumn(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(
                                    items = products
                                        .take(3),
                                    key = { it.id }
                                ) { product ->
                                    ProductCard(
                                        product = product,
                                        onClick = {
                                            navigateToDetails(it)
                                        }
                                    )
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}