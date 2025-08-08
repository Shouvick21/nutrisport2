package com.product_details.domain.di

import com.product_details.domain.usecases.AddToCartUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun productDetailsDomainModule() = module {
    singleOf(::AddToCartUseCase)
}