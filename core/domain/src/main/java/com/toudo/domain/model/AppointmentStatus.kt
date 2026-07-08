package com.toudo.domain.model

// TODO: Revisit, refine, and adjust.
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
enum class AppointmentStatus(val value: String) {

    APPT_STATUS_SCHEDULED(BackendConstants.APPT_STATUS_SCHEDULED),
    APPT_STATUS_RESCHEDULED(BackendConstants.APPT_STATUS_RESCHEDULED),
    APPT_STATUS_CANCELLED(BackendConstants.APPT_STATUS_CANCELLED),
    APPT_AWAITING_INITIAL_APPOINTMENT(BackendConstants.APPT_AWAITING_INITIAL_APPOINTMENT),
    APPT_ADDITIONAL_APPOINTMENT_REQUIRED(BackendConstants.APPT_ADDITIONAL_APPOINTMENT_REQUIRED),
    APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_CUSTOMER(BackendConstants.APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_CUSTOMER),
    APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_MERCHANT(BackendConstants.APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_MERCHANT),
    APPT_IN_PROGRESS(BackendConstants.APPT_IN_PROGRESS),
    APPT_CONCLUDED(BackendConstants.APPT_CONCLUDED);

    companion object {
        fun fromValue(value: String?): AppointmentStatus = when(value) {
            BackendConstants.APPT_STATUS_SCHEDULED                                    ->  APPT_STATUS_SCHEDULED
            BackendConstants.APPT_STATUS_RESCHEDULED                                  ->  APPT_STATUS_RESCHEDULED
            BackendConstants.APPT_STATUS_CANCELLED                                    ->  APPT_STATUS_CANCELLED
            BackendConstants.APPT_AWAITING_INITIAL_APPOINTMENT                        ->  APPT_AWAITING_INITIAL_APPOINTMENT
            BackendConstants.APPT_ADDITIONAL_APPOINTMENT_REQUIRED                     ->  APPT_ADDITIONAL_APPOINTMENT_REQUIRED
            BackendConstants.APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_CUSTOMER     ->  APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_CUSTOMER
            BackendConstants.APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_MERCHANT     ->  APPT_AWAITING_APPOINTMENT_CONFIRMATION_FROM_MERCHANT
            BackendConstants.APPT_IN_PROGRESS                                         ->  APPT_IN_PROGRESS
            BackendConstants.APPT_CONCLUDED                                           ->  APPT_CONCLUDED
            else                                                                      ->  throw IllegalArgumentException()
        }
    }
}