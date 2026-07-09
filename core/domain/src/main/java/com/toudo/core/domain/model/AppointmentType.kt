package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero 
//       dependencies on android frameworks. also shouldnt depend on network constants. that should 
//       be handled in data layer usually inside repository implementation right before sending data 
//       up to domain layer. implement mapper function in core:ui
enum class AppointmentType(val value: String) {

    APPT_TYPE_NEW_CONCERN(BackendConstants.APPT_TYPE_NEW_CONCERN),
    APPT_TYPE_APPOINTMENT_FOLLOW_UP(BackendConstants.APPT_TYPE_FOLLOW_UP);

    companion object {
        fun fromValue(value:String): AppointmentType = when(value) {
            BackendConstants.APPT_TYPE_NEW_CONCERN    ->  APPT_TYPE_NEW_CONCERN
            BackendConstants.APPT_TYPE_FOLLOW_UP      ->  APPT_TYPE_APPOINTMENT_FOLLOW_UP
            else                                    ->  throw IllegalArgumentException()
        }
    }
}