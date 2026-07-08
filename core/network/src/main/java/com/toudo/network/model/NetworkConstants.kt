package com.toudo.network.model

object NetworkConstants {

    // sync time
    const val APPOINTMENT_STALE_MS = 15 * 60 * 1000L    // 15 minutes
    const val NOTIFICATIONS_STALE_MS = 60 * 1000L   // 1 minute
    const val INBOX_STALE_MS = 5 * 60 * 1000L   // 5 minutes

    const val USER_PATH = "/users"  //TODO: Revisit. placeholder example for now
    const val AUTH_PATH = "/auth"   //TODO: Revisit. placeholder example for now
}