package com.toudo.core.network.data.rest

import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.domain.model.Notification
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerApiDataService @Inject constructor(
    private val customerAppointmentsRequest: ICustomerAppointmentsApiService,
    private val customerInboxMessagesRequest: ICustomerInboxMessagesApiService,
    private val customerNotificationsRequest: ICustomerNotificationsApiService
) : ICustomerApiService {

    override suspend fun getAppointmentsListData(): DataResult<List<Appointment>> =
        customerAppointmentsRequest.getAppointmentsList()

    override suspend fun updateAppointmentDetailsData(appointment: Appointment) {
        withContext(Dispatchers.IO) {
            customerAppointmentsRequest.updateAppointmentDetails(appointment)
        }
    }

    override suspend fun getInboxMessagesListData(): DataResult<List<Message>> =
        customerInboxMessagesRequest.getInboxMessagesList()

    override suspend fun updateInboxMessageDetailsData(message: Message) {
        customerInboxMessagesRequest.updateInboxMessageDetails(message)
    }

    override suspend fun getNotificationsListData(): DataResult<List<Notification>> =
        customerNotificationsRequest.getNotificationsList()

}