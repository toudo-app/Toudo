package com.toudo.core.network.data.rest.request

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message
import com.toudo.core.network.data.rest.ICustomerInboxMessagesApiService
import com.toudo.core.network.data.rest.TempDummyApiService
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerInboxMessagesRequest@Inject constructor(
    tempDummyApiService: TempDummyApiService
): ICustomerInboxMessagesApiService {
    override suspend fun saveInboxMessages(messagesList: List<Message>) {
        TODO("Not yet implemented")
    }

    //    suspend fun retrieveInboxMessagesListData(documentId: String): HashMap<String, Any> {
    override suspend fun getInboxMessagesList(): DataResult<List<Message>> {
        val result = CompletableDeferred<DataResult<List<Message>>>()
        withContext(Dispatchers.IO) {
            //TODO: connect network call. temporarily hard code for now
            result.complete(DataResult.Success(messageList))
        }
        return result.await()
    }

    override suspend fun updateInboxMessageDetails(message: Message) {
        TODO("Not yet implemented")
    }

    private val messageList = arrayListOf<Message>().apply {
        add(
            Message(BaseUser(firstName = "Dr. Naruto Uzumaki"),
                "Appointment visit request",
//                "09-13-2024 10:00",
                8923498724L,
                "X-ray required for upper abdomen. Physician is awaiting results from patients visit.")
        )
        add(
            Message(BaseUser(firstName = "Dr. Leon Simmons"),
                "Appointment status update",
//                "09-17-2024 09:00",
                8923498724L,
                "Conferring with colleagues. Please await a phone call")
        )
        add(
            Message(BaseUser(firstName = "Dr. Franklin Saint"),
                "Awaiting blood work results...",
//                "10-07-2024 11:00",
                8923498724L,
                "80 crenshaw blvd, Compton, Ontario")
        )
        add(
            Message(BaseUser(firstName = "Dr. Avon Barksdale"),
                "Awaiting results from Specialist...",
//                "10-19-2024 10:00",
                8923498724L,
                "1280 Center Street, Baltimore, Maryland")
        )
        add(
            Message(BaseUser(firstName = "Dr. Tony Soprano"),
                "Requesting assistance from the Corleone family doctor",
//                "11-11-2024 13:00",
                8923498724L,
                "14 aspen drive, North Caldwell, New Jersey ")
        )
    }

}