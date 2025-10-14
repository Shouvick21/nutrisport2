package com.nutriSport2.ui

import ContentWithMessageBar
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.logging.app.Log
import com.nutriSport2.ui.component.BottomBar
import com.nutriSport2.ui.component.CustomDrawer
import com.nutriSport2.ui.utils.getScreenWidth
import com.nutrisport.app.shared.Alpha
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.IconPrimary
import com.nutrisport.app.shared.Surface
import com.nutrisport.app.shared.SurfaceLighter
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared_resorce.BebasNueeFont
import com.nutrisport.ui.screen.CartScreen
import com.nutrisport.ui.screen.ProductOverViewScreen
import com.nutrisport2.app.shared_resorce.Resources
import com.nutrisport2.domain.BottomBarDestination
import com.nutrisport2.domain.CustomDrawerState
import com.nutrisport2.domain.isOpen
import com.nutrisport2.domain.opposite
import com.nutrisport2.ui.Screens

import com.shared.app.domain.model.Customer
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import rememberMessageBarState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navigateToAuth: () -> Unit,
    navigateToProfile: () -> Unit,
    navigateToDetails: (String) -> Unit,
    navigateToAdminPanel: () -> Unit,
    navigateToCategorySearch: (String) -> Unit,
    navigateToCheckOutScreen: (String) -> Unit,
    locationBtnEnable : Boolean
) {
    val navController = rememberNavController()
    val currentState = navController.currentBackStackEntryAsState()
    val selectedDestination by remember {
        derivedStateOf {
            val route = currentState.value?.destination?.route.toString()
            when {
                route.contains(BottomBarDestination.ProductOverView.screen.toString()) -> BottomBarDestination.ProductOverView
                route.contains(BottomBarDestination.Cart.screen.toString()) -> BottomBarDestination.Cart
                route.contains(BottomBarDestination.Categories.screen.toString()) -> BottomBarDestination.Categories
                else -> BottomBarDestination.ProductOverView
            }
        }
    }

    val scope = rememberCoroutineScope()
    val screenWidth = remember { getScreenWidth() }
    val offsetValue = remember { (screenWidth / 1.5).dp }
    var drawerState by remember { mutableStateOf(CustomDrawerState.CLOSED) }

    val animatedOffset by animateDpAsState(
        targetValue = if (drawerState.isOpen()) offsetValue else 0.dp
    )

    val animatedScale by animateFloatAsState(
        targetValue = if (drawerState.isOpen()) 0.9f else 1f
    )

    val animatedBackground by animateColorAsState(
        targetValue = if (drawerState.isOpen()) SurfaceLighter else Surface
    )
    val animatedRadius by animateDpAsState(
        targetValue = if (drawerState.isOpen()) 20.dp else 0.dp
    )

    val viewModel = koinViewModel<HomeViewModel>()
    val customer = viewModel.customer.collectAsState()
    val totalAmount by viewModel.totalPriceState.collectAsState()
    val messageBarState = rememberMessageBarState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(animatedBackground)
            .systemBarsPadding()
    ) {
        CustomDrawer(
            locationBtnEnable = locationBtnEnable,
            customer = customer.value ?: Customer(
                id = "3",
                firstName = "shouvick",
                lastName = "bachhar",
                email = "bachharShouvick@gmaail.com"
            ),
            onProfileClick = navigateToProfile,
            onContactUsClick = {},
            onSignOutClick = {
                viewModel.signOut(
                    onSuccess = {
                        scope.launch {
                            drawerState = drawerState.opposite()
                            messageBarState.addSuccess("Sign Out Successfull")
                            delay(2000)
                            navigateToAuth()

                        }

                    },
                    onError = { message ->
                        message?.let {
                            messageBarState.addError(it)
                        }

                    }
                )
            },
            onAdminPanelClick = navigateToAdminPanel
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(animatedRadius))
                .offset(animatedOffset)
                .scale(animatedScale)
                .shadow(
                    elevation = 20.dp,
                    shape = RoundedCornerShape(animatedRadius),
                    spotColor = Color.Black.copy(alpha = Alpha.DISABLED),
                    ambientColor = Color.Black.copy(alpha = Alpha.DISABLED)
                )
        ) {
            Scaffold(
                containerColor = Surface,
                topBar = {
                    CenterAlignedTopAppBar(
                        title = {
                            AnimatedContent(
                                targetState = selectedDestination
                            ) { destination ->
                                Log.d("tag", "destination -> $destination")
                                Text(
                                    text = destination.title,
                                    fontFamily = BebasNueeFont(),
                                    fontSize = FontSize.LARGE,
                                    color = TextPrimary
                                )
                            }
                        },
                        actions = {
                            AnimatedVisibility(
                                visible = selectedDestination == BottomBarDestination.Cart
                            ) {
                                IconButton(
                                    onClick = {
                                        viewModel.getAllCartItemTotalPrice(){totalAmount ->
                                            if (totalAmount!= 0.00) {
                                                navigateToCheckOutScreen(
                                                    totalAmount.toString()
                                                )
                                            } else {
                                                messageBarState.addError("Error while Calculating a total amount ")
                                            }
                                        }

                                    }
                                ) {
                                    Icon(
                                        painter = painterResource(Resources.Icon.RightArrow),
                                        contentDescription = "right Arror icon",
                                        tint = IconPrimary
                                    )
                                }


                            }
                        },
                        navigationIcon = {
                            AnimatedContent(
                                targetState = drawerState
                            ) { drawer ->
                                IconButton(
                                    onClick = {
                                        drawerState = drawerState.opposite()
                                    }
                                ) {
                                    if (drawer.isOpen()) {
                                        Icon(
                                            painter = painterResource(Resources.Icon.Close),
                                            contentDescription = "close icon",
                                            tint = IconPrimary
                                        )
                                    } else {
                                        Icon(
                                            painter = painterResource(Resources.Icon.Menu),
                                            contentDescription = "menu icon",
                                            tint = IconPrimary
                                        )
                                    }
                                }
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
            ) { paddingValues ->
                ContentWithMessageBar(
                    messageBarState = messageBarState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = paddingValues.calculateTopPadding(),
                            bottom = paddingValues.calculateBottomPadding()
                        ),
                    errorMaxLines = 2,
                    contentBackgroundColor = Surface,
                ) {
                    Column(
                        modifier = Modifier
                    ) {
                        NavHost(
                            modifier = Modifier.weight(1f),
                            navController = navController,
                            startDestination = Screens.ProductsOverView
                        ) {
                            composable<Screens.ProductsOverView> {
                                ProductOverViewScreen(
                                    navigateToDetails = {
                                        navigateToDetails(it)
                                    }
                                )
                            }
                            composable<Screens.Categories> {
                                CategoriesScreen(
                                    navigateToCategorySearch = navigateToCategorySearch
                                )
                            }
                            composable<Screens.Cart> {
                                CartScreen()
                            }
                        }
//                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier.padding(
                                all = 12.dp
                            )
                        ) {
                            customer.value?.let {
                                BottomBar(
                                    customer = it,
                                    selected = selectedDestination,
                                    onSelect = { destination ->
                                        navController.navigate(destination.screen)
                                        {
                                            launchSingleTop = true
                                            popUpTo<Screens.ProductsOverView> {
                                                saveState = true
                                                inclusive = false
                                            }
                                            restoreState = true
                                        }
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
