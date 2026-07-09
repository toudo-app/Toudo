package com.toudo.core.local.data.room.notification

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface NotificationEntityDAO {
    @Query("SELECT * FROM notifications_table")
    suspend fun getAllNotifications(): List<NotificationEntity>

    @Insert
    suspend fun saveNotification(notification: NotificationEntity)

    @Update
    suspend fun updateNotification(notification: NotificationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAllNotifications(notifications: List<NotificationEntity>)

    @Delete
    suspend fun deleteNotification(notification: NotificationEntity)
}