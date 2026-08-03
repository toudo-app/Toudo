package com.toudo.feature.auth.presentation.frontdoor

sealed class FrontDoorIntent {
    data class Login(val email: String, val password: String): FrontDoorIntent()
    data object NavigateToSignUpScreen: FrontDoorIntent()
}