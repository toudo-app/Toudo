package com.toudo.core.network.data.rest

import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message

interface ICustomerInboxMessagesApiService {
    suspend fun saveInboxMessages(messagesList: List<Message>)
    suspend fun getInboxMessagesList(): DataResult<List<Message>>
    suspend fun updateInboxMessageDetails(message: Message)
}