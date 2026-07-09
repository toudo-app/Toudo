package com.toudo.feature.auth.presentation.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.firebase.IUserRepository
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.feature.auth.domain.usecase.LoginUserUseCase
import com.toudo.feature.auth.presentation.FrontDoorIntents
import com.toudo.feature.auth.presentation.FrontDoorStates
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FrontDoorViewModel @Inject constructor(
    application: Application,
    private val fcmTokenManager: IFcmTokenManager,
    private val loginUserUseCase: LoginUserUseCase,
    private val userRepository: IUserRepository
) : AndroidViewModel(application) {

    private val TAG = this.javaClass.javaClass.name

    private val _frontDoorStates = MutableLiveData<FrontDoorStates>()
    val frontDoorStates: MutableLiveData<FrontDoorStates>
        get() = _frontDoorStates

    init {
        _frontDoorStates.postValue(FrontDoorStates.LogInUser)
    }

    fun handleEvent(event: FrontDoorIntents) {
        when (event) {
            is FrontDoorIntents.Login -> login(event.email, event.password)
            is FrontDoorIntents.LoadSignUpFragment -> navigateToSignUpFragment()
        }
    }

    private fun navigateToSignUpFragment() {
        _frontDoorStates.postValue(FrontDoorStates.SignUpUserClicked)
    }

    private fun login(email: String, password: String) {
        viewModelScope.launch {
            val authenticatedUser = when (val user = loginUserUseCase(email, password)) {
                is DataResult.Success<BaseUser> -> user.data
                is DataResult.Error<*> -> null
            }

            authenticatedUser?.firebaseUiId?.let {
                var userDataMap = hashMapOf<String, Any>()
                val userData = when (val userData = userRepository.getUserInfo(it)) {
                    is DataResult.Success<HashMap<String, Any>> -> userData.data
                    is DataResult.Error<*> -> null
                }?.let { uDataMap ->
                    userDataMap = uDataMap
                    val fbUid = userDataMap[BackendConstants.BASE_USER_FIREBASE_UID] as String?
                    val localToken = fcmTokenManager.getLocalFcmToken()
                    // check if FCM token has already been set and, if so, save locally to
                    // sharedPreferences provider
                    uDataMap[BackendConstants.BASE_USER_FCM_TOKEN]?.let { fcmToken ->
                        if (localToken.isNullOrEmpty()) {
                            fcmTokenManager.saveLocalFcmToken(fcmToken as String)
                        } else if (localToken != fcmToken && !fbUid.isNullOrEmpty()) {
                            userRepository.editUserInfo(
                                fbUid,
                                hashMapOf(
                                    BackendConstants.BASE_USER_FCM_TOKEN to localToken)
                            )
                        }
                    } ?: run {
                        // update record of when the FCM token was last used
                        if (localToken != null && !fbUid.isNullOrEmpty()) {
                            val fcmTokenUpdatedTimeStamp =
                                fcmTokenManager.getFcmTokenUpdatedTimeStamp()
                            val updateMap =
                                hashMapOf(BackendConstants.BASE_USER_FCM_TOKEN to localToken)
                            fcmTokenUpdatedTimeStamp?.let { updatedTimeStamp ->
                                updateMap[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] to updatedTimeStamp
                            }
                            userRepository.editUserInfo(
                                fbUid,
                                updateMap as HashMap<String, Any>
                            )
                        }
                    }
                } ?: run {
                    //TODO: handle empty uDataMap (logging + ui state reaction)
                    _frontDoorStates.postValue(FrontDoorStates.LoginFailure("Error logging in user with firebase authentication: "))
                }

//                _frontDoorStates.postValue(FrontDoorStates.LoginSuccessful(BaseUser(userDataMap)))
            } ?: run {
                _frontDoorStates.postValue(FrontDoorStates.LoginFailure("Error logging in user with firebase authentication"))
            }
        }
    }
}