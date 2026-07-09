package com.toudo.core.local.data.room

import android.util.Log
import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.AppointmentStatus
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.domain.model.Notification
import com.toudo.core.domain.model.NotificationType
import com.toudo.core.local.data.room.appointment.AppointmentEntity
import com.toudo.core.local.data.room.appointment.toAppointmentEntity
import com.toudo.core.local.data.room.message.MessageEntity
import com.toudo.core.local.data.room.message.toMessageEntity
import com.toudo.core.local.data.room.notification.NotificationEntity
import com.toudo.core.local.data.room.notification.toNotificationEntity
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
// TODO: is there an interface missing for local User objects. UserEntity 
class ToudoRoomDBRepository @Inject constructor(
    private val toudoRoomDB: ToudoRoomDB
): IAppointmentsLocalDataSource,
    INotificationsLocalDataSource,
    IMessagesLocalDataSource,
    IUserLocalDataSource {

    private val TAG = this::class.java.simpleName

    override suspend fun saveAppointmentsList(appointmentsList: List<Appointment>) = withContext(Dispatchers.IO) {
        val appointmentsEntityList = mutableListOf<AppointmentEntity>()
        //TODO: Hardcoding for now. NEED to update this value with uid provided by REST API
        var uid = 1
        appointmentsList.forEach { appt ->
            appointmentsEntityList.add(
                AppointmentEntity(
                    uid = uid,
                    appointmentId = appt.appointmentId,
//                primaryResourceName = appt.primaryResourceName,
                    appointmentStatus = appt.appointmentStatus?.value,
//                scheduledDateTime = appt.scheduledDateTime,
//                location = appt.location,
//                careGiverName = appt.careGiverName,
//                isFavourite = appt.isFavourite
                )
            )
            uid++
        }
        try {
            toudoRoomDB
                .appointmentsEntityDAO()
                .saveAllAppointments(appointmentsEntityList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "saveAppointmentsList(): unable to save all appointments list",
                exception = e,
                type = Log.ERROR
            )
        }
    }

    override suspend fun updateAppointmentDetails(appointment: Appointment) {
        try {
            toudoRoomDB
                .appointmentsEntityDAO()
                .updateAppointment(appointment.toAppointmentEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                TAG,
                functionMsg = "updateAppointmentDetails(): unable to update appointment details",
                exception = e,
                type = Log.ERROR
            )
        }
    }

    override suspend fun getAppointmentsList(): DataResult<List<Appointment>> = withContext(Dispatchers.IO) {
        val appointmentsList = mutableListOf<Appointment>()
        return@withContext try {
            toudoRoomDB
                .appointmentsEntityDAO()
                .getAllAppointments()
                .forEach { appt ->
                    appointmentsList.add(
                        Appointment(
                            appointmentId = appt.appointmentId,
//                            primaryResourceName = appt.primaryResourceName,
                            appointmentStatus = AppointmentStatus.fromValue(appt.appointmentStatus),
//                            scheduledDateTime = appt.scheduledDateTime,
//                            location = appt.location,
//                            careGiverName = appt.careGiverName,
//                            isFavourite = appt.isFavourite
                        )
                    )
                }
            DataResult.Success(appointmentsList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "getAppointmentsList(): unable to retrieve all appointments list",
                exception = e,
                type = Log.ERROR
            )
            DataResult.Error<List<Appointment>>(exception = e, message = "getAppointmentsList(): unable to retrieve all appointments list")
        }
    }

    override suspend fun saveNotificationsList(notificationsList: List<Notification>) = withContext(Dispatchers.IO) {
        val notificationsEntityList = mutableListOf<NotificationEntity>()
        //TODO: Hardcoding for now. NEED to update this value with uid provided by REST API
        var uid = 1
        notificationsList.forEach { notif ->
            notificationsEntityList.add(
                NotificationEntity(
                    uid = uid,
                    type = notif.type?.value,
                    title = notif.title,
                    subtitle = notif.subtitle
                )
            )
            uid++
        }
        try {
            toudoRoomDB
                .notificationsEntityDAO()
                .saveAllNotifications(notificationsEntityList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "saveNotificationsList(): unable to save notifications list",
                exception = e,
                type = Log.ERROR
            )
        }
    }

    override suspend fun updateNotificationDetails(notification: Notification) = withContext(Dispatchers.IO) {
        try {
            toudoRoomDB
                .notificationsEntityDAO()
                .updateNotification(notification.toNotificationEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "updateNotificationDetails(): unable to update notification details",
                exception = e,
                type = Log.ERROR
            )
        }
    }

    override suspend fun retrieveAllNotifications(): DataResult<List<Notification>> = withContext(Dispatchers.IO) {
        val notificationList = mutableListOf<Notification>()
        return@withContext try {
            toudoRoomDB
                .notificationsEntityDAO()
                .getAllNotifications()
                .forEach { notif ->
                    notificationList.add(Notification(
                        type = NotificationType.fromValue(notif.type),
                        title = notif.title,
                        subtitle = notif.subtitle
                    ))
                }
            DataResult.Success(notificationList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "retrieveAllInboxMessages(): unable to retrieve all inbox messages",
                exception = e,
                type = Log.ERROR
            )
            DataResult.Error<List<Notification>>(exception = e, message = "retrieveAllNotifications(): unable to retrieve all notifications")
        }
    }

    override suspend fun saveInboxMessages(messagesList: List<Message>) = withContext(Dispatchers.IO) {
        val messagesEntityList = mutableListOf<MessageEntity>()
        //TODO: Hardcoding for now. NEED to update this value with uid provided by REST API
        var uid = 1
        messagesList.forEach { msg ->
            messagesEntityList.add(
                MessageEntity(
                    uid = uid,
//                sender = msg.sender,
                    subject = msg.subject,
//                messageSentTimeStamp = msg.messageSentTimeStamp,
                    messageContent = msg.messageContent
                )
            )
            uid++
        }
        try {
            toudoRoomDB
                .messageEntityDAO()
                .saveAllMessages(messagesEntityList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "saveInboxMessages(): unable to save inbox message details",
                exception = e,
                type = Log.ERROR
            )
        }
    }

    override suspend fun updateInboxMessageDetails(message: Message) = withContext(Dispatchers.IO) {
        try {
            toudoRoomDB
                .messageEntityDAO()
                .updateMessage(message.toMessageEntity())
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "updateInboxMessageDetails(): unable to update inbox message details",
                exception = e,
                type = Log.ERROR
            )
        }
    }


    override suspend fun retrieveAllInboxMessages(): DataResult<List<Message>> = withContext(Dispatchers.IO) {
        val messagesList = mutableListOf<Message>()
        return@withContext try {
            toudoRoomDB
                .messageEntityDAO()
                .getAllMessages()
                .forEach { msg ->
                    messagesList.add(Message(
//                        sender = msg.sender,
                        subject = msg.subject,
//                        messageSentTimeStamp = msg.messageSentTimeStamp,
                        messageContent = msg.messageContent
                    ))
                }
            DataResult.Success(messagesList)
        } catch (e: Exception) {
            logAndroidEvent(
                tag = TAG,
                functionMsg = "retrieveAllInboxMessages(): unable to retrieve all inbox messages",
                exception = e,
                type = Log.ERROR
            )
            DataResult.Error<List<Message>>(exception = e, message = "$TAG::retrieveAllInboxMessages(): unable to retrieve all inbox messages")
        }
    }

    override suspend fun saveUsersList(notificationsList: List<BaseUser>) {
        TODO("Not yet implemented")
    }

    override suspend fun updateUserDetails(notification: BaseUser) {
        TODO("Not yet implemented")
    }

    override suspend fun retrieveAllUsers(): DataResult<List<BaseUser>> {
        TODO("Not yet implemented")
    }
}