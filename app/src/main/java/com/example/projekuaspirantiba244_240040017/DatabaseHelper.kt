package com.example.projekuaspirantiba244_240040017

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "sensor_db"
        private const val DATABASE_VERSION = 1
        const val TABLE_NAME = "sensor_data"
        const val COLUMN_ID = "id"
        const val COLUMN_VALUE = "value"
        const val COLUMN_TIMESTAMP = "timestamp"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_NAME ("
                + "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "$COLUMN_VALUE TEXT,"
                + "$COLUMN_TIMESTAMP DATETIME DEFAULT CURRENT_TIMESTAMP)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertSensorData(value: String): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(COLUMN_VALUE, value)
        return db.insert(TABLE_NAME, null, contentValues)
    }

    fun getAllSensorData(): List<Pair<String, String>> {
        val list = mutableListOf<Pair<String, String>>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COLUMN_TIMESTAMP DESC", null)
        if (cursor.moveToFirst()) {
            do {
                val value = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_VALUE))
                val timestamp = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP))
                list.add(Pair(value, timestamp))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}
