package com.example.test1.sensors.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.test1.databinding.SensorActivityBinding
import com.example.test1.sensors.viewmodel.SensorViewModel

class SensorActivity : AppCompatActivity() {

    private lateinit var binding: SensorActivityBinding
    private val viewModel: SensorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SensorActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.latestSensor.observe(this) { sensor ->
            sensor?.let {
                binding.tvX.text = "X: ${it.x}"
                binding.tvY.text = "Y: ${it.y}"
                binding.tvZ.text = "Z: ${it.z}"
            }
        }

        viewModel.startGeneratingSensorValues()
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.stopGenerating()
    }
}
