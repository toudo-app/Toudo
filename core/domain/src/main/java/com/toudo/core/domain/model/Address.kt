package com.toudo.core.domain.model

// TODO: revisit, refine, and adjust
data class Address(
    var streetNameNumber: String? = null,
    var region: String? = null,
    var city: String? = null,
    var country: String? = null,
    var residenceCode: Long? = null
)

// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui

//import android.os.Parcelable
//import kotlinx.parcelize.Parcelize
//
//@Parcelize
//data class Address(
//    var streetNameNumber: String? = null,
//    var region: String? = null,
//    var city: String? = null,
//    var country: String? = null,
//    var residenceCode: Long? = null
//): Parcelable {
//    constructor(map: HashMap<String, Any>): this() {
//        map[NetworkConstants.ADRS_STREET_NAME_NUMBER]?.let { this.streetNameNumber = it.toString() }
//        map[NetworkConstants.ADRS_REGION]?.let { this.region = it.toString() }
//        map[NetworkConstants.ADRS_CITY]?.let { this.city = it.toString() }
//        map[NetworkConstants.ADRS_COUNTRY]?.let { this.country = it.toString() }
//        map[NetworkConstants.ADRS_RESIDENCE_CODE]?.let { this.residenceCode = it.toString().toLong() }
//    }
//}
