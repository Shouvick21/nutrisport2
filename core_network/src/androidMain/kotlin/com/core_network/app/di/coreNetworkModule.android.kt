package com.core_network.app.di

import io.ktor.client.engine.okhttp.OkHttp
import org.koin.dsl.module

actual fun networkEngineModule()  = module {
    single { OkHttp.create() }
}