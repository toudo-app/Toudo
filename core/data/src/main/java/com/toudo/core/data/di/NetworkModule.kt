package com.toudo.core.data.di

import com.toudo.core.data.UserApiRepositoryImpl
import com.toudo.core.domain.firebase.IUserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface NetworkModule {

    @Binds
    @Singleton
    fun bindUserApiRepository(userApiRepositoryImpl: UserApiRepositoryImpl): IUserRepository

}