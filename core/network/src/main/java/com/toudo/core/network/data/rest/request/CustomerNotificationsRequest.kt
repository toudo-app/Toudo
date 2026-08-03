package com.toudo.core.network.data.rest.request

import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Notification
import com.toudo.core.domain.model.NotificationType
import com.toudo.core.network.data.rest.ICustomerNotificationsApiService
import com.toudo.core.network.data.rest.TempDummyApiService
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerNotificationsRequest @Inject constructor(
    tempDummyApiService: TempDummyApiService
): ICustomerNotificationsApiService {

    //    suspend fun retrieveNotificationsListData(documentId: String): HashMap<String, Any> {
    override suspend fun getNotificationsList(): DataResult<List<Notification>> {
        val result = CompletableDeferred<DataResult<List<Notification>>>()
        withContext(Dispatchers.IO) {
            //TODO: connect network call. Temp hard code for now
            result.complete(DataResult.Success(notificationList))
        }
        return result.await()
    }

    private val notificationList = arrayListOf<Notification>().apply {
        add(
            Notification(
                NotificationType.NEW_MESSAGE,
                NotificationType.NEW_MESSAGE.value,
                "New message from Dr. Naruto Uzumaki")
        )
        add(
            Notification(NotificationType.APPOINTMENT_REQUEST,
                NotificationType.APPOINTMENT_REQUEST.value,
                "Appointment Request from Dr. Leon Simmons")
        )
        add(
            Notification(NotificationType.MESSAGE_RESPONSE,
                NotificationType.MESSAGE_RESPONSE.value,
                "Response from Dr. Franklin Saint")
        )
        add(
            Notification(NotificationType.MESSAGE_RESPONSE,
                NotificationType.MESSAGE_RESPONSE.value,
                "Response from Dr. Avon Barksdale")
        )
        add(
            Notification(NotificationType.APPOINTMENT_UPDATE,
                NotificationType.APPOINTMENT_UPDATE.value,
                "Appointment Date Changed with Dr. Tony Soprano")
        )
    }

}