package com.toudo.core.local.data.room.appointment

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.toudo.core.domain.model.Appointment
import com.toudo.core.domain.model.AppointmentStatus
import com.toudo.core.domain.model.Booking

// TODO: Room Entities only accept primitives as their variable types.
//       REVISIT and edit. currently objects are mapped to strings
@Entity(tableName = "appointments_table")
data class AppointmentEntity (
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    @ColumnInfo(name = "appointment_id") val appointmentId: String? = null,
    @ColumnInfo(name = "appointment_status") val appointmentStatus: String? = null,
    @ColumnInfo(name = "merchant_info") val merchantInfo: String? = null,
    @ColumnInfo(name = "customer_info") val customerInfo: String? = null,
    // TODO: room handles map different, revisit and fix
//    @ColumnInfo(name = "appointment_schedule_info") val appointmentScheduleInfoMap: HashMap<String, Booking>? = null,
    @ColumnInfo(name = "appointment_schedule_info") val appointmentScheduleInfoMap: String? = null,
    @ColumnInfo(name = "duration_of_visit") val durationOfVisit: Long? = null,
    @ColumnInfo(name = "location") val location: String? = null,
    @ColumnInfo(name = "follow_up") val followUp: Boolean? = null
)


fun AppointmentEntity.toAppointment(): Appointment = Appointment(
    appointmentId = this.appointmentId,
    appointmentStatus = AppointmentStatus.fromValue(this.appointmentStatus),
//    merchantInfo = this.merchantInfo,
//    customerInfo = this.customerInfo,
//    appointmentScheduleInfoMap = this.appointmentScheduleInfoMap,
    durationOfVisit = this.durationOfVisit,
//    location = this.location,
    followUp = this.followUp
)

fun Appointment.toAppointmentEntity(): AppointmentEntity =
    AppointmentEntity(
        appointmentId = this.appointmentId,
        appointmentStatus = this.appointmentStatus.toString(),
//    merchantInfo = this.merchantInfo,
//    customerInfo = this.customerInfo,
//        appointmentScheduleInfoMap = this.appointmentScheduleInfoMap,
        durationOfVisit = this.durationOfVisit,
//    location = this.location,
        followUp = this.followUp
    )