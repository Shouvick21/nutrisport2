package com.nutrisport.domain.usecases

import com.nutrisport.domain.repository.ManageProductRepository
import dev.gitlive.firebase.storage.File

class UploadImageInStorageUseCase(
    private val productRepository: ManageProductRepository
) {
    suspend operator fun invoke(file: File) : String?{
        return productRepository.uploadImageFile(file)
    }
}