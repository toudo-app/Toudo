package com.toudo.core.network.data.firebase

import com.google.firebase.auth.FirebaseUser
import com.toudo.core.domain.model.BaseUser

fun FirebaseUser.toBaseUser() = BaseUser(
    firebaseUiId = this.uid,
    firebaseProviderId = this.providerId,
    firebaseTenantId = this.tenantId,
    email = this.email,
    phoneNumber = this.phoneNumber,
    photoUri = this.photoUrl,
)