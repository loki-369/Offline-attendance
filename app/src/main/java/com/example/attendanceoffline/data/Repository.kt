package com.example.attendanceoffline.data

import kotlinx.coroutines.flow.Flow
import java.util.Date

class Repository(private val employeeDao: EmployeeDao, private val attendanceDao: AttendanceDao) {

    val allEmployees: Flow<List<Employee>> = employeeDao.getAllEmployees()
    val allAttendance: Flow<List<Attendance>> = attendanceDao.getAllAttendance()

    suspend fun insertEmployee(employee: Employee) {
        employeeDao.insertEmployee(employee)
    }

    suspend fun updateEmployee(employee: Employee) {
        employeeDao.updateEmployee(employee)
    }

    suspend fun deleteEmployee(employee: Employee) {
        employeeDao.deleteEmployee(employee)
    }

    suspend fun insertAttendance(attendance: Attendance) {
        attendanceDao.insertAttendance(attendance)
    }

    suspend fun updateAttendance(attendance: Attendance) {
        attendanceDao.updateAttendance(attendance)
    }

    suspend fun deleteAttendance(attendance: Attendance) {
        attendanceDao.deleteAttendance(attendance)
    }
    
    fun getAttendanceForDate(date: Date): Flow<List<Attendance>> {
        return attendanceDao.getAttendanceByDate(date)
    }
}
