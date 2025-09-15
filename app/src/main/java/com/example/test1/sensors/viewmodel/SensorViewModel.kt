package com.example.test1.sensors.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.test1.DAO.LocalDatabase
import com.example.test1.sensors.model.SensorEntity
import com.example.test1.sensors.repository.SensorRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SensorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SensorRepository
    val latestSensor: LiveData<SensorEntity>

    private var generatorJob: Job? = null

    init {
        val dao = LocalDatabase.getDatabase(application).sensorDao()
        repository = SensorRepository(dao)
        latestSensor = repository.latestSensor
    }

    fun startGeneratingSensorValues() {
        generatorJob = viewModelScope.launch {
            while (true) {
                repository.generateAndInsertSensorValue()
                delay(1000)
            }
        }
    }

    fun stopGenerating() {
        generatorJob?.cancel()
    }
}
