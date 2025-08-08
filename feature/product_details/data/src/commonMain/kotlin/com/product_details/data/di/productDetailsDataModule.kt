package com.product_details.data.di

import com.product_details.data.network.ApiService
import com.product_details.data.repository.ProductDetailsRepoImpl
import com.product_details.domain.repository.ProductDetailsRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun productDetailsDataModule() = module {
    singleOf(::ApiService)
    singleOf(::ProductDetailsRepoImpl).bind<ProductDetailsRepository>()
}