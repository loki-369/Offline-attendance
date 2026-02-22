package com.example.attendanceoffline.ui.employees

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.attendanceoffline.MyApplication
import com.example.attendanceoffline.data.Employee
import com.example.attendanceoffline.databinding.FragmentAddEmployeeBinding
import com.example.attendanceoffline.viewmodels.MainViewModel
import com.example.attendanceoffline.viewmodels.MainViewModelFactory
import kotlinx.coroutines.launch

class AddEmployeeFragment : Fragment() {

    private var _binding: FragmentAddEmployeeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((requireActivity().application as MyApplication).repository)
    }
    
    // Use SafeArgs if plugin applied, otherwise arguments bundle
    // Since we didn't explicitly set up safeargs plugin in list, we rely on Bundle
    // But standard navigation component usually handles arguments via bundle
    private var editingEmployeeId: Int = -1

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddEmployeeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Retrieve argument manually since SafeArgs plugin might not be configured in build.gradle
        arguments?.let {
            editingEmployeeId = it.getInt("employeeId", -1)
        }

        if (editingEmployeeId != -1) {
            binding.btnSave.text = "Update Employee"
            // Load existing data
            viewLifecycleOwner.lifecycleScope.launch {
                // We need a way to get one employee. ViewModel has allEmployees flow.
                // ideally ViewModel should have getEmployeeById. 
                // For now, filtering from the list for simplicity or adding DAO method.
                // Let's rely on the list since it's already loaded in memory usually.
                viewModel.allEmployees.value.find { it.id == editingEmployeeId }?.let { emp ->
                    binding.etName.setText(emp.name)
                    binding.etEmployeeId.setText(emp.employeeId)
                    binding.etPhone.setText(emp.phone)
                    binding.etHomeLat.setText(emp.homeLat.toString())
                    binding.etHomeLon.setText(emp.homeLon.toString())
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString()
            val empId = binding.etEmployeeId.text.toString()
            val phone = binding.etPhone.text.toString()
            val lat = binding.etHomeLat.text.toString().toDoubleOrNull() ?: 0.0
            val lon = binding.etHomeLon.text.toString().toDoubleOrNull() ?: 0.0

            if (name.isNotEmpty() && empId.isNotEmpty()) {
                if (editingEmployeeId != -1) {
                    val updatedEmployee = Employee(
                        id = editingEmployeeId,
                        name = name,
                        employeeId = empId,
                        phone = phone,
                        homeLat = lat,
                        homeLon = lon
                    )
                    viewModel.updateEmployee(updatedEmployee)
                    Toast.makeText(context, "Employee Updated", Toast.LENGTH_SHORT).show()
                } else {
                    val employee = Employee(
                        name = name, 
                        employeeId = empId, 
                        phone = phone,
                        homeLat = lat,
                        homeLon = lon
                    )
                    viewModel.insertEmployee(employee)
                    Toast.makeText(context, "Employee Saved", Toast.LENGTH_SHORT).show()
                }
                findNavController().popBackStack()
            } else {
                Toast.makeText(context, "Please fill required fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
