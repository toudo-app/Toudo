package com.toudo.feature.auth.presentation.signup

import com.toudo.core.domain.model.BaseUser

sealed class SignUpUIState {
    data object Standing: SignUpUIState()
    data object Loading: SignUpUIState()
    data class FormCompletion(val isComplete: Boolean = false): SignUpUIState()
    data class Error(val errorMsg: String): SignUpUIState()
}

//sealed class SignUpState {
//    data object SignUpUser: SignUpState()
//    data class SignUpInfoIncomplete(val missingInfoList: List<String>?, val shouldDisplayMsg: Boolean = false): SignUpState()
//    data class SignUpSuccessful(val user: BaseUser): SignUpState()
//    data class SignUpFailure(val error: String): SignUpState()
//    data class UserDataMapUpdated(val requiredInfoList: List<String>?): SignUpState()
//    data object LoginClicked: SignUpState()
//}