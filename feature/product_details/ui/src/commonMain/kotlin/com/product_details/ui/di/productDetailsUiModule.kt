package com.product_details.ui.di

import com.product_details.ui.screens.ProductDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun productDetailsUiModule() = module {
    viewModelOf(::ProductDetailsViewModel)
}