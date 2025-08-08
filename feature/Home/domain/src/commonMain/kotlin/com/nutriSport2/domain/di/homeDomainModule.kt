package com.nutriSport2.domain.di

import com.nutriSport2.domain.usecases.GetUserDetailsUseCases
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun homeDomainModule() = module {
    singleOf(::GetUserDetailsUseCases)
}