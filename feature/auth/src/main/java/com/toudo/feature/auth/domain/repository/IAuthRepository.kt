package com.toudo.feature.auth.domain.repository

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult

interface IAuthRepository {
    suspend fun login(email: String, password: String): DataResult<BaseUser>
    suspend fun createNewUser(email: String, password: String): DataResult<BaseUser>
}