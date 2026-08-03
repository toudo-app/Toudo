package com.toudo.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val sessionRepository: ISessionRepository
): ViewModel() {

    init {
        checkIfUserIsAlreadyLoggedIn()
    }

    var authState: StateFlow<MainState> = sessionRepository.currentUser
        .map { user ->
            if(user != null) {
                MainState.Authenticated(user)
            } else {
                MainState.Unauthenticated()
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MainState.Loading
        )

    private fun checkIfUserIsAlreadyLoggedIn() {
        viewModelScope.launch(Dispatchers.IO) {
            sessionRepository.getCurrentUser()
        }
    }
}