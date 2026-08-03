package com.toudo.core.utils

import android.text.Editable
import android.util.Patterns
import com.toudo.core.domain.model.Address

fun Class<Any>.getClassSimpleName() = this::javaClass.name

fun Editable.validateIfTextQualifiesEmailPattern(): Boolean =
    !Patterns.EMAIL_ADDRESS.matcher(this).matches()
            && this.isNotEmpty()

fun String.validateIfTextQualifiesEmailPattern(): Boolean =
    Patterns.EMAIL_ADDRESS.matcher(this).matches()

fun Address.getFullAddressWithNewLine(): String =
    "${this.streetNameNumber} \n${this.city}, ${this.region} \n${this.residenceCode}"

fun Address.getFullAddressWithoutNewLine(): String =
    "${this.streetNameNumber}, ${this.city}, ${this.region}, ${this.residenceCode}"

//fun Booking.getDateTimeStringFormat(): String =
//    this.scheduledTime?.let { DateTimeManager().convertLongToTime(it) } ?: "N/A"