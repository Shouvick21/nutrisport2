package com.nutriSport2.ui.di

import com.nutriSport2.ui.CategorySearchViewModel
import com.nutriSport2.ui.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun homeUiModule() = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::CategorySearchViewModel)
}