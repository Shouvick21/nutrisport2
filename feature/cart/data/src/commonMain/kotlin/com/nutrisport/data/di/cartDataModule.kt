package com.nutrisport.data.di

import com.nutrisport.data.network.CartApiService
import com.nutrisport.data.repository.CartRepoImpl
import com.nutrisport.domain.repository.CartRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun cartDataModule() = module {
singleOf(::CartApiService)
    singleOf(::CartRepoImpl).bind<CartRepository>()
}