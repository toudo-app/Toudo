package com.toudo.feature.auth.presentation.screens

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    application: Application,
    private val fcmTokenManager: IFcmTokenManager,
    private val authRepository: IAuthRepository,
    private val collectionsUsersService: IUserFirestoreService): AndroidViewModel(application) {

    val TAG = this.javaClass.name

    private val _signUpStates = MutableLiveData<SignUpStates>()
    val signUpStates: MutableLiveData<SignUpStates>
        get() = _signUpStates

    private val userDataMap: HashMap<String, Any> = hashMapOf()
    private val requiredFieldsList: ArrayList<String> = arrayListOf()

    init {
        _signUpStates.postValue(SignUpStates.SignUpUser)
    }

    fun handleEvent(event: SignUpEvents) {
        when(event) {
            is SignUpEvents.SignUp                  ->  createNewUser(event.email, event.password)
            is SignUpEvents.UpdateUserSignUpMap     ->  updateUserDataMap(event.mapKey, event.mapValue)
            is SignUpEvents.LoadFrontDoorFragment   ->  navigateToFrontDoorFragment()
        }
    }

    private fun createNewUser(email: String, password: String) {
        if(requiredFieldsList.isNotEmpty()) {
            _signUpStates.postValue(SignUpStates.SignUpInfoIncomplete(requiredFieldsList, true))
            return
        }

        viewModelScope.launch {
            //TODO: hash + salt before sending password up to firestore
            authRepository.createNewUser(email, password).let {
                when(it) {
                    is DataResult.Success<BaseUser> -> it.data
                    is DataResult.Error<*> -> null
                }
            }?.let { fbUser ->
                val localToken = fcmTokenManager.getLocalFcmToken()
                val fcmTokenUpdatedTimeStamp = fcmTokenManager.getFcmTokenUpdatedTimeStamp()

                with(userDataMap) {
                    this[NetworkConstants.BASE_USER_FIREBASE_UID] = fbUser.firebaseUiId!!   // REVISIT. should not be forced
                    this[NetworkConstants.BASE_USER_USER_TYPE] = UserType.USTP_PATIENT.value
                    // TODO: should we add the option to take a picture now
//                    this[NetworkConstants.BASE_USER_PHOTO_URI] = it.uid
                    this[NetworkConstants.BASE_USER_PHONE_NUMBER] = fbUser.phoneNumber.toString()
                    this[NetworkConstants.BASE_USER_CREATION_DATE] = System.currentTimeMillis()
                    this[NetworkConstants.GEN_TIME_LAST_UPDATED] = System.currentTimeMillis()
                    if(!localToken.isNullOrEmpty()) {
                        this[NetworkConstants.BASE_USER_FCM_TOKEN] = localToken
                        fcmTokenUpdatedTimeStamp?.let { updatedTimeStamp ->
                            this[NetworkConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] = updatedTimeStamp
                        }
                    }
                }

                fbUser.firebaseUiId?.let { fbUid ->
                    collectionsUsersService.createNewUserDocumentWithCustomId(userDataMap, fbUid).let { userCreated ->
                        when(userCreated) {
                            is DataResult.Success<Boolean> -> {
                                if(userCreated.data) {
                                    // hard coding sex value for now, until view is updated
                                    userDataMap[NetworkConstants.BASE_USER_SEX] = Sex.MALE.value
                                    try {
                                        val baseUser = BaseUser(userDataMap)
                                        _signUpStates.postValue(SignUpStates.SignUpSuccessful(baseUser))
                                    } catch (e: Exception) {
                                        //TODO: handle exceptions more precisely
                                        val msg = "Error creating BaseUser class with provided userDataMap"
                                        logAndroidEvent(TAG,
                                            Log.DEBUG,
                                            msg,
                                            data = userDataMap.toString(),
                                            exception = e)
                                        _signUpStates.postValue(SignUpStates.SignUpFailure(msg))
                                    }
                                } else {
                                    _signUpStates.postValue(SignUpStates.SignUpFailure("Error creating firebase new user document"))
                                }
                            }
                            is DataResult.Error<*> -> {}
                        }
                    }
                }
            } ?: run {
                //TODO: handle proper error notification. ran a scenario where user email was already
                //      in use, and returned a generic error message `Error creating new user with
                //      firebase auth`. In this scenario the user doesn't know what exactly happened
                //      REVISIT
                _signUpStates.postValue(SignUpStates.SignUpFailure("Error creating new user with firebase auth"))
            }
        }
    }

    private fun updateUserDataMap(mapKey: String, mapValue: String?) {
        mapValue?.let {
            userDataMap[mapKey] = mapValue
            requiredFieldsList.remove(mapKey)
        }?: run {
            userDataMap.remove(mapKey)
            requiredFieldsList.add(mapKey)
        }
        _signUpStates.postValue(SignUpStates.UserDataMapUpdated(requiredFieldsList))
    }

    private fun navigateToFrontDoorFragment() {
        _signUpStates.postValue(SignUpStates.LoginClicked)
    }
}