package com.toudo.feature.auth.domain.usecase

import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import com.toudo.core.domain.usecase.EditUserInfoUseCase
import com.toudo.core.domain.usecase.GetUserInfoUseCase
import com.toudo.feature.auth.domain.IAuthRepository
import com.toudo.feature.auth.utils.copyMapDetails
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val fcmTokenManager: IFcmTokenManager,
    private val authRepository: IAuthRepository,
    private val getUserInfoUseCase: GetUserInfoUseCase,
    private val editUserInfoUseCase: EditUserInfoUseCase,
    private val sessionRepo: ISessionRepository
){
    suspend operator fun invoke(email: String, password: String): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            loginUserUsingFirebaseAuthentication(email, password)
        }

    private suspend fun loginUserUsingFirebaseAuthentication(email: String, password: String): DataResult<BaseUser> {
        return when(val authUser = authRepository.login(email, password)) {
            is DataResult.Success<BaseUser> -> {
                // FirebaseAuth.getInstance().signInWithEmailAndPassword(email, password) will never return
                // a `FirebaseUser` with a  missing or null uid. this is nullable due to the BaseUser class
                // TODO: revisit and redesign so that the BaseUser returned object doesn't have nullable fields
                //       that a 'FirebaseUser' object would never have null ex. uid. maybe a FirebaseUserDTO object
                authUser.data.firebaseUserId?.let { firebaseUserId ->
                    getUserInfoUseCase(firebaseUserId, authUser.data)
                } ?: DataResult.Error(data = authUser.data, message = "Error creating BaseUser object from FirebaseUser object. no firebaseUserId recorded")
            }
            is DataResult.Error<*> -> authUser
        }
    }

    private suspend fun getUserInfoUseCase(firebaseUserId: String,
                                           incompleteUser: BaseUser): DataResult<BaseUser> {
        return getUserInfoUseCase(firebaseUserId).let { userData ->
            when(userData) {
                is DataResult.Success<HashMap<String, Any>> -> {
                    val userDataMap: HashMap<String, Any> = userData.data
                    var currentUser = incompleteUser.copy(firebaseUserId = firebaseUserId)
                    val localToken = fcmTokenManager.getLocalFcmToken()
                    val currentTimeStamp = System.currentTimeMillis()
                    // check if FCM token has already been set and, if so, save locally to
                    // sharedPreferences provider
                    userDataMap[BackendConstants.BASE_USER_FCM_TOKEN]?.let { fcmToken ->
                        // scenario where the fcmTOken, retrieved from firestore, maybe from a previous
                        // device. user couldve gotten a new device and logged in, where the old fcmTOken
                        // is obsolete and needs a new one
                        if (localToken.isNullOrEmpty()) {
                            fcmTokenManager.saveLocalFcmToken(fcmToken as String)
                            currentUser = currentUser.copy(fcmToken = fcmToken)
                        } else if (localToken.isNotEmpty() && localToken != fcmToken) {
                            userDataMap[BackendConstants.BASE_USER_FCM_TOKEN] = localToken
                            currentUser = currentUser.copy(fcmToken = localToken)
                        }
                    } ?: run {
                        // there is no fcmToken saved to this users firestore document online
                        supervisorScope {
                            if (localToken != null) {
                                userDataMap[BackendConstants.BASE_USER_FCM_TOKEN] = localToken
                                fcmTokenManager.getFcmTokenUpdatedTimeStamp()?.let { updatedTimeStamp ->
                                    userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] = updatedTimeStamp
                                }
                                currentUser = currentUser.copy(fcmToken = localToken)
                            } else {
                                val freshFcmToken = async { fcmTokenManager.requestFreshFirebaseMessagingToken() }.await()
                                if(freshFcmToken != null) {
                                    userDataMap[BackendConstants.BASE_USER_FCM_TOKEN] = freshFcmToken
                                    userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_CREATION_TIMESTAMP] = currentTimeStamp
                                    userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] = currentTimeStamp
                                    currentUser = currentUser.copy(fcmToken = freshFcmToken)
                                }
                            }
                        }
                    }
                    editUserInfoUseCase(
                        firebaseUserId,
                        userDataMap
                    )
                    // updated user has null dateOfBirth, fcmToken, and firestoreTenantId, firestoreDocumentId, and photoUri
                    currentUser = currentUser.copyMapDetails(userDataMap)
                    sessionRepo.setCurrentUser(currentUser)
                    DataResult.Success(currentUser)
                }
                is DataResult.Error<*> -> userData
            }
        }
    }
}