package com.nutrisport.ui.di

import com.nutrisport.ui.ProfileViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun profileUiModule() = module {
    viewModelOf(::ProfileViewModel)
}