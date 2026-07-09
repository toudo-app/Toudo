package com.toudo.core.domain.room

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.domain.model.Notification

interface IRoomRepository {
    // Room Database functions
    suspend fun saveAppointments(appointmentsList: List<Appointment>)
    suspend fun updateAppointmentDetails(appointment: Appointment)
    suspend fun retrieveAllAppointments(): DataResult<List<Appointment>>
    suspend fun deleteAppointment(appointment: Appointment)
    suspend fun saveNotifications(notificationsList: List<Notification>)
    suspend fun updateNotificationDetails(notification: Notification)
    suspend fun retrieveAllNotifications(): DataResult<List<Notification>>
    suspend fun deleteNotification(notification: Notification)
    suspend fun saveInboxMessages(messagesList: List<Message>)
    suspend fun updateInboxMessageDetails(message: Message)
    suspend fun retrieveAllInboxMessages(): DataResult<List<Message>>
    suspend fun deleteInboxMessage(message: Message)

}