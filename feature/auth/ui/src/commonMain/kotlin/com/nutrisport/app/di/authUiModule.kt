package com.nutrisport.app.di

import com.nutrisport.app.screen.AuthViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


fun authUiModule() = module {
    viewModelOf(::AuthViewModel)
}