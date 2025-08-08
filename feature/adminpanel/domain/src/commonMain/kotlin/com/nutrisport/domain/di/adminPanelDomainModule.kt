package com.nutrisport.domain.di

import com.nutrisport.domain.usecases.GetTenProductUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun adminPanelDomainModule() = module {
    singleOf(::GetTenProductUseCase)
}