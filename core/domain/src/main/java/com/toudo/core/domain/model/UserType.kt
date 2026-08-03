package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
enum class UserType(val value: String) {

    CUSTOMER(BackendConstants.USTP_CUSTOMER),
    MERCHANT(BackendConstants.USTP_MERCHANT);

    companion object {
        fun fromValue(value: String): UserType = when(value) {
            BackendConstants.USTP_CUSTOMER     ->  CUSTOMER
            BackendConstants.USTP_MERCHANT     ->  MERCHANT
            "customer"                         ->  CUSTOMER
            "merchant"                         ->  MERCHANT
            else                            ->  throw IllegalArgumentException()
        }
    }

}