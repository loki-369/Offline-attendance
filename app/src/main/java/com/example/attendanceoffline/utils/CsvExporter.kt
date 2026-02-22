package com.example.attendanceoffline.utils

import android.content.Context
import android.os.Environment
import android.util.Log
import com.example.attendanceoffline.data.Attendance
import com.example.attendanceoffline.data.Employee
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CsvExporter {

    fun exportAttendance(context: Context, attendanceList: List<Attendance>, employees: List<Employee>): File? {
        try {
            val fileName = "Attendance_Report_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}.csv"
            val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)
            
            val writer = FileWriter(file)
            writer.append("Date,Employee ID,Name,Status,CheckIn,CheckOut,TA,OT Hours,OT Amount\n")
            
            val empMap = employees.associateBy { it.id }
            val sdfDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val sdfTime = SimpleDateFormat("HH:mm", Locale.getDefault())

            for (att in attendanceList) {
                val emp = empMap[att.employeeDbId]
                val name = emp?.name ?: "Unknown"
                val empId = emp?.employeeId ?: "N/A"
                
                writer.append("${sdfDate.format(att.date)},$empId,$name,${att.status},${sdfTime.format(Date(att.checkInTime))},${sdfTime.format(Date(att.checkOutTime))},${att.taAmount},${att.otHours},${att.otAmount}\n")
            }
            
            writer.flush()
            writer.close()
            return file
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }
}
