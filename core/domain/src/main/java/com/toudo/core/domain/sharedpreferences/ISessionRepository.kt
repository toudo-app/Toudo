package com.toudo.core.domain.sharedpreferences

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import kotlinx.coroutines.flow.StateFlow

interface ISessionRepository {
    val currentUser: StateFlow<BaseUser?>
    suspend fun saveFcmToken(fcmToken: String)
    suspend fun getFcmToken(): DataResult<String>
    suspend fun saveFcmTokenCreatedTimeStamp(dateTimeStamp: Long)
    suspend fun getFcmTokenCreatedTimeStamp(): DataResult<Long>
    suspend fun saveFcmTokenUpdateTimeStamp(dateTimeStamp: Long)
    suspend fun getFcmTokenUpdatedTimeStamp(): DataResult<Long>
    suspend fun getCurrentUser(): DataResult<BaseUser>
    suspend fun setCurrentUser(currentUser: BaseUser?)
    suspend fun setNetworkLastSyncedDateTime(dateTime: Long)
    suspend fun getNetworkLastSyncedDateTime(): DataResult<Long>
    suspend fun clearSharedPrefs()
}