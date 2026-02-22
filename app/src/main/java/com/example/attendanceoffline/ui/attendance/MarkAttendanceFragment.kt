package com.example.attendanceoffline.ui.attendance

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.attendanceoffline.MyApplication
import com.example.attendanceoffline.R
import com.example.attendanceoffline.data.Attendance
import com.example.attendanceoffline.data.Employee
import com.example.attendanceoffline.databinding.FragmentMarkAttendanceBinding
import com.example.attendanceoffline.utils.AttendanceLogic
import com.example.attendanceoffline.utils.SettingsManager
import com.example.attendanceoffline.viewmodels.MainViewModel
import com.example.attendanceoffline.viewmodels.MainViewModelFactory
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date
import java.util.Locale

class MarkAttendanceFragment : Fragment() {

    private var _binding: FragmentMarkAttendanceBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((requireActivity().application as MyApplication).repository)
    }

    private var selectedEmployee: Employee? = null
    private val cal = Calendar.getInstance()
    private var checkInTime: Long = 0
    private var checkOutTime: Long = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMarkAttendanceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val settingsManager = SettingsManager(requireContext())
        
        // Pre-fill Destination with Default Office Location
        binding.etDestLat.setText(settingsManager.officeLat.toString())
        binding.etDestLon.setText(settingsManager.officeLon.toString())

        // Setup Spinner with StateFlow collection
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allEmployees.collect { employees ->
                    if (employees.isNotEmpty()) {
                        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, employees.map { it.name })
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                        binding.spinnerEmployee.adapter = adapter
                    }
                }
            }
        }
        
        // Date Picker
        binding.btnDate.setOnClickListener {
            DatePickerDialog(requireContext(), { _, year, month, day ->
                cal.set(year, month, day)
                binding.btnDate.text = "$day/${month + 1}/$year"
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
        }
        
        // Time Pickers
        binding.btnCheckIn.setOnClickListener {
            TimePickerDialog(requireContext(), { _, hour, minute ->
                val ci = Calendar.getInstance()
                ci.timeInMillis = cal.timeInMillis
                ci.set(Calendar.HOUR_OF_DAY, hour)
                ci.set(Calendar.MINUTE, minute)
                checkInTime = ci.timeInMillis
                binding.btnCheckIn.text = String.format("%02d:%02d", hour, minute)
                
                // Update Status preview
                val status = AttendanceLogic.determineStatus(checkInTime, settingsManager.officeStartTime, settingsManager.gracePeriodMinutes)
                binding.tvStatus.text = "${getString(R.string.status_label)} $status"
                
            }, 9, 0, true).show()
        }

        binding.btnCheckOut.setOnClickListener {
            TimePickerDialog(requireContext(), { _, hour, minute ->
                val co = Calendar.getInstance()
                co.timeInMillis = cal.timeInMillis
                co.set(Calendar.HOUR_OF_DAY, hour)
                co.set(Calendar.MINUTE, minute)
                checkOutTime = co.timeInMillis
                binding.btnCheckOut.text = String.format("%02d:%02d", hour, minute)
            }, 17, 0, true).show()
        }

        // Handle Distance Input Toggle
        binding.toggleDist.addOnButtonCheckedListener { group, checkedId, isChecked ->
            if (isChecked) {
                if (checkedId == R.id.btnDistLatLong) {
                    binding.llLatLong.visibility = View.VISIBLE
                    binding.tilTotalDist.visibility = View.GONE
                } else if (checkedId == R.id.btnDistTotal) {
                    binding.llLatLong.visibility = View.GONE
                    binding.tilTotalDist.visibility = View.VISIBLE
                }
            }
        }

        binding.btnSaveAttendance.setOnClickListener {
            val empPos = binding.spinnerEmployee.selectedItemPosition
            if (empPos == -1) return@setOnClickListener
            
            val employees = viewModel.allEmployees.value
            if (employees.isEmpty()) return@setOnClickListener
            
            selectedEmployee = employees[empPos]
            
            if (checkInTime == 0L || checkOutTime == 0L) {
                Toast.makeText(context, getString(R.string.set_times_warning), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val status = AttendanceLogic.determineStatus(checkInTime, settingsManager.officeStartTime, settingsManager.gracePeriodMinutes)
            val otHours = AttendanceLogic.calculateOT(checkOutTime, settingsManager.officeEndTime)
            
            // Calculate Distance based on user selection
            val dist: Double
            if (binding.toggleDist.checkedButtonId == R.id.btnDistLatLong) {
                // Get Destination Coordinates from Input (Default or Custom Site)
                val destLat = binding.etDestLat.text.toString().toDoubleOrNull() ?: settingsManager.officeLat
                val destLon = binding.etDestLon.text.toString().toDoubleOrNull() ?: settingsManager.officeLon
                
                dist = AttendanceLogic.calculateDistance(destLat, destLon, selectedEmployee!!.homeLat, selectedEmployee!!.homeLon)
            } else {
                // Manual Distance Input
                dist = binding.etTotalDist.text.toString().toDoubleOrNull() ?: 0.0
            }
            
            val ta = AttendanceLogic.calculateTA(dist, settingsManager.taRatePerKm)
            
            val attendance = Attendance(
                employeeDbId = selectedEmployee!!.id,
                date = cal.time,
                status = status,
                checkInTime = checkInTime,
                checkOutTime = checkOutTime,
                taAmount = ta,
                otHours = otHours,
                otAmount = otHours * settingsManager.otRatePerHour
            )
            
            viewModel.insertAttendance(attendance)
            Toast.makeText(context, getString(R.string.attendance_saved), Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
