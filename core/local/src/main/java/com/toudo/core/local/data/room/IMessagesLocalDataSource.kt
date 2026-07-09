package com.toudo.core.local.data.room

import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Message

interface IMessagesLocalDataSource {
    suspend fun saveInboxMessages(messagesList: List<Message>)
    suspend fun updateInboxMessageDetails(message: Message)
    suspend fun retrieveAllInboxMessages(): DataResult<List<Message>>
}