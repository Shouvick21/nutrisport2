package com.nutrisport.ui.di

import com.nutrisport.ui.ManageProductViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun manageProductUiModule() = module {
    viewModelOf(::ManageProductViewModel)
}