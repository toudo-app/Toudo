package com.toudo.app

import com.toudo.core.domain.model.BaseUser

sealed class MainState {
    data object Loading : MainState()
    data class Authenticated(val currentUser: BaseUser) : MainState()
    data class Unauthenticated(val message: String? = null) : MainState()
}