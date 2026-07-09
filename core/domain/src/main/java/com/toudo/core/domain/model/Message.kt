package com.toudo.core.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
data class Message(
    var sender: BaseUser? = null,
    var subject: String? = null,
    var messageSentTimeStamp: Long? = null,
    var messageContent: String? = null
)

//@Parcelize
//data class MessageTestObject(
//    var sender: String? = null,
//    var subject: String? = null,
//    var messageSentTimeStamp: String? = null,
//    var messageContent: String? = null
//): Parcelable
