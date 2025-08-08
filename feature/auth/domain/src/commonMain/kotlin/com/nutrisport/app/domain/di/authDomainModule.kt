package com.nutrisport.app.domain.di

import com.nutrisport.app.domain.usecases.CreateCustomerUseCase
import com.nutrisport.app.domain.usecases.GetCurrentUserIdUseCases
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun authDomainModule() = module {
    singleOf(::CreateCustomerUseCase)
    singleOf(::GetCurrentUserIdUseCases)
}