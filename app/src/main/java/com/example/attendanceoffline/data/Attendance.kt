package com.example.attendanceoffline.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    tableName = "attendance",
    foreignKeys = [
        ForeignKey(entity = Employee::class, parentColumns = ["id"], childColumns = ["employeeDbId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class Attendance(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeDbId: Int, // Refers to Employee.id
    val date: Date, // Use Long converter
    val status: String, // "Prsent", "Late", "Absent"
    val checkInTime: Long, // timestamp
    val checkOutTime: Long, // timestamp
    val taAmount: Double = 0.0,
    val otHours: Double = 0.0,
    val otAmount: Double = 0.0
)
