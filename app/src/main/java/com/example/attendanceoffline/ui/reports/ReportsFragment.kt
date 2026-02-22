package com.example.attendanceoffline.ui.reports

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.attendanceoffline.MyApplication
import com.example.attendanceoffline.R
import com.example.attendanceoffline.databinding.FragmentReportsBinding
import com.example.attendanceoffline.utils.CsvExporter
import com.example.attendanceoffline.viewmodels.MainViewModel
import com.example.attendanceoffline.viewmodels.MainViewModelFactory
import kotlinx.coroutines.launch

class ReportsFragment : Fragment() {

    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((requireActivity().application as MyApplication).repository)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val empMap = mutableMapOf<Int, String>()

        val adapter = AttendanceAdapter(
            getEmployeeName = { empId ->
                empMap[empId] ?: getString(R.string.unknown_employee, empId)
            },
            onDeleteClick = { attendance ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Record")
                    .setMessage("Delete attendance for ${empMap[attendance.employeeDbId]}?")
                    .setPositiveButton("Delete") { _, _ ->
                        viewModel.deleteAttendance(attendance)
                        Toast.makeText(context, "Record Deleted", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        )
        // Wait, I need to update the VM to support deleteAttendance!
        
        binding.rvReports.layoutManager = LinearLayoutManager(requireContext())
        binding.rvReports.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.allEmployees.collect { employees ->
                        employees.forEach { empMap[it.id] = it.name }
                        adapter.notifyDataSetChanged()
                    }
                }
                
                launch {
                    viewModel.allAttendance.collect { attendanceList ->
                        adapter.submitList(attendanceList)
                        
                        val totalTA = attendanceList.sumOf { it.taAmount }
                        val totalOT = attendanceList.sumOf { it.otAmount }
                        
                        binding.tvTotalTA.text = String.format("₹%.2f", totalTA)
                        binding.tvTotalOT.text = String.format("₹%.2f", totalOT)
                    }
                }
            }
        }

        binding.btnExport.setOnClickListener {
            val attendance = viewModel.allAttendance.value
            val employees = viewModel.allEmployees.value
            
            if (attendance.isNotEmpty() && employees.isNotEmpty()) {
                val file = CsvExporter.exportAttendance(requireContext(), attendance, employees)
                if (file != null) {
                    Toast.makeText(context, getString(R.string.export_success, file.absolutePath), Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(context, getString(R.string.export_failed), Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, getString(R.string.nothing_export), Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
