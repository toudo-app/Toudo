package com.toudo.feature.auth.presentation

sealed class FrontDoorIntents {
    data class Login(val email: String, val password: String): FrontDoorIntents()
    data object LoadSignUpFragment: FrontDoorIntents()
}