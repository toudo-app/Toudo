package com.toudo.feature.auth.data

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.network.data.firebase.IFirebaseAuthService
import com.toudo.feature.auth.domain.repository.IAuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: IFirebaseAuthService
): IAuthRepository {
    override suspend fun login(email: String, password: String): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            authApi.loginFirebaseUser(email, password)
        }

    override suspend fun createNewUser(email: String, password: String): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            authApi.createNewFirebaseUser(email, password)
        }
}