package com.nutrisport.app.domain.usecases

import com.nutrisport.app.domain.Repository.AuthRepository

class GetCurrentUserIdUseCases(
    private val authRepository: AuthRepository,
) {
    operator fun invoke(): String? {
        return authRepository.getCurrentUserId()
    }
}