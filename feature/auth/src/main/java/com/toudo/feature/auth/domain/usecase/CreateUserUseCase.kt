package com.toudo.feature.auth.domain.usecase

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.feature.auth.domain.repository.IAuthRepository
import javax.inject.Inject
import javax.inject.Singleton

class CreateUserUseCase @Inject constructor(
    private val authRepository: IAuthRepository
) {
    suspend operator fun invoke(email: String, password: String): DataResult<BaseUser> =
        authRepository.createNewUser(email, password)
}