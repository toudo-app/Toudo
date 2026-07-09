package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
data class Notification (
    var type: NotificationType? = null,
    var title: String? = null,
    var subtitle: String? = null
)

//TODO: revisit and update with more relevant notification types
enum class NotificationType(val value: String) {
    APPOINTMENT_REQUEST("Appointment Request"),
    APPOINTMENT_CONFIRMED("Appointment Confirmed"),
    APPOINTMENT_UPDATE("Appointment Update"),
    NEW_MESSAGE("New Message"),
    MESSAGE_RESPONSE("Message Response");

    companion object {
        fun fromValue(value: String?): NotificationType = when(value) {
            "Appointment Request"   ->  APPOINTMENT_REQUEST
            "Appointment Confirmed" ->  APPOINTMENT_CONFIRMED
            "Appointment Update"    ->  APPOINTMENT_UPDATE
            "New Message"           ->  NEW_MESSAGE
            "Message Response"      ->  MESSAGE_RESPONSE
            else                    ->  throw IllegalArgumentException()
        }
    }
}

//import android.os.Parcelable
//import kotlinx.parcelize.Parcelize
//
//@Parcelize
//data class Notification(
//    var type: NotificationType? = null,
//    var title: String? = null,
//    var subtitle: String? = null
//): Parcelable
