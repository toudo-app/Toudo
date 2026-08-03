package com.toudo.core.network.data.rest.request

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.AppointmentStatus
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.network.data.rest.ICustomerAppointmentsApiService
import com.toudo.core.network.data.rest.TempDummyApiService
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerAppointmentsRequest @Inject constructor(
    tempDummyApiService: TempDummyApiService
): ICustomerAppointmentsApiService {

    //    suspend fun retrieveAppoinmentsListData(documentId: String): HashMap<String, Any> {
    override suspend fun getAppointmentsList(): DataResult<List<Appointment>> {
        val result = CompletableDeferred<DataResult<List<Appointment>>>()

        withContext(Dispatchers.IO) {
            //TODO: Make network call. for now hardcoding values
            result.complete(DataResult.Success(appointmentList))
        }

        return result.await()
    }

    override suspend fun retrieveAllAppointments(): DataResult<List<Appointment>> {
        TODO("Not yet implemented")
    }

    override suspend fun updateAppointmentDetails(appointment: Appointment): DataResult<Boolean> {
        TODO("Not yet implemented")
    }

    // dummy data for testing
    private val appointmentList = arrayListOf<Appointment>().apply {
        add(
            Appointment("Dr. Naruto Uzumaki",
                AppointmentStatus.APPT_ADDITIONAL_APPOINTMENT_REQUIRED,
                BaseUser("09-13-2024 10:00"),
                BaseUser("1280 Izanami Street, Tokyo, Japan")/*,
                "Hinata Hyuuga"*/)
        )
        add(
            Appointment("Dr. Leon Simmons",
                AppointmentStatus.APPT_STATUS_CANCELLED,
                BaseUser("09-17-2024 09:00"),
                    BaseUser("82-800 project wats, Compton, Ontario")/*,
                "Wendy Bucket"*/)
        )
        add(
            Appointment("Dr. Franklin Saint",
                AppointmentStatus.APPT_AWAITING_CONFIRMATION_FROM_MERCHANT,
                BaseUser("10-07-2024 11:00"),
                    BaseUser("80 crenshaw blvd, Compton, Ontario")/*,
                "Veronique Turner"*/)
        )
        add(
            Appointment("Dr. Avon Barksdale",
                AppointmentStatus.APPT_IN_PROGRESS,
                BaseUser("10-19-2024 10:00"),
                    BaseUser("1280 Center Street, Baltimore, Maryland")/*,
                "Dierdre Kresson"*/)
        )
        add(
            Appointment("Dr. Tony Soprano",
                AppointmentStatus.APPT_CONCLUDED,
                BaseUser("11-11-2024 13:00"),
                    BaseUser("14 aspen drive, North Caldwell, New Jersey ")/*,
                "Carmella Soprano"*/)
        )
    }

}