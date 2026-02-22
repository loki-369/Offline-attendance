package com.example.attendanceoffline.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.attendanceoffline.data.Attendance
import com.example.attendanceoffline.data.Employee
import com.example.attendanceoffline.data.Repository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Date

class MainViewModel(private val repository: Repository) : ViewModel() {

    val allEmployees: StateFlow<List<Employee>> = repository.allEmployees
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allAttendance: StateFlow<List<Attendance>> = repository.allAttendance
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertEmployee(employee: Employee) = viewModelScope.launch {
        repository.insertEmployee(employee)
    }

    fun updateEmployee(employee: Employee) = viewModelScope.launch {
        repository.updateEmployee(employee)
    }

    fun deleteEmployee(employee: Employee) = viewModelScope.launch {
        repository.deleteEmployee(employee)
    }

    fun insertAttendance(attendance: Attendance) = viewModelScope.launch {
        repository.insertAttendance(attendance)
    }

    fun updateAttendance(attendance: Attendance) = viewModelScope.launch {
        repository.updateAttendance(attendance)
    }

    fun deleteAttendance(attendance: Attendance) = viewModelScope.launch {
        repository.deleteAttendance(attendance)
    }
    
    // For specific date filtering, we might want to keep it as Flow or separate StateFlow
    // But for simplicity in this offline app, filtering in memory or UI is often acceptable if data size is small.
    // However, to be "perfect", we should expose a function that returns a Flow.
    fun getAttendanceForDate(date: Date) = repository.getAttendanceForDate(date)
}

class MainViewModelFactory(private val repository: Repository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
