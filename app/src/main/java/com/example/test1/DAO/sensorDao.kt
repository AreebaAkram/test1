package com.example.test1.DAO

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.test1.sensors.model.SensorEntity

@Dao
interface SensorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sensorEntity: SensorEntity)

    @Query("SELECT * FROM sensor_table ORDER BY timestamp DESC LIMIT 1")
    fun getLatestSensor(): LiveData<SensorEntity>
}