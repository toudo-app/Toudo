package com.toudo.core.data

import android.util.Log
import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.domain.model.Notification
import com.toudo.core.domain.room.IRoomRepository
import com.toudo.core.local.data.room.appointment.AppointmentEntity
import com.toudo.core.local.data.room.appointment.AppointmentEntityDAO
import com.toudo.core.local.data.room.appointment.toAppointment
import com.toudo.core.local.data.room.appointment.toAppointmentEntity
import com.toudo.core.local.data.room.message.MessageEntity
import com.toudo.core.local.data.room.message.MessageEntityDAO
import com.toudo.core.local.data.room.message.toMessage
import com.toudo.core.local.data.room.message.toMessageEntity
import com.toudo.core.local.data.room.notification.NotificationEntity
import com.toudo.core.local.data.room.notification.NotificationEntityDAO
import com.toudo.core.local.data.room.notification.toNotification
import com.toudo.core.local.data.room.notification.toNotificationEntity
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RoomRepositoryImpl @Inject constructor(
    private val appointmentEntityDao: AppointmentEntityDAO,
    private val notificationDataDao: NotificationEntityDAO,
    private val messageDataDao: MessageEntityDAO
): IRoomRepository {

    private val TAG = this::class.java.simpleName

    override suspend fun saveAppointments(appointmentsList: List<Appointment>) = withContext(Dispatchers.IO) {
        try {
            appointmentEntityDao.saveAllAppointments(appointmentsList.map { it.toAppointmentEntity() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "saveAppointments(): unable to save appointment"
            )
        }
    }

    override suspend fun updateAppointmentDetails(appointment: Appointment) = withContext(Dispatchers.IO) {
        try {
            appointmentEntityDao.updateAppointment(appointment.toAppointmentEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "updateAppointmentDetails(): unable to update appointment details"
            )
        }
    }


    override suspend fun retrieveAllAppointments(): DataResult<List<Appointment>> = withContext(Dispatchers.IO) {
        try {
            DataResult.Success(appointmentEntityDao.getAllAppointments().map { it.toAppointment() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "retrieveAllAppointments(): unable to get all appointments list"
            )
            DataResult.Error<List<Appointment>>(exception = e, message = "retrieveAllAppointments(): unable to get all appointments list")
        }
    }

    override suspend fun deleteAppointment(appointment: Appointment) = withContext(Dispatchers.IO) {
        try {
            appointmentEntityDao.deleteAppointment(appointment.toAppointmentEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "deleteAppointment(): unable to delete appointment"
            )
        }
    }

    override suspend fun saveNotifications(notificationsList: List<Notification>) = withContext(Dispatchers.IO) {
        try {
            notificationDataDao.saveAllNotifications(notificationsList.map { it.toNotificationEntity() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "saveNotifications(): unable to save all notifications list"
            )
        }
    }

    override suspend fun updateNotificationDetails(notification: Notification) = withContext(Dispatchers.IO) {
        try {
            notificationDataDao.updateNotification(notification.toNotificationEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "updateNotificationDetails(): unable to update notification details"
            )
        }
    }

    override suspend fun retrieveAllNotifications(): DataResult<List<Notification>> = withContext(Dispatchers.IO) {
        try {
            DataResult.Success(notificationDataDao.getAllNotifications().map { it.toNotification() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "retrieveAllNotifications(): unable to get all notifications List"
            )
            DataResult.Error<List<Notification>>(exception = e, message = "retrieveAllNotifications(): unable to get all notifications List")
        }
    }

    override suspend fun deleteNotification(notification: Notification) = withContext(Dispatchers.IO) {
        try {
            notificationDataDao.deleteNotification(notification.toNotificationEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "deleteNotification(): unable to delete notification details"
            )
        }
    }

    override suspend fun saveInboxMessages(messagesList: List<Message>) = withContext(Dispatchers.IO) {
        try {
            messageDataDao.saveAllMessages(messagesList.map { it.toMessageEntity() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "saveInboxMessages(): unable to save all inbox messages list"
            )
        }
    }

    override suspend fun updateInboxMessageDetails(message: Message) = withContext(Dispatchers.IO) {
        try {
            messageDataDao.updateMessage(message.toMessageEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "updateInboxMessageDetails(): unable to update inbox message details"
            )
        }
    }

    override suspend fun retrieveAllInboxMessages(): DataResult<List<Message>> = withContext(Dispatchers.IO) {
        try {
            DataResult.Success(messageDataDao.getAllMessages().map { it.toMessage() })
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "retrieveAllInboxMessages(): unable to get all inbox messages list"
            )
            DataResult.Error<List<Message>>(exception = e, message = "retrieveAllInboxMessages(): unable to get all inbox messages list")
        }
    }

    override suspend fun deleteInboxMessage(message: Message) = withContext(Dispatchers.IO) {
        try {
            messageDataDao.deleteMessage(message.toMessageEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                type = Log.ERROR,
                exception = e,
                functionMsg = "deleteInboxMessage(): unable to inbox message details"
            )
        }
    }
}