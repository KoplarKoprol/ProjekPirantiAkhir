package com.example.projekuaspirantiba244_240040017

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var tvSensorValue: TextView
    private var currentValue: Float = 0f
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.btn_halaman_b)

        tvSensorValue = findViewById(R.id.tvSensorValue)
        val btnSave: Button = findViewById(R.id.btnSave)
        dbHelper = DatabaseHelper(this)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if (lightSensor == null) {
            tvSensorValue.text = getString(R.string.sensor_not_available)
        }

        btnSave.setOnClickListener {
            val id = dbHelper.insertSensorData(currentValue.toString())
            if (id != -1L) {
                Toast.makeText(this, getString(R.string.save_success), Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, getString(R.string.save_failed), Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
            currentValue = event.values[0]
            val prefix = getString(R.string.nilai_sensor_prefix)
            tvSensorValue.text = "$prefix$currentValue lx"
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
    }

    override fun onResume() {
        super.onResume()
        lightSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
