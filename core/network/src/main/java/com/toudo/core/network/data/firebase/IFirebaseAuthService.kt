package com.toudo.core.network.data.firebase

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult

interface IFirebaseAuthService {
    suspend fun loginFirebaseUser(email: String, password: String): DataResult<BaseUser>
    suspend fun createNewFirebaseUser(email: String, password: String): DataResult<BaseUser>
}