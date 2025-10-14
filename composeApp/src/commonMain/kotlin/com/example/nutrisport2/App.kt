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
import dev.gitlive.firebase.remoteconfig.remoteConfig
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
    var locationBtnEnable by remember { mutableStateOf(true) }


    LaunchedEffect(Unit) {
        GoogleAuthProvider.create(credentials = GoogleAuthCredentials(serverId = Constants.FIREBASE_WEB_CLIENT_ID))
        getCurrentUserId()?.let {
            startScreen = Screens.HomeGraph
        }
        appReady = true
        loadRemoteConfig()
        locationBtnEnable = loadRemoteConfigIsLocationBtnEnable()

    }
    AnimatedVisibility(
        modifier = Modifier.fillMaxSize(),
        visible = appReady
    ) {
        SetupNavigationGraph(
            startDestination = startScreen,
            locationBtnEnable = locationBtnEnable
        )
    }
}


@Composable
fun SetupNavigationGraph(
    startDestination: Screens,
    locationBtnEnable: Boolean
) {
    val navController = rememberNavController()
    val transition = remember { NavigationTransition() }


    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {
        composable<Screens.Auth>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
            AuthScreen(
                navigateToHome = {
                    navController.navigate(Screens.HomeGraph) {
                        popUpTo<Screens.Auth> { inclusive = true }
                    }
                }
            )
        }
        composable<Screens.HomeGraph>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
            HomeScreen(
                locationBtnEnable = locationBtnEnable,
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
        composable<Screens.Details>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
            val id = it.toRoute<Screens.ManageProduct>().id
            ProductDetailsScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }

        composable<Screens.Profile>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
            ProfileScreen {
                navController.navigateUp()
            }
        }

        composable<Screens.AdminPanel>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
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

        composable<Screens.ManageProduct>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
            val id = it.toRoute<Screens.ManageProduct>().id
            ManageProductScreen(
                id = id,
                navigateBack = {
                    navController.navigateUp()
                },
                previousScreenRefresh = {
                    navController.previousBackStackEntry?.savedStateHandle?.getMutableStateFlow(
                        "isRefreshNeeded",
                        false
                    )
                        ?.value = true

                    navController.navigateUp()
                }

            )
        }
        composable<Screens.CategorySearch>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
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
        composable<Screens.CheckOut>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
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
        composable<Screens.PaymentCompleted>(
            enterTransition = transition.enter,
            exitTransition = transition.exit,
            popEnterTransition = transition.popEnter,
            popExitTransition = transition.popExit
        ) {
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

suspend fun loadRemoteConfig() {
    val config = Firebase.remoteConfig
    config.fetchAndActivate()
    val isForceUpdateEnable = config.getValue("isForceUpdateEnable").asBoolean()
    println("isForceUpdateEnable -> $isForceUpdateEnable")
}

suspend fun loadRemoteConfigIsLocationBtnEnable(): Boolean {
    val config = Firebase.remoteConfig
    config.fetchAndActivate()
    val isLocationBtnEnable = config.getValue("isForceUpdateEnable").asBoolean()
    println("isLocationBtnEnable -> $isLocationBtnEnable")
    return isLocationBtnEnable
}

