package com.toudo.core.network.data.firebase

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.toudo.core.domain.firebase.IFcmTokenManager
import com.toudo.core.utils.ToudoLogger.logAndroidEvent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * FCM Tokens become stale after 30 days and expired after 270 days. When tokens are stale
 * messages might still be queued but delivery becomes unlikely. When tokens are expired, FCM
 * invalidates the token, rejecting any new sends
 */
const val FCM_TOKEN_UPDATE_BUFFER_TIME = 2160000000L    // 25 days in milliseconds
const val FCM_TOKEN_STALE_TIME = 2592000000L    // 30 days in milliseconds
const val FCM_TOKEN_EXPIRY_TIME = 23328000000L  // 270 days in milliseconds

/**
 * Firebase Cloud Messaging service class in charge of creating and persisting tokens
 * both locally and on the network. As mentioned above, tokens become stale after 30 days and
 * expired after 270 days of inactivity. Tokens can change or refresh due to: app
 * uninstall/reinstall, clearing app data, app restoration on a new device, or significant
 * FCM infrastructure changes.
 */
@AndroidEntryPoint
class ToudoFirebaseMessagingService: FirebaseMessagingService() {

    private val TAG = this::class.java.name
    @Inject
    lateinit var fcmTokenManager: IFcmTokenManager
    private fun needsToScheduled() = true

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        logAndroidEvent(TAG, Log.INFO, "onMessageReceived():: From: ${message.from}{}")

        //check if message contains a data payload
        if(message.data.isNotEmpty()) {
            logAndroidEvent(TAG, Log.INFO, "onMessageReceived()::", data = message.data.toString())
            //check if data needs to be processed by long running job
            if(needsToScheduled()) {
                // for long-running tasks (10 seconds or more) use WorkManager
                scheduleJob()
            } else {
                // handle message within 10 seconds
                handleNow()
            }

            //TODO: REVISIT
            message.notification?.body?.let {
                sendNotification(it)
            }
        }

        //check if message contains a notification payload
        message.notification?.let {
            logAndroidEvent(TAG, Log.DEBUG,"onMessageReceived():: ${it.body}")
        }

        // Also if you intend on generating your own notifications as a result of a received FCM
        // message, here is where that should be initiated. See sendNotification method below.
    }

    /**
     * Called if the FCM registration token is updated. This may occur if the security of
     * the previous token had been compromised. Note that this is called when the
     * FCM registration token is initially generated so this is where you would retrieve the token.
     */
    override fun onNewToken(token: String) {
        logAndroidEvent(TAG, Log.DEBUG, "Refreshed token: $token")

        // If you want to send messages to this application instance or
        // manage this apps subscriptions on the server side, send the
        // FCM registration token to your app server.
        val currentTimeStamp = System.currentTimeMillis()
        sendRegistrationToServer(token, currentTimeStamp)
        persistTokenLocally(token, currentTimeStamp)
    }

    private fun scheduleJob() {
        // [START dispatch_job]
        val work = OneTimeWorkRequest.Builder(MyWorker::class.java)
            .build()
        WorkManager.getInstance(this)
            .beginWith(work)
            .enqueue()
        // [END dispatch_job]
    }

    private fun handleNow() {
        logAndroidEvent(TAG, Log.DEBUG, "handleNow():: Short lived task is done")
    }

    private fun sendRegistrationToServer(token: String, timeStamp: Long) {
        fcmTokenManager.sendRegistrationToServer(token, timeStamp)
    }

    private fun persistTokenLocally(token: String, timeStamp: Long) {
        fcmTokenManager.saveTokenToLocal(token, timeStamp)
    }

    private fun sendNotification(messageBody: String) {
        fcmTokenManager.updateFCMTokenTimeStamp()
        //TODO: Parse data and handle deep link appropriately. TESTING FOR NOW
//        val intent = Intent(this, MainActivity::class.java)
        //TODO: REVISIT. hardcoding 'appointments' uri end path for now. should automatically
        //      append specific end path from FCM notification information
        val intent = Intent("toudo.application.VIEW", Uri.parse("com.toudo.app://mainActivity/appointments"))
        // If the activity being launched is already running in the current task, then instead of
        // launching a new instance of that activity, all of the other activities on top of it
        // will be closed and this Intent will be delivered to the (now on top) old activity
        // as a new Intent.
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        val requestCode = 0
        val pendingIntent = PendingIntent.getActivity(this, requestCode, intent, PendingIntent.FLAG_IMMUTABLE)

        //TODO: identify and instantiate which specific channel should be used for the notification.
        //      notification channels can be different for appointment updates, message updates, etc.
        //      users can then manage these channels in settings to silence non-essential alerts while
        //      keeping non-essential alerts while keeping important ones, preventing notification
        //      overload. rudimentary enum class created below
        //TODO: Create appropriate Notification.Action objects and set `setAuthenticationRequired()`
        //      in the notifications builder object
        val channelId = "fcm_default_channel"
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val notificationsBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(com.toudo.core.ui.R.drawable.toudo_logo)
            .setContentTitle("FCM Message")
            .setContentText(messageBody)
            .setAutoCancel(true)
            .setSound(defaultSoundUri)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)   //REVISIT
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // notification channel needed since android Oreo
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Channel human readable title",
                NotificationManager.IMPORTANCE_HIGH)
            notificationManager.createNotificationChannel(channel)
        }

        val notificationId = 0
        notificationManager.notify(notificationId, notificationsBuilder.build())
    }

    internal class MyWorker(appContext: Context, workerParams: WorkerParameters) : Worker(appContext, workerParams) {
        override fun doWork(): Result {
            // TODO(developer): add long running task here.
            return Result.success()
        }
    }

}

enum class NotificationChannels {
    APPOINTMENT_UPDATES,
    INBOX_UPDATES;

    companion object {
        fun toString(notifChannel: NotificationChannels): String {
            return when(notifChannel) {
                APPOINTMENT_UPDATES ->  "appointment_updates"
                INBOX_UPDATES       ->  "inbox_updates"
            }
        }
    }
}