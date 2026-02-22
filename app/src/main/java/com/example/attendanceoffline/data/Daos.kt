package com.example.attendanceoffline.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import java.util.Date

@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employees ORDER BY name ASC")
    fun getAllEmployees(): kotlinx.coroutines.flow.Flow<List<Employee>>

    @Query("SELECT * FROM employees WHERE id = :id")
    suspend fun getEmployeeById(id: Int): Employee?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployee(employee: Employee)

    @Update
    suspend fun updateEmployee(employee: Employee)

    @Delete
    suspend fun deleteEmployee(employee: Employee)
}

@Dao
interface AttendanceDao {
    @Query("SELECT * FROM attendance ORDER BY date DESC")
    fun getAllAttendance(): kotlinx.coroutines.flow.Flow<List<Attendance>>
    
    @Query("SELECT * FROM attendance WHERE employeeDbId = :empId AND date BETWEEN :startDate AND :endDate")
    fun getAttendanceForEmployee(empId: Int, startDate: Date, endDate: Date): kotlinx.coroutines.flow.Flow<List<Attendance>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttendance(attendance: Attendance)

    @Update
    suspend fun updateAttendance(attendance: Attendance)

    @Delete
    suspend fun deleteAttendance(attendance: Attendance)

    @Query("SELECT * FROM attendance WHERE date = :forDate")
    fun getAttendanceByDate(forDate: Date): kotlinx.coroutines.flow.Flow<List<Attendance>>

    // Simple raw query for report sums
    @Query("SELECT SUM(taAmount) FROM attendance WHERE date BETWEEN :start AND :end")
    suspend fun getTotalTa(start: Date, end: Date): Double?

    @Query("SELECT SUM(otAmount) FROM attendance WHERE date BETWEEN :start AND :end")
    suspend fun getTotalOt(start: Date, end: Date): Double?
}
