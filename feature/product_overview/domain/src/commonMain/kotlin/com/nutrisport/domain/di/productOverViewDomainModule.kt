package com.nutrisport.domain.di

import com.nutrisport.domain.usecases.GetDiscountedProductUseCase
import com.nutrisport.domain.usecases.GetNewProductUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun productOverViewDomainModule() = module {
    singleOf(::GetDiscountedProductUseCase)
    singleOf(::GetNewProductUseCase)

}