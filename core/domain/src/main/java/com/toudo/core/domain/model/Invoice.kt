package com.toudo.core.domain.model

data class Invoice(
    var invoiceId: String,  // should this be an int/long?
    var merchantId: String,
    var customerId: String,
    var appointment: Appointment,
    var description: String,
    var paymentMethod: PaymentType
)
