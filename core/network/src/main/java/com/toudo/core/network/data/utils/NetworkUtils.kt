package com.toudo.core.network.data.utils

import android.util.Log
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.gson.JsonSyntaxException
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import okio.EOFException
import java.net.ConnectException

internal fun logCaughtNetworkExceptions(tag: String, logType: Int, functionMsg: String, e: Exception) {
    val exceptionContextMessage: String = when(e) {
        is ConnectException ->  "Could not connect to the server. $functionMsg"
        is JsonSyntaxException ->  "Malformed Response: The server returned invalid data format. Data parsing failed: Server/App schema mismatch. $functionMsg"
        is EOFException ->  "The server returned an empty response. $functionMsg"
        is FirebaseFirestoreException ->  "Firestore Error: Access denied or service unavailable. Potential Cause: Permission rules block access or device is offline too long. $functionMsg"
        is FirebaseAuthInvalidUserException ->  "Account Error: This user no longer exists. Potential Cause: User account has been disabled or deleted. $functionMsg"
        is FirebaseAuthInvalidCredentialsException ->  "Invalid Credentials: Check your login details. Potential Cause: Wrong password or malformed email/phone number. $functionMsg"
        is FirebaseAuthUserCollisionException ->  "Email Taken: An account already exists with this email. Potential Cause: Trying to sign up with an email that is already taken. $functionMsg"
        is FirebaseAuthRecentLoginRequiredException ->  "Security: Please log in again to perform this action. Potential Cause: Sensitive actions (like deleting account) need a fresh login. $functionMsg"
        is FirebaseNetworkException ->  "Network Error: Could not reach Firebase servers. Potential Cause: No connection specifically when talking to Firebase services. $functionMsg"
        is FirebaseTooManyRequestsException ->  "Too many attempts: Please try again later. Potential Cause: Rate limiting (usually from too many SMS or login attempts). $functionMsg"
        else -> functionMsg
    }

    logAndroidEvent(
        tag = tag,
        functionMsg = exceptionContextMessage,
        exception = e,
        type = Log.ERROR
    )
}