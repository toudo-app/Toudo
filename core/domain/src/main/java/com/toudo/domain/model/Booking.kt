package com.toudo.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
data class Booking(
    var bookingId: String? = null,     //documentId
    var bookingDate: Long? = null,
    var scheduledDate: Long? = null,
    var scheduledTime: Long? = null,
    var merchantArrivalDate: Long? = null,
    var durationOfVisit: Long? = null,
    var location: Address? = null,
    var editorId: String? = null,   // do we need this?
    var entryDescription: String? = null,   // do we need this?
    var comments: String? = null
)


//import android.os.Parcelable
//import kotlinx.parcelize.Parcelize
//
//@Parcelize
//data class Booking(
//    var bookingId: String? = null,     //documentId
//    var bookingDate: Long? = null,
//    var scheduledDate: Long? = null,
//    var scheduledTime: Long? = null,
//    var patientArrivalDate: Long? = null,
//    var durationOfVisit: Long? = null,
//    var location: Address? = null,
//    var room: String? = null,
//    var editorId: String? = null,
//    var entryDescription: String? = null,
//    var comments: String? = null
//): Parcelable {
//
//    constructor(map: HashMap<String, Any>): this() {
//        map[NetworkConstants.BKNG_ID]?.let { this.bookingId = it.toString() }
//        map[NetworkConstants.BKNG_DATE]?.let { this.bookingDate = it.toString().toLong() }
//        map[NetworkConstants.BKNG_SCHEDULE_DATE]?.let { this.scheduledDate = it.toString().toLong() }
//        map[NetworkConstants.BKNG_PATIENT_ARRIVAL_TIME]?.let { this.scheduledTime = it.toString().toLong() }
//        map[NetworkConstants.BKNG_PATIENT_ARRIVAL_DATE]?.let { this.patientArrivalDate = it.toString().toLong() }
//        map[NetworkConstants.BKNG_DURATION_OF_VISIT]?.let { this.durationOfVisit = it.toString().toLong() }
//        @Suppress("UNCHECKED_CAST")
//        this.location = Address(map[NetworkConstants.BKNG_LOCATION] as HashMap<String,Any>)
//        map[NetworkConstants.BKNG_ROOM]?.let { this.room = it.toString() }
//        map[NetworkConstants.BKNG_EDITOR_ID]?.let { this.editorId = it.toString() }
//        map[NetworkConstants.BKNG_ENTRY_DESCRIPTION]?.let { this.entryDescription = it.toString() }
//        map[NetworkConstants.BKNG_COMMENTS]?.let { this.comments = it.toString() }
//    }
//
//}