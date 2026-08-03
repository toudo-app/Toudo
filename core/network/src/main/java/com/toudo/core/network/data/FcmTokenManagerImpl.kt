package com.toudo.core.network.data

import android.content.Context
import android.util.Log
import com.google.firebase.messaging.FirebaseMessaging
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.domain.firebase.IUserRepository
import com.toudo.core.domain.model.BackendConstants
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import com.toudo.core.utils.ToudoLogger
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FcmTokenManagerImpl @Inject constructor(
    @ApplicationContext val appContext: Context,
    val userRepository: IUserRepository,
    val sessionRepository: ISessionRepository,
): IFcmTokenManager {

    private val TAG = this::class.java.name

    override fun saveLocalFcmToken(token: String) {
        CoroutineScope(Dispatchers.IO).launch {
            sessionRepository.saveFcmToken(token)
        }
    }

    override fun getLocalFcmToken(): String? {
        var localFcmToken: String? = null
        CoroutineScope(Dispatchers.IO).launch {
            localFcmToken = when(val token = sessionRepository.getFcmToken()) {
                is DataResult.Success<String> -> token.data
                is DataResult.Error<*> -> null
            }
        }
        return localFcmToken
    }

    override suspend fun requestFreshFirebaseMessagingToken(): String? {
        //TODO: this should be done in the background. user login shouldnt have to wait for this.
        //      utilize WorkManager to handle this
        val tokenResult = CompletableDeferred<String?>()
        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if(task.isSuccessful) {
                    val token = task.result
                    val currentTimeStamp = System.currentTimeMillis()
                    sendRegistrationToServer(token, currentTimeStamp)
                    saveTokenToLocal(token, currentTimeStamp)
                    logAndroidEvent(TAG, Log.INFO, "Fetching FCM registration token success. Token: $token")
                    tokenResult.complete(token)
                }
            }
            .addOnFailureListener { failedEx ->
                logAndroidEvent(TAG, Log.DEBUG, "Toudo.exception: ${failedEx.message}")
                tokenResult.complete(null)
            }
        return tokenResult.await()
    }

    override fun saveFcmTokenUpdatedTimeStamp(timeStamp: Long) {
        CoroutineScope(Dispatchers.IO).launch {
            sessionRepository.saveFcmTokenUpdateTimeStamp(timeStamp)
        }
    }

    override fun getFcmTokenUpdatedTimeStamp(): Long? {
        var fcmTokenTimeStamp: Long? = null
        CoroutineScope(Dispatchers.IO).launch {
            fcmTokenTimeStamp = when(val tokenTS = sessionRepository.getFcmTokenUpdatedTimeStamp()) {
                is DataResult.Error<*> -> null
                is DataResult.Success<Long> -> tokenTS.data
            }
        }
        return fcmTokenTimeStamp
    }

    override fun sendRegistrationToServer(token: String, timeStamp: Long) {
        //TODO: Implement this method to send token to your app server. Send
        //      and store this token to the user-specific firestore document
        //      currently, only saving to firebase firestore. Adjust when/if
        //      needed.
        //TODO: Test that the token is actually sent to firestore
        CoroutineScope(Dispatchers.IO).launch {
            try {
                //on initial installation, fbUid will be null
                val fbUid = when(val user = sessionRepository.getCurrentUser()) {
                    is DataResult.Error<*> -> null
                    is DataResult.Success<BaseUser> -> user.data.firebaseUserId
                }
                // TODO: token should be uploaded to independent document in firestore since
                //       multiple users can be associated to the same FCM Token. sometimes one device
                //       may have multiple users. document with fcm token as documentID should have
                //      a list of which users are associated to it. DOUBLE CHECK
                val userMap = hashMapOf<String, Any>().apply {
                    this[BackendConstants.BASE_USER_FCM_TOKEN] to token
                    this[BackendConstants.BASE_USER_FCM_TOKEN_CREATION_TIMESTAMP] to timeStamp
                    this[BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP] to timeStamp
                }
                if(getLocalFcmToken() != token && !fbUid.isNullOrEmpty()) {
                    userRepository
                        .editUserInfo(
                            fbUid,
                            userMap
                        )
                }
            } catch (e: Exception) {
                ToudoLogger.logAndroidEvent(TAG, Log.DEBUG, "TOUDO.exception: ${e.message}")
            }
        }
        ToudoLogger.logAndroidEvent(TAG, Log.DEBUG, "sendRegistrationTokenToServer($token)")
    }

    override fun saveTokenToLocal(token: String, timeStamp: Long) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                saveLocalFcmToken(token)
                saveFcmTokenUpdatedTimeStamp(timeStamp)
            } catch (e: Exception) {
                ToudoLogger.logAndroidEvent(TAG, Log.DEBUG, "TOUDO.exception: ${e.message}")
            }
        }
    }

    //TODO: REFACTOR CLASS CODE> this function is used several times. it can be implemented
    //      in various functions in this class. ex. just need to pass in dataMap object from the
    //      various places that its called (ex. `sendRegistrationToServer` and `sendNotification`
    override fun updateFCMTokenTimeStamp() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                with(sessionRepository) {
                    val fcmDTS = getFcmTokenUpdatedTimeStamp()
                    val currentDT = System.currentTimeMillis()
                    val fbUid = when(val user = getCurrentUser()) {
                        is DataResult.Error<*> -> null
                        is DataResult.Success<BaseUser> -> user.data.firebaseUserId
                    }
                    fbUid?.let {
                        userRepository
                            .editUserInfo(
                                it,
                                hashMapOf(BackendConstants.BASE_USER_FCM_TOKEN_LAST_UPDATED_TIMESTAMP to System.currentTimeMillis())
                            )
                    }
                    saveFcmTokenUpdateTimeStamp(currentDT)
                }
            } catch (e: Exception) {
                ToudoLogger.logAndroidEvent(TAG, Log.DEBUG, "TOUDO.exception: ${e.message}")
            }
        }
    }
    
}