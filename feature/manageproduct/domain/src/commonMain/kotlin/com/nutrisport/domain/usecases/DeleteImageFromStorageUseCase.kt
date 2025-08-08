package com.nutrisport.domain.usecases

import com.nutrisport.domain.repository.ManageProductRepository

class DeleteImageFromStorageUseCase(
    private val productRepository: ManageProductRepository
) {
    suspend operator fun invoke(
        downloadUrl: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        productRepository.deleteImageFile(
            downloadUrl = downloadUrl,
            onSuccess = onSuccess,
            onError = onError
        )
    }

}