package com.di.app

import com.nutrisport.ui.utils.PhotoPicker
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual fun platformModule() = module {
    singleOf(::PhotoPicker)

}