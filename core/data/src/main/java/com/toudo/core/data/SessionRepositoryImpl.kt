package com.toudo.core.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.google.gson.Gson
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

private const val ENCRYPTED_SHARED_PREFS_FILE = "toudoEncryptedSharedPreferences"
private const val SHARED_PREFS_FILE = "toudoSharedPreferences"

@Singleton
class SessionRepositoryImpl @Inject constructor(
    @ApplicationContext private val appContext: Context,
): ISessionRepository {

    private object Keys {
        const val FCM_TOKEN = "fcmToken"
        const val FCM_TOKEN_CREATED_TIMESTAMP = "fcmTokenCreatedTimeStamp"
        const val FCM_TOKEN_UPDATED_TIMESTAMP = "fcmTokenUpdatedTimeStamp"
        const val CURRENT_USER = "currentUser"
        const val LAST_SYNCED_DATE_TIME = "lastSyncedDateTimeStamp"
    }


    private val _currentUser = MutableStateFlow<BaseUser?>(null)
    override val currentUser: StateFlow<BaseUser?> = _currentUser.asStateFlow()

    companion object {
        private val TAG = this::class.java.name
    }

    private val encryptedSharedPrefs: SharedPreferences by lazy {
        createEncryptedPrefs()
    }
    private val sharedPrefs: SharedPreferences by lazy {
        appContext.getSharedPreferences(SHARED_PREFS_FILE, Context.MODE_PRIVATE)
    }


    private fun createEncryptedPrefs(): SharedPreferences {
        val masterKey = MasterKey.Builder(appContext)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        return try {
            EncryptedSharedPreferences.create(
                appContext,
                ENCRYPTED_SHARED_PREFS_FILE,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        } catch (e: Exception) {
            // Keystore can become corrupted (e.g. after a backup restore).
            // Wipe and recreate rather than crashing.
            appContext.deleteSharedPreferences(ENCRYPTED_SHARED_PREFS_FILE)
            EncryptedSharedPreferences.create(
                appContext,
                ENCRYPTED_SHARED_PREFS_FILE,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        }
    }

    /**
     * set current device FCM Token
     * @param fcmToken firebase cloud messaging token provided by firebase
     */
    override suspend fun saveFcmToken(fcmToken: String) = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.edit { putString(fcmToken, fcmToken) }
    }

    /**
     * get current device FCM Token
     * @return [String] FCM Token as a string
     */
    override suspend fun getFcmToken(): DataResult<String> = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.getString(Keys.FCM_TOKEN, null)?.let {
            DataResult.Success<String>(it)
        } ?: DataResult.Error<String>(exception = Exception(), message = "")
    }

    /**
     * set creation timestamp for device FCM Token.
     * @param dateTimeStamp time stamp of when FCM token was created
     */
    override suspend fun saveFcmTokenCreatedTimeStamp(dateTimeStamp: Long) = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.edit { putLong(Keys.FCM_TOKEN_CREATED_TIMESTAMP, dateTimeStamp) }
    }

    /**
     * set creation timestamp for device FCM Token.
     * @return [Long] time stamp of when FCM token created
     */
    override suspend fun getFcmTokenCreatedTimeStamp(): DataResult<Long> = withContext(Dispatchers.IO) {
        val createdTimeStamp = encryptedSharedPrefs.getLong(Keys.FCM_TOKEN_CREATED_TIMESTAMP, 0L)
        if(createdTimeStamp != 0L)
            DataResult.Success<Long>(createdTimeStamp)
        else
            DataResult.Error<Long>(exception = NullPointerException(), message = "$TAG::getFcmTokenCreatedTimeStamp(): returned default value 0L", data = createdTimeStamp)
    }

    /**
     * set current timestamp for device FCM Token update. ensure it has been
     * @param dateTimeStamp time stamp of when FCM token was last updated longer than 25 days
     */
    override suspend fun saveFcmTokenUpdateTimeStamp(dateTimeStamp: Long) = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.edit { putLong(Keys.FCM_TOKEN_UPDATED_TIMESTAMP, dateTimeStamp) }
    }

    /**
     * set current timestamp for device FCM Token update. ensure it has been
     * @return [Long] time stamp of when FCM token was last updated longer than 25 days
     */
    override suspend fun getFcmTokenUpdatedTimeStamp(): DataResult<Long> = withContext(Dispatchers.IO) {
        val updatedTimeStamp = encryptedSharedPrefs.getLong(Keys.FCM_TOKEN_UPDATED_TIMESTAMP, 0L)
        if(updatedTimeStamp != 0L)
            DataResult.Success<Long>(updatedTimeStamp)
        else
            DataResult.Error<Long>(exception = NullPointerException(), message = "$TAG::getFcmTokenUpdatedTimeStamp(): returned default value 0L", data = updatedTimeStamp)
    }

    /**
     * get current user data
     * @return [BaseUser] parent object class which can be extended further
     */
    override suspend fun getCurrentUser(): DataResult<BaseUser> = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.getString(Keys.CURRENT_USER, null)?.let {
            _currentUser.value = Gson().fromJson(it, BaseUser::class.java)
            DataResult.Success<BaseUser>(Gson().fromJson(it, BaseUser::class.java))
        } ?: run {
            _currentUser.value = null
            DataResult.Error<BaseUser>(exception = NullPointerException(), message = "$TAG::getCurrentUser(): returned null")
        }
    }

    /**
     * set current user data
     * @param currentUser BaseUser type parent object class which can be extended further
     */
    override suspend fun setCurrentUser(currentUser: BaseUser?) = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.edit { putString(Keys.CURRENT_USER, Gson().toJson(currentUser)) }
        _currentUser.value = currentUser
    }

    /**
     * set the current time that network data is synced with local persistence
     * @param dateTime date and time saved in Long format
     */
    override suspend fun setNetworkLastSyncedDateTime(dateTime: Long) = withContext(Dispatchers.IO) {
        sharedPrefs.edit { putLong(Keys.LAST_SYNCED_DATE_TIME, dateTime) }
    }

    /**
     * get last time network data was synced with local persistence
     * @return [Long] date and time stored in Long format
     */
    override suspend fun getNetworkLastSyncedDateTime(): DataResult<Long> = withContext(Dispatchers.IO) {
        val lastSyncedTime = sharedPrefs.getLong(Keys.LAST_SYNCED_DATE_TIME, 0L)
        if(lastSyncedTime != 0L)
            DataResult.Success<Long>(lastSyncedTime)
        else
            DataResult.Error<Long>(exception = NullPointerException(), message = "$TAG::getNetworkLastSyncedDateTimeWithLocal(): returned default value 0L", data = 0L)
    }

    override suspend fun clearSharedPrefs() = withContext(Dispatchers.IO) {
        encryptedSharedPrefs.edit {
            clear()
            apply()
        }
        sharedPrefs.edit {
            clear()
            apply()
        }
    }

}