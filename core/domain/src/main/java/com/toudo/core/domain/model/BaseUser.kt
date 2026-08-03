package com.toudo.core.domain.model

import android.net.Uri
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
@Parcelize
data class BaseUser(
    var fireStoreDocumentId: String? = null,
    var userType: UserType? = null,
    var firebaseUserId: String? = null,
    // REVISIT
    var firebaseProviderId: String? = null,
    // REVISIT
    var firebaseTenantId: String? = null,
    var firstName: String? = null,
    var lastName: String? = null,
    var email: String? = null,
    var dateOfBirth: Long? = null,
    var sex: Sex? = null,
    var photoUri: Uri? = null,
    var phoneNumber: String? = null,
    var creationDate: Long? = null,
    var updateDate: Long? = null,
    var fcmToken: String? = null
): Parcelable

//TODO: move the following to the network layer as 'BaseUserDTO'
//import android.net.Uri
//import android.os.Parcelable
//import kotlinx.parcelize.Parcelize
//
//@Parcelize
//data class BaseUser (
//    var fireStoreDocumentId: String? = null,
//    var userType: UserType? = null,
//    var firebaseUiId: String? = null,
//    // REVISIT
//    var firebaseProviderId: String? = null,
//    // REVISIT
//    var firebaseTenantId: String? = null,
//    var firstName: String? = null,
//    var lastName: String? = null,
//    var email: String? = null,
//    var dateOfBirth: Long? = null,
//    var sex: Sex? = null,
//    var photoUri: Uri? = null,
//    var phoneNumber: String? = null,
//    var creationDate: Long? = null,
//    var updateDate: Long? = null,
//    var fcmToken: String? = null
//): Parcelable {
//    constructor(userMap: HashMap<String, Any>): this() {
//        userMap[BackendConstants.BASE_USER_FIRESTORE_DOCUMENT_ID]?.let { this.fireStoreDocumentId = it.toString() }
//        userMap[BackendConstants.BASE_USER_USER_TYPE]?.let { this.userType = UserType.fromValue(it.toString()) }
//        userMap[BackendConstants.BASE_USER_FIREBASE_UID]?.let { this.firebaseUiId = it.toString() }
//        userMap[BackendConstants.BASE_USER_FIRST_NAME]?.let { this.firstName = it.toString() }
//        userMap[BackendConstants.BASE_USER_LAST_NAME]?.let { this.lastName = it.toString() }
//        userMap[BackendConstants.BASE_USER_EMAIL]?.let { this.email = it.toString() }
//        userMap[BackendConstants.BASE_USER_DATE_OF_BIRTH]?.let { this.dateOfBirth = it.toString().toLong() }
//        userMap[BackendConstants.BASE_USER_SEX]?.let { this.sex = Sex.fromValue(it.toString()) }
//        userMap[BackendConstants.BASE_USER_PHOTO_URI]?.let { this.photoUri = it as Uri }
//        userMap[BackendConstants.BASE_USER_PHONE_NUMBER]?.let { this.phoneNumber = it.toString() }
//        userMap[BackendConstants.BASE_USER_CREATION_DATE]?.let { this.creationDate = it as Long }
//        userMap[BackendConstants.GEN_TIME_LAST_UPDATED]?.let { this.updateDate = it as Long }
//        userMap[BackendConstants.BASE_USER_FCM_TOKEN]?.let { this.fcmToken = it as String }
//    }
//}