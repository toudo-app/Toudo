package com.toudo.core.ui

import android.content.Intent
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import com.toudo.core.navigation.DeepLinkDispatcher

abstract class AbstractToudoNavigationActivity: AbstractToudoWindowActivity(),
    DrawerLayout.DrawerListener, NavigationView.OnNavigationItemSelectedListener {

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        intent.let {
            DeepLinkDispatcher.dispatchIntent(it)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }

//    abstract fun processNavigationEvent(navigationEvent: NavigationEvents)

}