package com.toudo.feature.auth.domain

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult

interface IFirebaseAuthService {
    suspend fun loginFirebaseUser(email: String, password: String): DataResult<BaseUser>
    suspend fun createNewFirebaseUser(email: String, password: String): DataResult<BaseUser>
}