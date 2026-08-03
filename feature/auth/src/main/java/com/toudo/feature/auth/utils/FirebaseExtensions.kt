package com.toudo.feature.auth.utils

import com.google.firebase.auth.FirebaseUser
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.Sex
import com.toudo.core.domain.model.UserType

fun FirebaseUser.toBaseUser() = BaseUser(
    firebaseUserId = this.uid,
    firebaseProviderId = this.providerId,
    firebaseTenantId = this.tenantId,
    email = this.email,
    phoneNumber = this.phoneNumber,
    photoUri = this.photoUrl,
)

fun BaseUser.copyMapDetails(dataMap: HashMap<String, Any>) = BaseUser(
    firebaseUserId = dataMap[BackendConstants.BASE_USER_FIREBASE_UID] as? String ?: this.firebaseUserId,
    fireStoreDocumentId = dataMap[BackendConstants.BASE_USER_FIRESTORE_DOCUMENT_ID] as? String ?: this.fireStoreDocumentId,
    userType = dataMap[BackendConstants.BASE_USER_USER_TYPE] as? UserType ?: UserType.CUSTOMER, //TODO: revisit. placeholder temp value
    firebaseProviderId = dataMap[BackendConstants.BASE_USER_FIREBASE_PROVIDER_ID] as? String ?: this.firebaseProviderId,
    firebaseTenantId = dataMap[BackendConstants.BASE_USER_FIREBASE_TENANT_ID] as? String ?: this.firebaseTenantId,
    firstName = dataMap[BackendConstants.BASE_USER_FIRST_NAME] as? String ?: this.firstName,
    lastName = dataMap[BackendConstants.BASE_USER_LAST_NAME] as? String ?: this.lastName,
    email = dataMap[BackendConstants.BASE_USER_EMAIL] as? String ?: this.email,
    dateOfBirth = (dataMap[BackendConstants.BASE_USER_DATE_OF_BIRTH] as? String)?.toLong() ?: this.dateOfBirth,
    sex = dataMap[BackendConstants.BASE_USER_SEX] as? Sex ?: Sex.MALE,  //TODO: revisit. placeholder temp value
//                                photoUri = this[BackendConstants.BASE_USER_PHOTO_URI] as? Uri ?: user.photoUri,  //TODO: revisit. placeholder temp value
    phoneNumber = dataMap[BackendConstants.BASE_USER_PHONE_NUMBER] as? String ?: this.phoneNumber,
    creationDate = dataMap[BackendConstants.BASE_USER_CREATION_DATE] as? Long ?: this.creationDate,
    updateDate = dataMap[BackendConstants.GEN_TIME_LAST_UPDATED] as? Long ?: this.updateDate,
    fcmToken = dataMap[BackendConstants.BASE_USER_FCM_TOKEN] as? String ?: this.fcmToken
)