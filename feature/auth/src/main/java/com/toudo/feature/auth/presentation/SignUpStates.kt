package com.toudo.feature.auth.presentation

import com.toudo.core.domain.model.BaseUser

sealed class SignUpStates {
    data object SignUpUser: SignUpStates()
    data class SignUpInfoIncomplete(val missingInfoList: List<String>?, val shouldDisplayMsg: Boolean = false): SignUpStates()
    data class SignUpSuccessful(val user: BaseUser): SignUpStates()
    data class SignUpFailure(val error: String): SignUpStates()
    data class UserDataMapUpdated(val requiredInfoList: List<String>?): SignUpStates()
    data object LoginClicked: SignUpStates()
}