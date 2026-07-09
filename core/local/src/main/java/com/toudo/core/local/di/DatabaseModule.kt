package com.toudo.core.local.di

import android.content.Context
import android.util.Log
import androidx.room.Room
import com.toudo.core.local.data.room.ToudoRoomDB
import com.toudo.core.local.data.room.ToudoRoomDBRepository
import com.toudo.core.local.data.room.appointment.AppointmentEntityDAO
import com.toudo.core.local.data.room.IAppointmentsLocalDataSource
import com.toudo.core.local.data.room.IMessagesLocalDataSource
import com.toudo.core.local.data.room.INotificationsLocalDataSource
import com.toudo.core.local.data.room.message.MessageEntityDAO
import com.toudo.core.local.data.room.notification.NotificationEntityDAO
import com.toudo.core.local.data.room.user.UserEntityDAO
import com.toudo.core.local.data.sharedprefs.SharedPrefsStorage
import com.toudo.core.utils.ToudoLogger
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.Executors
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DatabaseModule {

    companion object {
        @Provides
        @Singleton
        fun provideSharedPrefsStorage(@ApplicationContext appContext: Context) =
            SharedPrefsStorage(appContext)

        @Provides
        @Singleton
        // TODO: handle migration, consider setting a directory to Room to use to export schema
        //       so you can check the current schema into your version control system. what??
        fun provideRoomDatabase(@ApplicationContext context: Context): ToudoRoomDB =
            Room.databaseBuilder(context, ToudoRoomDB::class.java, "toudo_room_database")
                .fallbackToDestructiveMigration(false)
                .setQueryCallback( { query, bindArgs ->
                    ToudoLogger.logAndroidEvent("ToudoRoomDatabaseMigration", Log.INFO, "Executing: $query")
                    if(bindArgs.isEmpty()) {
                        ToudoLogger.logAndroidEvent(
                            "DatabaseModule::provideRoomDatabase.setQueryCallback()::toudo_room_database",
                            Log.INFO,
                            "query: $query || args: $bindArgs"
                        )
                    }
                },
                    Executors.newSingleThreadExecutor()
                ).build()

        @Provides
        @Singleton
        fun provideAppointmentDataDao(database: ToudoRoomDB): AppointmentEntityDAO =
            database.appointmentsEntityDAO()

        @Provides
        @Singleton
        fun provideMessageDataDao(database: ToudoRoomDB): MessageEntityDAO =
            database.messageEntityDAO()

        @Provides
        @Singleton
        fun provideNotificationDataDao(database: ToudoRoomDB): NotificationEntityDAO =
            database.notificationsEntityDAO()

        @Provides
        @Singleton
        fun provideUserDataDao(database: ToudoRoomDB): UserEntityDAO =
            database.userEntityDAO()
    }

    @Binds
    @Singleton
    abstract fun bindAppointmentsLocalDataSource(appointmentsLocalDataSource: ToudoRoomDBRepository): IAppointmentsLocalDataSource

    @Binds
    @Singleton
    abstract fun bindMessagesLocalDataSource(messagesLocalDataSource: ToudoRoomDBRepository): IMessagesLocalDataSource

    @Binds
    @Singleton
    abstract fun bindNotificationsLocalDataSource(notificationsLocalDataSource: ToudoRoomDBRepository): INotificationsLocalDataSource

}