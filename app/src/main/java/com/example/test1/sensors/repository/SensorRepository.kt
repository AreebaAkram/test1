package com.example.test1.sensors.repository

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.test1.DAO.SensorDao
import com.example.test1.sensors.model.SensorEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SensorRepository(private val dao: SensorDao) {

    val latestSensor = dao.getLatestSensor()

    suspend fun generateAndInsertSensorValue() {
        val timestamp = System.currentTimeMillis()
        val x = timestamp / 0.1
        val y = timestamp / 0.2
        val z = timestamp / (0.1 * 0.2)

        val sensorEntity = SensorEntity(
            timestamp = timestamp,
            x = x,
            y = y,
            z = z
        )

        withContext(Dispatchers.IO) {
            dao.insert(sensorEntity)
        }
    }
}
