package com.nutrisport.data.di

import com.nutrisport.data.network.ApiService
import com.nutrisport.data.repository.AdminPanelRepoImpl
import com.nutrisport.domain.repository.AdminPanelRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun adminPanelDataModule() = module {
    singleOf(::ApiService)
    singleOf(::AdminPanelRepoImpl).bind<AdminPanelRepository>()

}