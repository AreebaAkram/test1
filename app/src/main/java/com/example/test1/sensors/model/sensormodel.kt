package com.example.test1.sensors.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sensor_table")
data class SensorEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val x: Double,
    val y: Double,
    val z: Double
)
