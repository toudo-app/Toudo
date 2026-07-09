package com.toudo.core.local.data.room.message

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface MessageEntityDAO {
    @Query("SELECT * FROM messages_table")
    suspend fun getAllMessages(): List<MessageEntity>
//    fun getAllMessages(): Flow<List<MessageEntity>>

    @Insert
    suspend fun saveMessage(message: MessageEntity)

    @Upsert
    suspend fun updateMessage(message: MessageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAllMessages(messages: List<MessageEntity>)

    @Delete
    suspend fun deleteMessage(message: MessageEntity)
}