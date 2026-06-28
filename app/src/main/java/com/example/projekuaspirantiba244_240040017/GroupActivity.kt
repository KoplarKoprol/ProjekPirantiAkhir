package com.example.projekuaspirantiba244_240040017

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class GroupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_group)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.btn_halaman_a)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
