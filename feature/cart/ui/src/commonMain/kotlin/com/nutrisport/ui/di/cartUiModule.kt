package com.nutrisport.ui.di

import com.nutrisport.chheckout.CheckOutViewModel
import com.nutrisport.chheckout.paymentCompleted.PaymentViewModel
import com.nutrisport.ui.screen.CartViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun cartUiModule() = module {
    viewModelOf(::CartViewModel)
    viewModelOf(::CheckOutViewModel)
    viewModelOf(::PaymentViewModel)
}