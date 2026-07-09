package com.toudo.core.local.data.room.user

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.toudo.core.domain.model.BaseUser

// TODO: Room Entities only accept primitives as their variable types.
//       REVISIT. currently objects are converted to strings or commented out.
//       Fill out the rest
@Entity(tableName = "users_table")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    @ColumnInfo(name = "user_id") val userId: String? = null,
    @ColumnInfo(name = "first_name") val firstName: String? = null,
    @ColumnInfo(name = "last_name") val lastName: String? = null
)

fun UserEntity.toBaseUser(): BaseUser = BaseUser(
    firstName = this.firstName,
    lastName = this.lastName
)

fun BaseUser.toUserEntity(): UserEntity =
    UserEntity(
        firstName = this.firstName,
        lastName = this.lastName
    )
