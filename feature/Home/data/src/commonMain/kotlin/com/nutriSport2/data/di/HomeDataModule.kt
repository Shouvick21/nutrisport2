package com.nutriSport2.data.di

import com.nutriSport2.data.apiService.ApiService
import com.nutriSport2.data.repository.HomeScreenRepoImpl
import com.nutriSport2.domain.repository.HomeScreenRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun  homeDataModule() = module{
    singleOf(::ApiService)
    singleOf(::HomeScreenRepoImpl).bind<HomeScreenRepository>()
}