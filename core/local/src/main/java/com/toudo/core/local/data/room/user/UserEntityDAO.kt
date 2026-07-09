package com.toudo.core.local.data.room.user

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface UserEntityDAO {
    //placeholder. would never actually be required to get all users
    @Query("SELECT * FROM users_table")
    fun getAllUsers(): List<UserEntity>

    @Insert
    suspend fun saveUser(user: UserEntity)

    @Upsert
    suspend fun updateUser(user: UserEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAllUsers(users: List<UserEntity>)

    @Delete
    suspend fun deleteUser(user: UserEntity)
}