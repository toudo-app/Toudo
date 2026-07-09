package com.toudo.core.network.data.rest

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.domain.model.Notification

interface ICustomerApiService {
    suspend fun getAppointmentsListData(): DataResult<List<Appointment>>
    suspend fun updateAppointmentDetailsData(appointment: Appointment)
    suspend fun getInboxMessagesListData(): DataResult<List<Message>>
    suspend fun updateInboxMessageDetailsData(message: Message)
    suspend fun getNotificationsListData(): DataResult<List<Notification>>
}