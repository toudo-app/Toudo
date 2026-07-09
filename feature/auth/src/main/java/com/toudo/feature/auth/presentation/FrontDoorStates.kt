package com.toudo.feature.auth.presentation

import com.toudo.core.domain.model.BaseUser

sealed class FrontDoorStates {
    data object LogInUser: FrontDoorStates()
    data class LoginSuccessful(val currentUser: BaseUser): FrontDoorStates()
    data class LoginFailure(val error: String): FrontDoorStates()
    data object SignUpUserClicked: FrontDoorStates()
}