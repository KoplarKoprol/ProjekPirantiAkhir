package com.example.projekuaspirantiba244_240040017

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.btnHalamanA).setOnClickListener {
            startActivity(Intent(this, GroupActivity::class.java))
        }

        findViewById<Button>(R.id.btnHalamanB).setOnClickListener {
            startActivity(Intent(this, SensorActivity::class.java))
        }

        findViewById<Button>(R.id.btnHalamanC).setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}
