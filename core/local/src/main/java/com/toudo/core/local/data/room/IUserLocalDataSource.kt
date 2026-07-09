package com.toudo.core.local.data.room

import com.toudo.core.domain.model.BaseUser
import com.toudo.core.domain.model.DataResult

// retrieves customer information for merchants and merchant information for customers
interface IUserLocalDataSource {
    suspend fun saveUsersList(notificationsList: List<BaseUser>)
    suspend fun updateUserDetails(notification: BaseUser)
    suspend fun retrieveAllUsers(): DataResult<List<BaseUser>>
}