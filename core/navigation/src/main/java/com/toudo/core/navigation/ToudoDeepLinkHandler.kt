package com.toudo.core.navigation

import android.content.Intent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * DeeplinkHandler for :core:navigation Module. Right now this includes deeplink handling for
 * App and :feature:auth modules.
 */
class ToudoDeepLinkHandler @Inject constructor(
    /*private val mainActivity: MainActivity*/): IDeepLinkHandler {
    //TODO: automate scheme dependent on type of user?? or type of deep link
    //should this be a resource??
    override fun getScheme(): String = "com.toudo.app"

    override fun onNewIntent(intent: Intent) {
        //TODO: add log
        val uri = intent.data ?: return
        when(uri.host) {
            "mainActivity"  ->  when(uri.lastPathSegment) {
                "home"  ->  {
                    intent.extras?.let { extras ->
//                        //TODO: should this be moved into viewmodel. REVISIT
//                        val currentUser: BaseUser? = extras.getParcelable("userData")
//                        //TODO: implement usage of Dispatchers.IO
//                        CoroutineScope(Dispatchers.IO).launch {
//                            sharedPrefs.setCurrentUser(currentUser)
//                        }
//                        mainActivity.notifyStateOfSuccessfulLogin()
                    }
                }
                //used when new appointment updates are presented through a FCM notification. this would
                //open up the application from a system notification
                "appointments"  ->  {}
                //used when new message updates are presented through a FCM notification. this would
                //                //open up the application from a system notification
                "inbox"         ->  {}
                //used when any new updates (appointments or inbox) are presented through a FCM notification
                //this would open up the application from a system notification
                "notifications" ->  {}
            }
            /**
             * TODO: consider isolating various activities into separate classes. REVISIT
             * should this section have its own handler ex. `ToudoAuthDeepLinkHandler` and should
             * this whole package be moved to core
             */
            "authActivity"          ->  when(uri.lastPathSegment) {
                //should information be remembered when logging in, so that user does not need to
                //refresh or request any data AGAIN
                "signIn"        ->  {}
                //should information be saved before logging out, so that user does not need to
                //react any necessary steps
                "signOut"       ->  {}
                //should any navigation information be remembered, so that user can be redirected
                //back to where they were previously, before creating an account, ensuring that
                //they are back to the position of account creation curiosity, which was led by some
                //feature in the app
                "createAccount" ->  {}
                "manageAccount" ->  {}
            }
        }
    }
}