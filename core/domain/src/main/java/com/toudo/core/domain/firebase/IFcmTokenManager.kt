package com.toudo.core.domain.firebase

interface IFcmTokenManager {
    fun saveLocalFcmToken(token: String)
    fun getLocalFcmToken(): String?
    suspend fun requestFreshFirebaseMessagingToken(): String?
    fun saveFcmTokenUpdatedTimeStamp(timeStamp: Long)
    fun getFcmTokenUpdatedTimeStamp(): Long?
    fun sendRegistrationToServer(token: String, timeStamp: Long)
    fun saveTokenToLocal(token: String, timeStamp: Long)
    fun updateFCMTokenTimeStamp()
}