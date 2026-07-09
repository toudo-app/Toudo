package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
enum class ContactMethod(val value: String) {
    CNTC_MTHD_SMS(BackendConstants.CNTC_MTHD_SMS),
    CNTC_MTHD_EMAIL(BackendConstants.CNTC_MTHD_EMAIL),
    CNTC_MTHD_PHONE(BackendConstants.CNTC_MTHD_PHONE);

    companion object {
        fun fromValue(value: String): ContactMethod = when(value) {
            BackendConstants.CNTC_MTHD_SMS     ->  CNTC_MTHD_SMS
            BackendConstants.CNTC_MTHD_EMAIL   ->  CNTC_MTHD_EMAIL
            BackendConstants.CNTC_MTHD_PHONE   ->  CNTC_MTHD_PHONE
            else                            ->  throw IllegalArgumentException()
        }
    }
}