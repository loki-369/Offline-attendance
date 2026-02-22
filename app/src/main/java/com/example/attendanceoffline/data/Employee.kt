package com.example.attendanceoffline.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeId: String,  // Unique alphanumeric
    val name: String,
    val phone: String? = null,
    val homeLat: Double = 0.0,
    val homeLon: Double = 0.0,
    val isActive: Boolean = true
)
