package com.toudo.core.domain.usecase

import com.toudo.core.domain.firebase.IUserRepository
import com.toudo.core.domain.model.DataResult
import javax.inject.Inject

class EditUserInfoUseCase @Inject constructor(
    private val userRepository: IUserRepository
) {
    suspend operator fun invoke(firebaseUid: String, userDataMap: HashMap<String, Any>): DataResult<Boolean> =
        userRepository.editUserInfo(firebaseUid, userDataMap)
}