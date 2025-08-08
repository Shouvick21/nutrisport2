package com.nutrisport.app.data.di

import com.core_network.app.HttpClientFactory
import com.nutrisport.app.data.apiSevvice.ApiService
import com.nutrisport.app.data.repoImpl.AuthRepoImpl
import com.nutrisport.app.domain.Repository.AuthRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun authDataProvider() = module {
    single { ApiService(httpClient = HttpClientFactory.create(get())) }
    singleOf(::AuthRepoImpl).bind<AuthRepository>()
}