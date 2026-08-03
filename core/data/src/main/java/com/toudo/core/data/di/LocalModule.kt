package com.toudo.core.data.di

import com.toudo.core.data.RoomRepositoryImpl
import com.toudo.core.data.SessionRepositoryImpl
import com.toudo.core.domain.room.IRoomRepository
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface LocalModule {

    @Binds
    @Singleton
    fun provideSessionRepository(sessionRepositoryImpl: SessionRepositoryImpl): ISessionRepository

    @Binds
    @Singleton
    fun bindRoomRepository(roomRepositoryImpl: RoomRepositoryImpl): IRoomRepository

}