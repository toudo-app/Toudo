package com.toudo.feature.auth.presentation.frontdoor

import com.toudo.core.domain.model.BaseUser


sealed class FrontDoorUIState {
    data object Standing: FrontDoorUIState()
    data object Loading: FrontDoorUIState()
    data class Success(val successMsg: String): FrontDoorUIState()
    data class Error(val errorMsg: String): FrontDoorUIState()
}

//sealed class FrontDoorState {
//    data object LogInUser: FrontDoorState()
//    data class LoginSuccessful(val currentUser: BaseUser): FrontDoorState()
//    data class LoginFailure(val error: String): FrontDoorState()
//    data object SignUpUserClicked: FrontDoorState()
//}