package com.toudo.core.network.data.model

object NetworkConstants {

    // sync time
    const val APPOINTMENT_STALE_MS = 15 * 60 * 1000L    // 15 minutes
    const val NOTIFICATIONS_STALE_MS = 60 * 1000L   // 1 minute
    const val INBOX_STALE_MS = 5 * 60 * 1000L   // 5 minutes

    const val API_BASE_URL_PLACEHOLDER = "https://test.base.url.com/testurl"

    const val FIRESTORE_APPOINTMENTS_COLLECTIONS_URL = "appointments"
    const val FIRESTORE_AUTH_COLLECTIONS_URL = "auth"  // TODO: Revisit. placeholder example for now. do we need this?
    const val FIRESTORE_INVOICES_COLLECTIONS_URL = "invoices"  //temp for now.
    const val FIRESTORE_MESSAGES_COLLECTIONS_URL = "messages"
    const val FIRESTORE_REVIEWS_COLLECTIONS_URL = "reviews"
    const val FIRESTORE_USERS_COLLECTIONS_URL = "users"
}