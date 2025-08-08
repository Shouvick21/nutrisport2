package com.nutrisport.ui


import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.core_network.app.apiResponseHandle.UIState
import com.logging.app.Log
import com.nutrisport.app.shared.BorderIdle
import com.nutrisport.app.shared.ButtonPrimary
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.IconPrimary
import com.nutrisport.app.shared.Surface
import com.nutrisport.app.shared.SurfaceLighter
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared_resorce.BebasNueeFont
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.component.InfoCard
import com.nutrisport2.component.LoadingCard
import com.nutrisport2.component.ProductCard
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    navController: NavHostController,
    navigateBack: () -> Unit,
    navigateToManageProduct: (String?) -> Unit,
) {
    val viewModel = koinViewModel<AdminPanelViewModel>()
    val apiState by viewModel.apiState.collectAsState()
    val listOfProduct by viewModel.listOfProduct.collectAsState()
    val searchQuery = viewModel.searchQuery.collectAsState()
    var searchBarVisible by remember { mutableStateOf(false) }
//    val isRefreshNeeded = navController.currentBackStackEntry
//        ?.savedStateHandle
//        ?.getStateFlow("isRefreshNeeded", false)
//        ?.collectAsState()
//    val isRefreshNeeded =
//        navController.currentBackStackEntry?.savedStateHandle?.getMutableStateFlow(
//            "isRefreshNeeded",
//            false
//        )


//    LaunchedEffect(isRefreshNeeded) {
//        if (isRefreshNeeded?.value == true) {
//            Log.d("tag", "L69 AdminPanelScreen -> isRefreshNeeded ->${isRefreshNeeded.value} ")
//            viewModel.getTenProduct()
////            navController.savedStateHandle["isRefreshNeeded"] = false
//        }
//    }
//    LaunchedEffect(Unit) {
//        isRefreshNeeded?.collect {
//            if (it) {
//                Log.d("tag", "L69 AdminPanelScreen -> isRefreshNeeded ->${isRefreshNeeded.value} ")
//                viewModel.getTenProduct()
//                isRefreshNeeded.value = false
//            }
//        }
//    }
    Scaffold(
        containerColor = Surface,
        topBar = {
            AnimatedContent(
                targetState = searchBarVisible
            ) { visible ->
                if (visible) {
                    SearchBar(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                        inputField = {
                            SearchBarDefaults.InputField(
                                modifier = Modifier.fillMaxWidth(),
                                query = searchQuery.value,

                                onQueryChange = viewModel::updateSearchQuery,

                                onSearch = {},
                                expanded = false,
                                onExpandedChange = {},
                                placeholder = {
                                    Text(
                                        text = "Search here",
                                        fontSize = FontSize.REGULAR,
                                        color = TextPrimary
                                    )
                                },
                                trailingIcon = {
                                    IconButton(
                                        onClick = {
//                                            if (searchQuery.value.isNotEmpty()) viewModel.updateSearchQuery(
//                                                ""
//                                            )
//                                            else searchBarVisible = false
                                        }
                                    ) {
                                        Icon(
                                            painter = painterResource(Resources.Icon.Close),
                                            contentDescription = "close icon",
                                            tint = IconPrimary
                                        )
                                    }
                                },
                            )
                        },
                        colors = SearchBarColors(
                            containerColor = SurfaceLighter,
                            dividerColor = BorderIdle
                        ),
                        expanded = false,
                        onExpandedChange = {},
                        content = {}
                    )
                } else {
                    TopAppBar(
                        title = {
                            Text(
                                text = "Admin Panel",
                                fontFamily = BebasNueeFont(),
                                fontSize = FontSize.LARGE,
                                color = TextPrimary
                            )
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = navigateBack
                            ) {
                                Icon(
                                    painter = painterResource(Resources.Icon.BackArrow),
                                    contentDescription = "close icon",
                                    tint = IconPrimary
                                )
                            }
                        },
                        actions = {
                            IconButton(onClick = {
                                searchBarVisible = true
                            }) {
                                Icon(
                                    painter = painterResource(resource = Resources.Icon.Search),
                                    contentDescription = null,
                                    tint = IconPrimary
                                )
                            }
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = Surface,
                            scrolledContainerColor = Surface,
                            navigationIconContentColor = IconPrimary,
                            titleContentColor = TextPrimary,
                            actionIconContentColor = IconPrimary
                        )
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navigateToManageProduct(null)
                },
                containerColor = ButtonPrimary
            ) {
                Icon(
                    painter = painterResource(Resources.Icon.Plus),
                    contentDescription = "plus icon",
                    tint = IconPrimary
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxWidth().padding(
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding()
            )
        ) {
            when (apiState) {
                is UIState.Idle -> {

                }

                is UIState.Success -> {
                    Log.d("tag", "uiState is success")

                    AnimatedContent(
                        targetState = listOfProduct
                    ) { listOfProduct ->
                        if (listOfProduct != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {

                                items(
                                    items = listOfProduct
                                ) { product ->
                                    Log.d("tag", "Product -. $product")
                                    ProductCard(
                                        product = product
                                    ) {
                                        navigateToManageProduct(product.id)
                                    }

                                }
                            }
                        } else {
                            InfoCard(
                                image = Resources.Image.cat,
                                title = "Ooops!",
                                subtitle = "Products not Founds"
                            )
                        }

                    }


                }

                is UIState.Error -> {
                    InfoCard(
                        image = Resources.Image.cat,
                        title = "Oops!",
                        subtitle = (apiState as UIState.Error).message
                    )
                }

                is UIState.Loading -> {
                    LoadingCard(modifier = Modifier.fillMaxSize())
                }

            }

        }


    }
}