package com.toudo.core.local.data.room

import android.util.Log
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.AutoMigrationSpec
import androidx.sqlite.db.SupportSQLiteDatabase
import com.toudo.core.local.data.room.appointment.AppointmentEntity
import com.toudo.core.local.data.room.appointment.AppointmentEntityDAO
import com.toudo.core.local.data.room.message.MessageEntity
import com.toudo.core.local.data.room.message.MessageEntityDAO
import com.toudo.core.local.data.room.notification.NotificationEntity
import com.toudo.core.local.data.room.notification.NotificationEntityDAO
import com.toudo.core.local.data.room.user.UserEntity
import com.toudo.core.local.data.room.user.UserEntityDAO
import com.toudo.core.utils.ToudoLogger

@Database(
    entities = [AppointmentEntity::class, MessageEntity::class, NotificationEntity::class, UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ToudoRoomDB: RoomDatabase() {
    abstract fun userEntityDAO(): UserEntityDAO
    abstract fun appointmentsEntityDAO(): AppointmentEntityDAO
    abstract fun notificationsEntityDAO(): NotificationEntityDAO
    abstract fun messageEntityDAO(): MessageEntityDAO

    class MyAutoMigration: AutoMigrationSpec {
        override fun onPostMigrate(db: SupportSQLiteDatabase) {
            super.onPostMigrate(db)
            ToudoLogger.logAndroidEvent(
                "ToudoRoomDB::MyAutoMigration::onPostMigrate()",
                Log.INFO,
                "Auto-Migration from v1 to v2 completed successfully!"

            )
        }
    }

}