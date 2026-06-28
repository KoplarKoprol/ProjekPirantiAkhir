package com.example.projekuaspirantiba244_240040017

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var lvHistory: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.btn_halaman_c)

        lvHistory = findViewById(R.id.lvHistory)
        dbHelper = DatabaseHelper(this)

        displayData()
    }

    private fun displayData() {
        val data = dbHelper.getAllSensorData()
        val listItems = data.map { "${it.first} lx\n${it.second}" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listItems)
        lvHistory.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
