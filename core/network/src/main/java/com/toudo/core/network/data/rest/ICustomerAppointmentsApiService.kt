package com.toudo.core.network.data.rest

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult

interface ICustomerAppointmentsApiService {
    suspend fun getAppointmentsList(): DataResult<List<Appointment>>
    suspend fun retrieveAllAppointments(): DataResult<List<Appointment>>
    suspend fun updateAppointmentDetails(appointment: Appointment): DataResult<Boolean>
}