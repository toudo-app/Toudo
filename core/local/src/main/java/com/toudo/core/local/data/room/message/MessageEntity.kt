package com.toudo.core.local.data.room.message

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.toudo.core.domain.model.Message

// TODO: Room Entities only accept primitives as their variable types.
//       REVISIT. currently objects are converted to strings or commented out
@Entity(tableName = "messages_table")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    @ColumnInfo(name = "message_id") var messageId: String? = null,
    @ColumnInfo(name = "sender") var sender: String? = null,
    @ColumnInfo(name = "subject") var subject: String? = null,
    @ColumnInfo(name = "message_sent_time_stamp") var messageSentTimeStamp: String? = null,
    @ColumnInfo(name = "message_content") var messageContent: String? = null
)

fun MessageEntity.toMessage(): Message = Message(
//    sender = this.sender,
    subject = this.subject,
//    messageSentTimeStamp = this.messageSentTimeStamp,
    messageContent = this.messageContent
)

fun Message.toMessageEntity(): MessageEntity =
    MessageEntity(
//    sender = this.sender,
        subject = this.subject,
//    messageSentTimeStamp = this.messageSentTimeStamp,
        messageContent = this.messageContent

    )