package com.example.attendanceoffline.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.attendanceoffline.databinding.FragmentSettingsBinding
import com.example.attendanceoffline.utils.SettingsManager

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val settings = SettingsManager(requireContext())
        
        try {
            binding.etOfficeStart.setText(settings.officeStartTime)
            binding.etOfficeEnd.setText(settings.officeEndTime)
            binding.etGracePeriod.setText(settings.gracePeriodMinutes.toString())
            binding.etTaRate.setText(settings.taRatePerKm.toString())
            binding.etOtRate.setText(settings.otRatePerHour.toString())
            binding.etOfficeLat.setText(settings.officeLat.toString())
            binding.etOfficeLon.setText(settings.officeLon.toString())
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error loading settings: ${e.message}", Toast.LENGTH_LONG).show()
        }

        binding.btnSaveSettings.setOnClickListener {
            settings.officeStartTime = binding.etOfficeStart.text.toString()
            settings.officeEndTime = binding.etOfficeEnd.text.toString()
            settings.gracePeriodMinutes = binding.etGracePeriod.text.toString().toIntOrNull() ?: 30
            settings.taRatePerKm = binding.etTaRate.text.toString().toFloatOrNull() ?: 0f
            settings.otRatePerHour = binding.etOtRate.text.toString().toFloatOrNull() ?: 0f
            settings.officeLat = binding.etOfficeLat.text.toString().toDoubleOrNull() ?: 0.0
            settings.officeLon = binding.etOfficeLon.text.toString().toDoubleOrNull() ?: 0.0
            
            Toast.makeText(context, "Settings Saved", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
