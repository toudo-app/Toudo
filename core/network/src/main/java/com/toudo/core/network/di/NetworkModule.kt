package com.toudo.core.network.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.Strictness
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.network.data.FcmTokenManagerImpl
import com.toudo.core.network.data.firebase.FirestoreDataServiceImpl
import com.toudo.core.network.data.firebase.FirestoreUserServiceImpl
import com.toudo.core.network.data.firebase.IFirestoreDataService
import com.toudo.core.network.data.firebase.IFirestoreUserService
import com.toudo.core.network.data.model.NetworkConstants
import com.toudo.core.network.data.rest.TempDummyApiService
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {

    companion object {
        @Provides
        @Singleton
        fun provideGson(): Gson =
            GsonBuilder()
                .setStrictness(Strictness.LENIENT)
                .create()

        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient =
            OkHttpClient.Builder()  //TODO: add network interceptors
                .build()

        @Provides
        @Singleton
        fun provideUserApiRetrofitObject(): Retrofit =
            Retrofit.Builder()
                .baseUrl(NetworkConstants.API_BASE_URL_PLACEHOLDER)     //TODO: replace with actual api url. temp placeholder for now
                .client(provideOkHttpClient())
                .addConverterFactory(GsonConverterFactory.create(provideGson()))
                .build()

        @Provides
        @Singleton
        fun provideUserApiService(): TempDummyApiService =
            provideUserApiRetrofitObject().create(TempDummyApiService::class.java)
    }

    @Binds
    @Singleton
    abstract fun bindFcmTokenManager(fcmTokenManager: FcmTokenManagerImpl): IFcmTokenManager

    @Binds
    @Singleton
    abstract fun bindFirestoreUserService(firestoreUserServiceImpl: FirestoreUserServiceImpl): IFirestoreUserService

    @Binds
    @Singleton
    abstract fun bindFirestoreDataApiService(firestoreDataApiImpl: FirestoreDataServiceImpl): IFirestoreDataService
}