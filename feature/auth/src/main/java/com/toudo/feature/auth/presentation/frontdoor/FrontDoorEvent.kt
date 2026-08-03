package com.toudo.feature.auth.presentation.frontdoor

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.UserType

sealed class FrontDoorEvent {
    data object NavigateToSignUpScreen: FrontDoorEvent()
    data class ShowSnackBar(val msg: String): FrontDoorEvent()
}