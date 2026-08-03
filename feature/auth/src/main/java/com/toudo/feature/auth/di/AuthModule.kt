package com.toudo.feature.auth.di

import com.toudo.feature.auth.data.AuthRepositoryImpl
import com.toudo.feature.auth.data.FirebaseAuthServiceImpl
import com.toudo.feature.auth.domain.IAuthRepository
import com.toudo.feature.auth.domain.IFirebaseAuthService
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface AuthModule {

    @Binds
    @Singleton
    fun bindFirebaseAuthService(firebaseAuthServiceImpl: FirebaseAuthServiceImpl): IFirebaseAuthService

    @Binds
    @Singleton
    fun bindAuthRepository(
        authRepository: AuthRepositoryImpl
    ): IAuthRepository
}