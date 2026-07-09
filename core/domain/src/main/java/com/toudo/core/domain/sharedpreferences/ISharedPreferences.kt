package com.toudo.core.domain.sharedpreferences

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult

interface ISharedPreferences {
    suspend fun saveFcmToken(fcmToken: String)
    suspend fun getFcmToken(): DataResult<String>
    suspend fun saveFcmTokenCreatedTimeStamp(dateTimeStamp: Long)
    suspend fun getFcmTokenCreatedTimeStamp(): DataResult<Long>
    suspend fun saveFcmTokenUpdateTimeStamp(dateTimeStamp: Long)
    suspend fun getFcmTokenUpdatedTimeStamp(): DataResult<Long>
    suspend fun getCurrentUser(): DataResult<BaseUser>
    suspend fun setCurrentUser(currentUser: BaseUser?)
    suspend fun setNetworkLastSyncedDateTimeWithLocal(dateTime: Long)
    suspend fun getNetworkLastSyncedDateTimeWithLocal(): DataResult<Long>
    suspend fun clearSharedPrefs()
}