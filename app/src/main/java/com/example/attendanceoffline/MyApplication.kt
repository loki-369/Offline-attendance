package com.example.attendanceoffline

import android.app.Application
import com.example.attendanceoffline.data.AppDatabase
import com.example.attendanceoffline.data.Repository

class MyApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { Repository(database.employeeDao(), database.attendanceDao()) }
}
