package com.toudo.core.navigation

import android.content.Intent

interface IDeepLinkHandler {
    fun getScheme(): String
    fun onNewIntent(intent: Intent)
}