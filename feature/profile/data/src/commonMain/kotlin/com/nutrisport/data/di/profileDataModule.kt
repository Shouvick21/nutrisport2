package com.nutrisport.data.di

import com.nutrisport.data.ApiService
import com.nutrisport.data.repository.ProfileRepoImpl
import com.nutrisport.domain.repository.ProfileRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun profileDataModule() = module {
    singleOf(::ApiService)
    singleOf(::ProfileRepoImpl).bind<ProfileRepository>()
}