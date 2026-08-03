package com.toudo.core.domain.usecase

import com.toudo.core.domain.firebase.IUserRepository
import com.toudo.core.domain.model.DataResult
import javax.inject.Inject


class GetUserInfoUseCase @Inject constructor(
    private val userRepository: IUserRepository
){
    suspend operator fun invoke(firebaseUid: String): DataResult<HashMap<String, Any>> =
        userRepository.getUserInfo(firebaseUid)
}