package com.toudo.core.domain.model

// TODO: revisit, refine, and adjust
data class Appointment(
    var appointmentId: String? = null,      //documentId
    var appointmentStatus: AppointmentStatus? = null,
    var merchantInfo: BaseUser? = null,
    var customerInfo: BaseUser? = null,
    var appointmentScheduleInfoMap: HashMap<String, Booking>? = null,    //documentId, scheduleId object
    var durationOfVisit: Long? = null,
    var location: Address? = null,
    var followUp: Boolean? = null,
)

// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui

//import android.os.Parcelable
//import kotlinx.parcelize.Parcelize
//
//@Parcelize
//data class Appointment(
//    var appointmentId: String? = null,      //documentId
//    var appointmentStatus: AppointmentStatus? = null,
//    var primaryResourceBaseUserInfo: BaseUser? = null,
//    var secondaryResourceMap: HashMap<String, String>? = null,  //bookingId, comments
//    var patientBaseUserInfo: BaseUser? = null,
//    var caregiverBaseUserInfo: BaseUser? = null,
//    var appointmentScheduleInfoMap: HashMap<String, Booking>? = null,    //documentId, scheduleId object
//    var durationOfVisit: Long? = null,
//    var secResActivity: Activity? = null,
//    var location: Address? = null,
//    var department: Department? = null,
//    var followUp: Boolean? = null,
//): Parcelable {
//
//    constructor(map: HashMap<String, Any>): this() {
//        map[NetworkConstants.APMNT_ID]?.let { this.appointmentId = it.toString() }
//        map[NetworkConstants.APMNT_STATUS]?.let { this.appointmentStatus = AppointmentStatus.valueOf(it.toString()) }
//        //TODO: primary resource map
//        //TODO: secondary resource map
////        map["secResMap"]?.let {  }
//        map[NetworkConstants.APMNT_SECONDARY_RESOURCE_ACTIVITY]
//        this.patientBaseUserInfo = BaseUser(map)
//        this.caregiverBaseUserInfo = BaseUser(map)
//        //TODO: appointment schedule info map
//        map[NetworkConstants.APMNT_LOCATION]?.let { this.location = Address(map) }
////        map["followUp"]?.let { this.followUp = it.toString().toBoolean() }
//        map[NetworkConstants.APMNT_TYPE_FOLLOW_UP]?.let { this.followUp = it.toString().toBoolean() }
//    }
//
//}
//
//@Parcelize
//data class AppointmentTestObject(
//    val primaryResourceName: String? = null,
//    val appointmentStatus: AppointmentStatus? = null,
//    val scheduledDateTime: String? = null,
//    val location: String? = null,
//    val careGiverName: String? = null,
//    var isFavourite: Boolean? = false
//): Parcelable
