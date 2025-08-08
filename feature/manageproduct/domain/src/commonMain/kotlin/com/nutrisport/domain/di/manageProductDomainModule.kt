package com.nutrisport.domain.di

import com.nutrisport.domain.usecases.CreateProductUseCase
import com.nutrisport.domain.usecases.DeleteImageFromStorageUseCase
import com.nutrisport.domain.usecases.DeleteProductUseCase
import com.nutrisport.domain.usecases.GetSingleProductUseCase
import com.nutrisport.domain.usecases.UpdateProductUseCase
import com.nutrisport.domain.usecases.UploadImageInStorageUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

fun manageProductDomainModule() = module {
    singleOf(::CreateProductUseCase)
    singleOf(::UploadImageInStorageUseCase)
    singleOf(::DeleteImageFromStorageUseCase)
    singleOf(::GetSingleProductUseCase)
    singleOf(::UpdateProductUseCase)
    singleOf(::DeleteProductUseCase)

}