package com.example.attendanceoffline.utils

import android.content.Context
import android.content.SharedPreferences

class SettingsManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("admin_prefs", Context.MODE_PRIVATE)

    var officeStartTime: String
        get() = prefs.getString("start_time", "09:00") ?: "09:00"
        set(value) = prefs.edit().putString("start_time", value).apply()

    var officeEndTime: String
        get() = prefs.getString("end_time", "17:00") ?: "17:00"
        set(value) = prefs.edit().putString("end_time", value).apply()

    var gracePeriodMinutes: Int
        get() = prefs.getInt("grace_period", 30)
        set(value) = prefs.edit().putInt("grace_period", value).apply()

    var taRatePerKm: Float
        get() = prefs.getFloat("ta_rate", 10.0f)
        set(value) = prefs.edit().putFloat("ta_rate", value).apply()

    var otRatePerHour: Float
        get() = prefs.getFloat("ot_rate", 50.0f)
        set(value) = prefs.edit().putFloat("ot_rate", value).apply()

    var officeLat: Double
        get() = prefs.getString("office_lat", "0.0")?.toDoubleOrNull() ?: 0.0
        set(value) = prefs.edit().putString("office_lat", value.toString()).apply()

    var officeLon: Double
        get() = prefs.getString("office_lon", "0.0")?.toDoubleOrNull() ?: 0.0
        set(value) = prefs.edit().putString("office_lon", value.toString()).apply()

    companion object {
        const val ADMIN_USERNAME = "admin"
        const val ADMIN_DEFAULT_PASS = "admin123"
    }

    fun checkLogin(user: String, pass: String): Boolean {
        // Simple hardcoded for single admin as requested, or could store hash
        val storedPass = prefs.getString("admin_pass", ADMIN_DEFAULT_PASS)
        return user == ADMIN_USERNAME && pass == storedPass
    }
    
    fun setAdminPassword(newPass: String) {
        prefs.edit().putString("admin_pass", newPass).apply()
    }
}
