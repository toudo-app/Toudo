package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
enum class PaymentType(val value: String) {

    PYMNT_TYPE_APPLE_PAY(BackendConstants.PYMNT_TYPE_APPLE_PAY),
    PYMNT_TYPE_GOOGLE_PAY(BackendConstants.PYMNT_TYPE_GOOGLE_PAY),
    PYMNT_TYPE_SAMSUNG_PAY(BackendConstants.PYMNT_TYPE_SAMSUNG_PAY),
    PYMNT_TYPE_VISA(BackendConstants.PYMNT_TYPE_VISA),
    PYMNT_TYPE_MASTERCARD(BackendConstants.PYMNT_TYPE_MASTERCARD),
    PYMNT_TYPE_AMEX(BackendConstants.PYMNT_TYPE_AMEX),
    PYMNT_TYPE_E_TRANSFER(BackendConstants.PYMNT_TYPE_E_TRANSFER);

    companion object {
        fun fromValue(value: String): PaymentType = when(value) {
            BackendConstants.PYMNT_TYPE_APPLE_PAY   ->  PYMNT_TYPE_APPLE_PAY
            BackendConstants.PYMNT_TYPE_GOOGLE_PAY   ->  PYMNT_TYPE_GOOGLE_PAY
            BackendConstants.PYMNT_TYPE_SAMSUNG_PAY   ->  PYMNT_TYPE_SAMSUNG_PAY
            BackendConstants.PYMNT_TYPE_VISA   ->  PYMNT_TYPE_VISA
            BackendConstants.PYMNT_TYPE_MASTERCARD   ->  PYMNT_TYPE_MASTERCARD
            BackendConstants.PYMNT_TYPE_AMEX   ->  PYMNT_TYPE_AMEX
            BackendConstants.PYMNT_TYPE_E_TRANSFER   ->  PYMNT_TYPE_E_TRANSFER
            else -> throw IllegalArgumentException()
        }
    }
}