package com.example.nutrisport2

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mmk.kmpauth.google.GoogleAuthCredentials
import com.mmk.kmpauth.google.GoogleAuthProvider
import com.nutriSport2.ui.CategoriesScreen
import com.nutriSport2.ui.CategorySearchScreen
import com.nutriSport2.ui.HomeScreen
import com.nutrisport.app.screen.AuthScreen
import com.nutrisport.app.shared.Constants
import com.nutrisport.app.shared.domain.ProductCategory
import com.nutrisport.chheckout.CheckoutScreen
import com.nutrisport.chheckout.paymentCompleted.PaymentCompletedScreen
import com.nutrisport.ui.AdminPanelScreen
import com.nutrisport.ui.ManageProductScreen
import com.nutrisport.ui.ProfileScreen
import com.nutrisport2.ui.Screens
import com.product_details.ui.screens.ProductDetailsScreen
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.text.category

@Composable
@Preview()
fun App() {
    var appReady by remember { mutableStateOf(false) }
    fun getCurrentUserId(): String? {
        return Firebase.auth.currentUser?.uid
    }

    var startScreen by remember { mutableStateOf<Screens>(Screens.Auth) }

    LaunchedEffect(Unit) {
        GoogleAuthProvider.create(credentials = GoogleAuthCredentials(serverId = Constants.FIREBASE_WEB_CLIENT_ID))
        getCurrentUserId()?.let {
            startScreen = Screens.HomeGraph
        }
        appReady = true

    }
    AnimatedVisibility(
        modifier = Modifier.fillMaxSize(),
        visible = appReady
    ) {
        SetupNavigationGraph(
            startDestination = startScreen
        )
    }
}


@Composable
fun SetupNavigationGraph(
    startDestination: Screens
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<Screens.Auth> {
            AuthScreen(
                navigateToHome = {
                    navController.navigate(Screens.HomeGraph) {
                        popUpTo<Screens.Auth> { inclusive = true }
                    }
                }
            )
        }
        composable<Screens.HomeGraph> {
            HomeScreen(
                navigateToAuth = {
                    navController.navigate(Screens.Auth) {
                        popUpTo<Screens.Auth> { inclusive = true }
                        launchSingleTop = true
                    }
                },
                navigateToProfile = {
                    navController.navigate(Screens.Profile)
                },
                navigateToDetails = { id ->
                    navController.navigate(Screens.Details(id))
                },
                navigateToAdminPanel = {
                    navController.navigate(Screens.AdminPanel)
                },
                navigateToCategorySearch = {
                    navController.navigate(Screens.CategorySearch(it))
                },
                navigateToCheckOutScreen = {
                    navController.navigate(Screens.CheckOut(it))

                }
            )
        }
        composable<Screens.Details> {
            val id = it.toRoute<Screens.ManageProduct>().id
            ProductDetailsScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        composable<Screens.Profile> {
            ProfileScreen {
                navController.navigateUp()
            }
        }

        composable<Screens.AdminPanel> {
            AdminPanelScreen(
                navController = navController,
                navigateBack = {
                    navController.navigateUp()

                },
                navigateToManageProduct = {
                    navController.navigate(Screens.ManageProduct(it))
                }
            )
        }

        composable<Screens.ManageProduct> {
            val id = it.toRoute<Screens.ManageProduct>().id
            ManageProductScreen(
                id = id,
                navigateBack = {
                    navController.navigateUp()
                },
                previousScreenRefresh = {
//                    navController.previousBackStackEntry
//                        ?.savedStateHandle
//                        ?.set("isRefreshNeeded",true)
                    navController.previousBackStackEntry?.savedStateHandle?.getMutableStateFlow(
                        "isRefreshNeeded",
                        false
                    )
                        ?.value = true

                    navController.navigateUp()
                }

            )
        }
        composable<Screens.CategorySearch> {
            val category = ProductCategory.valueOf(it.toRoute<Screens.CategorySearch>().category)
            CategorySearchScreen(
                category = category,
                navigateToDetails = {
                    navController.navigate(Screens.Details(it))
                },
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }
        composable<Screens.CheckOut> {
            val totalAmount = it.toRoute<Screens.CheckOut>().totalAmount
            CheckoutScreen(
                totalAmount = totalAmount.toDoubleOrNull() ?: 0.00,
                navigateBack = {
                    navController.navigateUp()
                },
                navigateToPaymentCompleted = { isSuccess, error ->
                    navController.navigate(Screens.PaymentCompleted(isSuccess, error))
                }
            )
        }
        composable<Screens.PaymentCompleted> {
            val isSuccess = it.toRoute<Screens.PaymentCompleted>().isSuccess
            val isFailer = it.toRoute<Screens.PaymentCompleted>().isFailer
            PaymentCompletedScreen(
                navigateBack = {
                    navController.navigate(Screens.HomeGraph) {
                        launchSingleTop = true
                        popUpTo<Screens.HomeGraph> { inclusive = false }
                    }
                }
            )
        }
    }
}

