package com.toudo.core.navigation

import android.content.Intent
import kotlin.collections.containsKey
import kotlin.collections.get

/**
 * Singleton until migrated to hilt
 */
object DeepLinkDispatcher {

    private val schemeMap = HashMap<String, IDeepLinkHandler>()

    fun addHandler(handler: IDeepLinkHandler) {
        synchronized(this) {
            schemeMap[handler.getScheme()] = handler
        }
    }

    fun removeHandler(handler: IDeepLinkHandler) {
        synchronized(this) {
            schemeMap.values.removeIf{ it == handler }
        }
    }

    fun dispatchIntent(intent: Intent) {
        // add long
        val uri = intent.data ?:let {
            //TODO:add log
            return
        }

        synchronized(this) {
            val handler = schemeMap[uri.scheme] ?: let {
                //TODO:add log
                return
            }

            handler.onNewIntent(intent)
        }
    }

    fun isIntentSupported(intent: Intent): Boolean {
        val uri = intent.data ?: let {
            //TODO:add log
            return false
        }

        return synchronized(this) {
            schemeMap.containsKey(uri.scheme)
        }
    }

}