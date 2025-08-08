package com.nutrisport.ui.di

import com.nutrisport.ui.AdminPanelViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun adminPanelUiModule() = module {
    viewModelOf(::AdminPanelViewModel)
}