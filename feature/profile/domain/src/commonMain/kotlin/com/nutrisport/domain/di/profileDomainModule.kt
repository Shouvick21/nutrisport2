package com.nutrisport.domain.di

import com.nutrisport.domain.usecases.UpdateProfileUseCases
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun profileDomainModule() = module {
    singleOf(::UpdateProfileUseCases)
}