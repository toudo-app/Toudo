package com.toudo.core.local.data.room

import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Notification

interface INotificationsLocalDataSource {
    suspend fun saveNotificationsList(notificationsList: List<Notification>)
    suspend fun updateNotificationDetails(notification: Notification)
    suspend fun retrieveAllNotifications(): DataResult<List<Notification>>
}