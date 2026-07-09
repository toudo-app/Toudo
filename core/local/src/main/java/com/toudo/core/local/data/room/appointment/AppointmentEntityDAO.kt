package com.toudo.core.local.data.room.appointment

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface AppointmentEntityDAO {
    @Query("SELECT * FROM appointments_table")
    suspend fun getAllAppointments(): List<AppointmentEntity>
//    suspend fun getAllAppointments(): Flow<List<AppointmentEntity>>

    @Insert
    suspend fun saveAppointment(appointment: AppointmentEntity)

    @Upsert
    suspend fun updateAppointment(appointment: AppointmentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAllAppointments(appointments: List<AppointmentEntity>)

    @Delete
    suspend fun deleteAppointment(appointment: AppointmentEntity)
}