package com.example.attendanceoffline.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.*

object AttendanceLogic {

    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371 // Radius of the earth in km
        val dLat = deg2rad(lat2 - lat1)
        val dLon = deg2rad(lon2 - lon1)
        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(deg2rad(lat1)) * cos(deg2rad(lat2)) *
                sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return R * c // Distance in km
    }

    private fun deg2rad(deg: Double): Double {
        return deg * (Math.PI / 180)
    }

    fun calculateTA(distanceKm: Double, rate: Float): Double {
        return distanceKm * rate
    }

    fun calculateOT(checkOutTime: Long, officeEndTimeStr: String): Double {
        // Parse office end time for the SAME DAY as checkOutTime
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        val checkOutDate = Date(checkOutTime)
        
        val officeEnd = sdf.parse(officeEndTimeStr) ?: return 0.0
        
        // Construct office end time date object
        val officeEndDate = Date(checkOutTime)
        officeEndDate.hours = officeEnd.hours
        officeEndDate.minutes = officeEnd.minutes
        
        if (checkOutDate.after(officeEndDate)) {
             val diff = checkOutDate.time - officeEndDate.time
             return diff / (1000.0 * 60 * 60) // Hours
        }
        return 0.0
    }
    
    fun determineStatus(checkInTime: Long, officeStartTimeStr: String, gracePeriodMin: Int): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        val checkInDate = Date(checkInTime)
        val start = sdf.parse(officeStartTimeStr) ?: return "Absent"
        
        val startDate = Date(checkInTime)
        startDate.hours = start.hours
        startDate.minutes = start.minutes
        
        // Late threshold
        val lateThreshold = Date(startDate.time + (gracePeriodMin * 60 * 1000))

        return when {
            checkInDate.before(startDate) || checkInDate == startDate -> "On-Time"
            checkInDate.before(lateThreshold) || checkInDate == lateThreshold -> "Late"
            else -> "Absent"
        }
    }
}
