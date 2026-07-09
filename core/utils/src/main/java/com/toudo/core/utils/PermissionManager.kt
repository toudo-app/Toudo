package com.toudo.core.utils

import android.content.pm.PackageManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.toudo.core.domain.model.Permission
import com.toudo.core.utils.R

class PermissionManager private constructor(private val activity: FragmentActivity) {

    private val requiredPermissions = mutableListOf<Permission>()
    private var rationale: String? = null
    private var callback: (Boolean) -> Unit = {}
    private var detailedCallback: (Map<Permission, Boolean>) -> Unit = {}
    private val permissionCheck =
        activity.registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { grantResults ->
            sendResultAndCleanUp(grantResults)
        }

    companion object {
        fun from(activity: FragmentActivity) = PermissionManager(activity)
    }

    fun request(vararg permission: Permission): PermissionManager {
        requiredPermissions.addAll(permission)
        return this
    }

    fun rationale(description: String): PermissionManager {
        rationale = description
        return this
    }

    fun checkPermission(callback: (Boolean) -> Unit) {
        this.callback = callback
        handlePermissionRequest()
    }

    fun checkDetailedPermission(callback: (Map<Permission, Boolean>) -> Unit) {
        this.detailedCallback = callback
        handlePermissionRequest()
    }

    private fun handlePermissionRequest() {
        activity.let { it ->
            when {
                areAllPermissionsGranted(it)      ->  sendPositiveResult()
                shouldShowPermissionRationale(it) ->  displayRationale(it)
                else                                ->  requestPermissions()
            }
        }
    }

    private fun displayRationale(activity: FragmentActivity) {
        MaterialAlertDialogBuilder(activity)
            .setTitle(activity.getString(R.string.permission_request_title_generic))
            .setMessage(rationale ?: activity.getString(R.string.permission_request_title_generic))
            .setCancelable(false)
            .setPositiveButton(activity.getString(R.string.okay)) { _, _ ->
                requestPermissions()
            }
            .show()
    }

    private fun sendPositiveResult() {
        sendResultAndCleanUp(getPermissionList().associateWith { true })
    }

    private fun sendResultAndCleanUp(grandResults: Map<String, Boolean>) {
        callback(grandResults.all { it.value })
        detailedCallback(grandResults.mapKeys { Permission.from(it.key) })
        cleanUp()
    }

    private fun cleanUp() {
        requiredPermissions.clear()
        rationale = null
        callback = { }
        detailedCallback = { }
    }

    private fun requestPermissions() {
        permissionCheck.launch(getPermissionList())
    }

    private fun areAllPermissionsGranted(activity: FragmentActivity)
            = requiredPermissions. all { it.isGranted(activity) }

    private fun shouldShowPermissionRationale(activity: FragmentActivity)
            = requiredPermissions.any { it.requiresRationale(activity) }

    private fun getPermissionList()
            = requiredPermissions.flatMap { it.permissions.toList() }.toTypedArray()

    private fun Permission.isGranted(activity: FragmentActivity)
            = permissions.all { hasPermission(activity, it) }

    private fun Permission.requiresRationale(activity: FragmentActivity)
            = permissions.any { activity.shouldShowRequestPermissionRationale(it) }

    private fun hasPermission(activity: FragmentActivity, permission: String) =
        ContextCompat.checkSelfPermission(activity, permission) == PackageManager.PERMISSION_GRANTED
}