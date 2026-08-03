package com.toudo.feature.auth.presentation.signup

sealed class SignUpIntent {
    data object SignUp: SignUpIntent()
    data class UpdateUserSignUpMap(val mapKey: String, val mapValue: String): SignUpIntent()
    data object LoadFrontDoorFragment: SignUpIntent()
}