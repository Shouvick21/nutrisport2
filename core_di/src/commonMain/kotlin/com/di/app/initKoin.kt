package com.di.app

import com.core_network.app.di.coreNetworkModule
import com.core_network.app.di.networkEngineModule
import com.nutriSport2.data.di.homeDataModule
import com.nutriSport2.domain.di.homeDomainModule
import com.nutriSport2.ui.di.homeUiModule
import com.nutrisport.app.data.di.authDataProvider
import com.nutrisport.app.di.authUiModule
import com.nutrisport.app.domain.di.authDomainModule
import com.nutrisport.data.di.adminPanelDataModule
import com.nutrisport.data.di.cartDataModule
import com.nutrisport.data.di.manageProductDataModule
import com.nutrisport.data.di.profileDataModule
import com.nutrisport.domain.di.adminPanelDomainModule
import com.nutrisport.domain.di.cartDomainModule
import com.nutrisport.domain.di.manageProductDomainModule
import com.nutrisport.domain.di.productOverViewDomainModule
import com.nutrisport.domain.di.profileDomainModule
import com.nutrisport.ui.di.adminPanelUiModule
import com.nutrisport.ui.di.cartUiModule
import com.nutrisport.ui.di.manageProductUiModule
import com.nutrisport.ui.di.productOverViewUiModule
import com.nutrisport.ui.di.profileUiModule
import com.product_details.data.di.productDetailsDataModule
import com.product_details.domain.di.productDetailsDomainModule
import com.product_details.ui.di.productDetailsUiModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module


expect fun platformModule(): Module
fun initKoin(
    config: (KoinApplication.() -> Unit)? = null
) {
    startKoin {
        config?.invoke(this)
        modules(
            platformModule(),
            networkEngineModule(),
            coreNetworkModule(),
            // auth module
            authDataProvider(), authDomainModule(), authUiModule(),
            // home module
            homeDataModule(), homeDomainModule(), homeUiModule(),

            // profile
            profileDataModule(), profileDomainModule(), profileUiModule(),

            // manageProduct
            manageProductDataModule(), manageProductDomainModule(), manageProductUiModule(),

            // adminPanel
            adminPanelDataModule(), adminPanelDomainModule(), adminPanelUiModule(),

            // product overview
            productOverViewDomainModule(), productOverViewUiModule(),

            // details
            productDetailsDataModule(), productDetailsDomainModule(), productDetailsUiModule(),

            // cart

            cartDataModule(), cartDomainModule(), cartUiModule()
        )
    }
}