package com.example.snclock.presentation

import android.app.Application
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.math.sqrt

//class HeartRateViewModel(application: Application) :
//    AndroidViewModel(application), SensorEventListener {
//
//    private val sensorManager =
//        application.getSystemService(SensorManager::class.java)
//
//    private val heartRateSensor: Sensor? =
//        sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE)
//
//    private val _bpm = MutableStateFlow<Int?>(null)
//    val bpm: StateFlow<Int?> = _bpm
//
//    fun startMeasurement() {
//        heartRateSensor?.let {
//            sensorManager.registerListener(
//                this,
//                it,
//                SensorManager.SENSOR_DELAY_NORMAL
//            )
//        }
//    }
//
//    fun stopMeasurement() {
//        sensorManager.unregisterListener(this)
//    }
//
//    override fun onSensorChanged(event: SensorEvent?) {
//        if (event?.sensor?.type == Sensor.TYPE_HEART_RATE) {
//            _bpm.value = event.values[0].toInt()
//        }
//    }
//
//    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
//}
class HeartRateViewModel(application: Application) :
    AndroidViewModel(application), SensorEventListener {

    private val sensorManager =
        application.getSystemService(SensorManager::class.java)

    // ❤️ Kalp Atışı Sensörü
    private val heartRateSensor =
        sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE)

    // 📉 İvmeölçer
    private val accelerometer =
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private val _bpm = MutableStateFlow<Int?>(null)
    val bpm: StateFlow<Int?> = _bpm

    private val _acceleration = MutableStateFlow(0f)
    val acceleration: StateFlow<Float> = _acceleration

    fun startMeasurement() {
        heartRateSensor?.let {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }

        accelerometer?.let {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_GAME
            )
        }
    }

    fun stopMeasurement() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        when (event?.sensor?.type) {

            // ❤️ BPM
            Sensor.TYPE_HEART_RATE -> {
                _bpm.value = event.values[0].toInt()
            }

            // 📉 İVME
            Sensor.TYPE_ACCELEROMETER -> {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]

                val magnitude = sqrt(x*x + y*y + z*z)
                _acceleration.value = magnitude
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}