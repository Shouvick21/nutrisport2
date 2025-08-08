package com.nutrisport.ui.di

import com.nutrisport.ui.screen.ProductOverViewViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun productOverViewUiModule() = module {
viewModelOf(::ProductOverViewViewModel)
}