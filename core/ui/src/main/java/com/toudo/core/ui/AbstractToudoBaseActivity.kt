package com.toudo.core.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.toudo.core.domain.sharedpreferences.ISessionRepository
import com.toudo.core.domain.model.DataResult
import com.toudo.core.domain.model.Permission
import com.toudo.core.utils.PermissionManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

abstract class AbstractToudoBaseActivity(): AppCompatActivity() {

    @Inject
    protected lateinit var sessionRepository: ISessionRepository
    @Inject
    protected lateinit var permissionManager: PermissionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        permissionManager = PermissionManager.from(this)
    }

    protected fun setCurrentNetworkDataSyncedDateTime(dateTime: Long) {
        CoroutineScope(Dispatchers.Main).launch {
            sessionRepository.setNetworkLastSyncedDateTime(System.currentTimeMillis())
        }
    }

    protected suspend fun getLatestNetworkDataSyncedDateTime(): Long? {
        return when(val lastSynced = sessionRepository.getNetworkLastSyncedDateTime()) {
            is DataResult.Success<Long> -> lastSynced.data
            is DataResult.Error<*> -> null
        }
    }

    protected fun checkPermissionsAndInvokeCallback(permission: Permission, rationale: String, callback: () -> Unit) {
        //TODO: improve code quality to handle scenario when permissions are NOT granted. possibly
        //      return a boolean value to represent whether granted or not
        permissionManager
            .request(permission)
            .rationale(rationale)
            .checkPermission { granted ->
                if(granted) {
                    callback.invoke()
                }
            }
    }

    protected fun clearSharedPrefs() {
        CoroutineScope(Dispatchers.Main).launch {
            sessionRepository?.clearSharedPrefs()
        }
    }
}