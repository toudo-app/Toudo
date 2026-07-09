package com.toudo.core.local.data.room.notification

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.toudo.core.domain.model.Notification
import com.toudo.core.domain.model.NotificationType

@Entity(tableName = "notifications_table")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    @ColumnInfo(name = "notification_id") val notificationId: String? = null,
    @ColumnInfo(name = "type") val type: String? = null,
    @ColumnInfo(name = "title") val title: String? = null,
    @ColumnInfo(name = "subtitle") val subtitle: String? = null
)

fun NotificationEntity.toNotification(): Notification = Notification(
    type = NotificationType.fromValue(this.type),
    title = this.title,
    subtitle = this.subtitle
)

fun Notification.toNotificationEntity(): NotificationEntity =
    NotificationEntity(
        type = this.type.toString(),
        title = this.title,
        subtitle = this.subtitle

    )
