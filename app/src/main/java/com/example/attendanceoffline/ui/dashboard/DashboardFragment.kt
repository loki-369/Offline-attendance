package com.example.attendanceoffline.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.attendanceoffline.R
import com.example.attendanceoffline.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardEmployees.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_employeeList)
        }

        binding.cardMarkAttendance.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_markAttendance)
        }

        binding.cardReports.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_reports)
        }

        binding.cardSettings.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_settings)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
