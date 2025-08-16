package com.nutrisport.domain.di

import com.nutrisport.domain.usecases.CreateOrderItemsUseCase
import com.nutrisport.domain.usecases.DeleteCartItemUseCase
import com.nutrisport.domain.usecases.GetAllCartProductUseCase
import com.nutrisport.domain.usecases.GetPaypalApiToken
import com.nutrisport.domain.usecases.UpdateItemQuantityUseCase
import com.nutrisport.domain.usecases.UpdateProductUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun cartDomainModule() = module {
    singleOf(::GetAllCartProductUseCase)
    singleOf(::DeleteCartItemUseCase)
    singleOf(::UpdateItemQuantityUseCase)
    singleOf(::CreateOrderItemsUseCase)
    singleOf(::GetPaypalApiToken)
}