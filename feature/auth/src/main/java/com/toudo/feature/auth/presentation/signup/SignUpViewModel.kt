package com.toudo.feature.auth.presentation.signup

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Sex
import com.toudo.core.domain.model.UserType
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import com.toudo.feature.auth.R
import com.toudo.feature.auth.domain.usecase.CreateUserUseCase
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
class SignUpViewModel @Inject constructor(
    private val application: Application,
    private val fcmTokenManager: IFcmTokenManager,
    private val createUserUseCase: CreateUserUseCase
): AndroidViewModel(application) {

    val TAG = this.javaClass.name

    private val _signUpUIState = MutableStateFlow<SignUpUIState>(SignUpUIState.Standing)
    val signUpUIState: StateFlow<SignUpUIState> = _signUpUIState.asStateFlow()

    private val _signUpEvent = Channel<SignUpEvent>(Channel.BUFFERED)
    val signUpEvent: Flow<SignUpEvent> = _signUpEvent.receiveAsFlow()

    private val userDataMap: HashMap<String, Any> = hashMapOf()
    private val requiredFieldsList: ArrayList<String> = arrayListOf(BackendConstants.BASE_USER_USER_TYPE,
        BackendConstants.BASE_USER_SEX,
        BackendConstants.BASE_USER_FIRST_NAME,
        BackendConstants.BASE_USER_LAST_NAME,
        BackendConstants.BASE_USER_DATE_OF_BIRTH,
        BackendConstants.BASE_USER_PHONE_NUMBER,
        BackendConstants.BASE_USER_EMAIL,
        BackendConstants.BASE_USER_NAKED_PASS
    )

    fun handleIntent(intent: SignUpIntent) {
        when(intent) {
            is SignUpIntent.SignUp                  ->  createNewUser()
            is SignUpIntent.UpdateUserSignUpMap     ->  updateUserDataMap(intent.mapKey, intent.mapValue)
            is SignUpIntent.LoadFrontDoorFragment   ->  navigateToFrontDoorFragment()
        }
    }

    private fun createNewUser() {
        viewModelScope.launch {
            if(requiredFieldsList.isEmpty()) {
                _signUpUIState.value = SignUpUIState.Loading
                createUserUseCase(userDataMap).let {
                    when(it) {
                        is DataResult.Success<BaseUser> -> {
                            // should there be a state update here?
//                            _signUpEvent.send(SignUpEvent.NavigateToDashboard(it.data, it.data.userType as UserType))    not needed anymore REVISIT
                        }
                        is DataResult.Error<*> -> {
                            logAndroidEvent(TAG,
                                Log.DEBUG,
                                it.message.toString(),
                                data = userDataMap.toString(),
                                exception = it.exception)
                            //TODO: REVISIT. is a state update necessary if we are showing a snackbar error
                            _signUpUIState.value = SignUpUIState.Error(it.message.toString())
                            _signUpEvent.send(SignUpEvent.ShowSnackBar(it.message.toString()))
                        }
                    }
                }
            } else {
                val missingFields = requiredFieldsList.joinToString(", ")
                val errorMsg = application.getString(R.string.sign_up_missing_info_warning, missingFields)
                _signUpEvent.send(SignUpEvent.ShowSnackBar(errorMsg))
            }
        }
    }

    private fun updateUserDataMap(mapKey: String, mapValue: String) {
        if(!mapValue.isBlank()) {
            userDataMap[mapKey] = mapValue
            requiredFieldsList.remove(mapKey)
        } else {
            userDataMap.remove(mapKey)
            requiredFieldsList.add(mapKey)
        }
        _signUpUIState.value = SignUpUIState.FormCompletion(requiredFieldsList.isEmpty())
    }

    private fun navigateToFrontDoorFragment() {
        viewModelScope.launch {
            _signUpEvent.send(SignUpEvent.NavigateToFrontDoor)
        }
    }
}