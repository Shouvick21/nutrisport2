package com.nutrisport.data.di

import com.nutrisport.data.apiService.ApiService
import com.nutrisport.data.repository.ManageProductRepoImpl
import com.nutrisport.domain.repository.ManageProductRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun manageProductDataModule() = module {
    singleOf(::ApiService)
    singleOf(::ManageProductRepoImpl).bind<ManageProductRepository>()
}