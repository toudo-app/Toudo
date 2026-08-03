package com.toudo.core.network.data.rest

import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Notification

interface ICustomerNotificationsApiService {
    //    suspend fun saveNotificationsList(notificationsList: List<Notification>)
    suspend fun getNotificationsList(): DataResult<List<Notification>>
}