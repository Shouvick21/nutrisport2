package com.core_network.app.di

import com.core_network.app.HttpClientFactory
import io.ktor.client.HttpClient
import org.koin.core.module.Module
import org.koin.dsl.module

expect fun networkEngineModule() : Module

fun coreNetworkModule() = module {
    single { HttpClientFactory.create(get()) }
}