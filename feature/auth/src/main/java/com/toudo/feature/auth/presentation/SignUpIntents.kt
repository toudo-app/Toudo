package com.toudo.feature.auth.presentation

sealed class SignUpIntents {
    data class SignUp(val email: String, val password: String): SignUpIntents()
    data class UpdateUserSignUpMap(val mapKey: String, val mapValue: String?): SignUpIntents()
    data object LoadFrontDoorFragment: SignUpIntents()
}