package com.toudo.core.local.data.room

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult

interface IAppointmentsLocalDataSource {
    suspend fun saveAppointmentsList(appointmentsList: List<Appointment>)
    suspend fun getAppointmentsList(): DataResult<List<Appointment>>
    suspend fun updateAppointmentDetails(appointment: Appointment)
}