package com.toudo.feature.auth.domain.usecase

import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.firebase.IUserRepository
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Sex
import com.toudo.core.domain.model.UserType
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import com.toudo.feature.auth.domain.IAuthRepository
import com.toudo.feature.auth.utils.copyMapDetails
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.collections.set

class CreateUserUseCase @Inject constructor(
    private val fcmTokenManager: IFcmTokenManager,
    private val authRepository: IAuthRepository,
    private val userRepository: IUserRepository,
            private val sessionRepository: ISessionRepository
) {
    suspend operator fun invoke(userDataMap: HashMap<String, Any>): DataResult<BaseUser> =
        withContext(Dispatchers.IO) {
            val email = userDataMap[BackendConstants.BASE_USER_EMAIL] as String
            val password = userDataMap[BackendConstants.BASE_USER_NAKED_PASS] as String   //TODO: hash + salt before sending password up to firestore
            createNewToudoFirebaseUser(email, password, userDataMap)
        }

    private suspend fun createNewToudoFirebaseUser(email: String, password: String, userDataMap: HashMap<String, Any>): DataResult<BaseUser> {
        // create new firebase user using firebase authentication
        authRepository.createNewUser(email, password).let { createdUserResult ->
            return when(createdUserResult) {
                is DataResult.Success<BaseUser> -> {
                    val localToken = fcmTokenManager.getLocalFcmToken()
                    val currentTimeStamp = System.currentTimeMillis()
                    userDataMap[BackendConstants.BASE_USER_CREATION_DATE] = currentTimeStamp
                    userDataMap[BackendConstants.GEN_TIME_LAST_UPDATED] = currentTimeStamp

                    if(localToken != null) {
                        userDataMap[BackendConstants.BASE_USER_FCM_TOKEN] = localToken
                        fcmTokenManager.getFcmTokenUpdatedTimeStamp()?.let { updatedTs ->
                            userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] = updatedTs
                        }
                    } else {
                        val freshFcmToken = fcmTokenManager.requestFreshFirebaseMessagingToken()
                        if(freshFcmToken != null) {
                            userDataMap[BackendConstants.BASE_USER_FCM_TOKEN] = freshFcmToken
                            userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_CREATION_TIMESTAMP] = currentTimeStamp
                            userDataMap[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] = currentTimeStamp
                        }
                    }
                    // FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password) will never return
                    // a `FirebaseUser` with a  missing or null uid. this is nullable due to the BaseUser class
                    // TODO: revisit and redesign so that the BaseUser returned object doesn't have nullable fields
                    //       that a 'FirebaseUser' object would never have null ex. uid. maybe a FirebaseUserDTO object
                    createFirestoreDocumentForNewlyCreatedFirebaseUser(userDataMap, createdUserResult)
                }
                is DataResult.Error<*> -> createdUserResult
            }
        }
    }

    private suspend fun createFirestoreDocumentForNewlyCreatedFirebaseUser(
        userDataMap: HashMap<String, Any>,
        createdUserResult: DataResult.Success<BaseUser>): DataResult<BaseUser> {
        return createdUserResult.data.firebaseUserId?.let { fbUid ->
            userDataMap[BackendConstants.BASE_USER_FIREBASE_UID] = fbUid
            userRepository.createNewUserWithCustomId(userDataMap, documentId = fbUid).let { fsUser ->
                when(fsUser) {
                    is DataResult.Success<Boolean> -> {
                        if(fsUser.data) {
                            //TODO: dateOfBirth, fcmToken, and firestoreTenantId, firestoreDocumentId, and photoUri return null
                            val currentUser = createdUserResult.data.copyMapDetails(userDataMap)
                            sessionRepository.setCurrentUser(currentUser)
                            createdUserResult.copy(data = currentUser)
                        } else {
                            DataResult.Error(data = null, exception = NullPointerException(), message = "Error creating new user with firebase auth")
                        }
                    }
                    is DataResult.Error<*> -> fsUser
                }

            }
        }?: DataResult.Error(data = null, exception = NullPointerException(), message = "Error creating new user with firebase auth; no firebaseUid is available")
    }
}