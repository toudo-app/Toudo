package com.toudo.core.utils

import android.annotation.SuppressLint
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteFullException
import android.net.http.HttpException
import android.util.Log
import org.json.JSONException
import java.io.IOException
import java.lang.Exception
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.security.GeneralSecurityException
import javax.crypto.AEADBadTagException

/**
 * Object to handle various logging APIs. For now we are just using
 * android logger, but eventually we would need to encompass logging for
 * app/user analytics, add analytics, etc
 * TODO: At which point this should be switched to a factory class possibly...
 *
 * potential logging APIs : Crashlytics, mParticle, New Relic
 */
object ToudoLogger {

    fun logAndroidEvent(tag: String,
                        type: Int,
                        functionMsg: String,
                        exceptionContext: String? = null,
                        data: String? = null,
                        exception: Exception? = null) {
        val exceptionContext = exceptionContext?: run { exception?.let { getExceptionContextMessage(exception = it, functionMsg = functionMsg) } ?: functionMsg }
        val fullLogMessage = "$tag: $exceptionContext ${data?.let { ": data: $it" }}"

        when(type) {
            Log.INFO        ->   Log.i(tag, fullLogMessage, exception)
            Log.DEBUG       ->   Log.d(tag, fullLogMessage, exception)
            Log.ERROR       ->   Log.e(tag, fullLogMessage, exception)
            Log.VERBOSE     ->   Log.v(tag, fullLogMessage, exception)
            Log.WARN        ->   Log.w(tag, fullLogMessage, exception)
        }
    }

    @SuppressLint("NewApi")
    private fun getExceptionContextMessage(exception: Exception, functionMsg: String? = null): String = when(exception) {
        is SocketTimeoutException -> "Server timed out - check backend performance. $functionMsg"
        is UnknownHostException  ->  "No internet connection or server not found. $functionMsg"
        is HttpException  ->  "A server-side or client-side HTTP error has occurred. $functionMsg"
        is IOException  ->  "A problem with the underlying network connectivity or an issue during an input/output operation has occurred. $functionMsg"
        is SQLiteFullException  ->  "Device storage is completely full - cannot save local data. $functionMsg"
        is SQLiteConstraintException  ->  "Primary key conflict or foreign key violation during 'saveToLocal()' function execution - check for Duplicate IDs. $functionMsg"
        is SQLiteException  ->  "Database is corrupted or migration failed. $functionMsg"
        is AEADBadTagException -> "Encrypted data corrupted - resetting prefs. $functionMsg"
        is GeneralSecurityException  ->  "KeyStore failure - Encryption keys may be invalid. $functionMsg"
        is JSONException  ->  "Database is corrupted or migration failed. $functionMsg"
        else  ->  {
            val className = exception.javaClass.name
            when {
                // Gson or Moshi exceptions
                className.contains("JsonSyntaxException") -> "Malformed JSON: The server returned invalid formatting. $functionMsg"
                className.contains("JsonDataException") -> "Schema Mismatch: The JSON structure doesn't match our data model. $functionMsg"
                // Firebase exceptions
                className.contains("FirebaseFirestoreException") -> "Firestore Error: Permission denied or service unavailable. $functionMsg"
                className.contains("firebase", ignoreCase = true) -> "Firebase Error: ${exception.localizedMessage}. $functionMsg"
                className.contains("sqlite", ignoreCase = true) -> "Database Error. $functionMsg"
                else -> "Unexpected Error. $functionMsg"
            }
        }
    }

}