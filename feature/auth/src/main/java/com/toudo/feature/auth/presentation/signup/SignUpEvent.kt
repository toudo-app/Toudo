package com.toudo.feature.auth.presentation.signup

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.UserType

sealed class SignUpEvent {
    data class ShowSnackBar(val msg: String): SignUpEvent()
    data object NavigateToFrontDoor: SignUpEvent()
//    data class NavigateToDashboard(val currentUser: BaseUser, val userType: UserType): SignUpEvent()
}