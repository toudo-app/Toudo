package com.toudo.feature.auth.presentation.frontdoor

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.UserType
import com.toudo.core.domain.usecase.EditUserInfoUseCase
import com.toudo.core.domain.usecase.GetUserInfoUseCase
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import com.toudo.feature.auth.domain.usecase.LoginUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FrontDoorViewModel @Inject constructor(
    application: Application,
    private val fcmTokenManager: IFcmTokenManager,
    private val loginUserUseCase: LoginUserUseCase
) : AndroidViewModel(application) {

    private val TAG = this.javaClass.javaClass.name

    private val _frontDoorUIState = MutableStateFlow<FrontDoorUIState>(FrontDoorUIState.Standing)
    val frontDoorUIState: StateFlow<FrontDoorUIState> = _frontDoorUIState.asStateFlow()

    private val _frontDoorUIEvent = Channel<FrontDoorEvent>(Channel.BUFFERED)
    val frontDoorEvent: Flow<FrontDoorEvent> = _frontDoorUIEvent.receiveAsFlow()


    fun handleIntent(intent: FrontDoorIntent) {
        when (intent) {
            is FrontDoorIntent.Login                    -> login(intent.email, intent.password)
            is FrontDoorIntent.NavigateToSignUpScreen   -> navigateToSignUpFragment()
        }
    }

    private fun navigateToSignUpFragment() {
        viewModelScope.launch {
            _frontDoorUIEvent.send(FrontDoorEvent.NavigateToSignUpScreen)
        }
    }

    private fun login(email: String, password: String) {
        viewModelScope.launch {
            _frontDoorUIState.value = FrontDoorUIState.Loading
            loginUserUseCase(email, password).let {
                when(it) {
                    is DataResult.Success<BaseUser> -> {
                        _frontDoorUIState.value = FrontDoorUIState.Success("Successfully logged in as ${it.data.firstName} ${it.data.lastName}")
                    }
                    is DataResult.Error<*> -> {
                        logAndroidEvent(TAG,
                            Log.DEBUG,
                            it.message.toString(),
                            data = it.data.toString(),
                            exception = it.exception)
                        //TODO: REVISIT. is it necessary to update state if we are showing a snackbar error
                        _frontDoorUIState.value = FrontDoorUIState.Error(it.message.toString())
                        _frontDoorUIEvent.send(FrontDoorEvent.ShowSnackBar(it.message.toString()))
                    }
                }
            }
        }
    }
}