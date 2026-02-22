package com.example.attendanceoffline.ui.employees

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.attendanceoffline.MyApplication
import com.example.attendanceoffline.R
import com.example.attendanceoffline.databinding.FragmentEmployeeListBinding
import com.example.attendanceoffline.viewmodels.MainViewModel
import com.example.attendanceoffline.viewmodels.MainViewModelFactory
import kotlinx.coroutines.launch

class EmployeeListFragment : Fragment() {

    private var _binding: FragmentEmployeeListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((requireActivity().application as MyApplication).repository)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEmployeeListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = EmployeeAdapter { employee ->
            // Show Action Dialog
            val options = arrayOf("Edit", "Delete")
            AlertDialog.Builder(requireContext())
                .setTitle("Manage ${employee.name}")
                .setItems(options) { _, which ->
                    when (which) {
                        0 -> { // Edit
                            val bundle = bundleOf("employeeId" to employee.id)
                            findNavController().navigate(R.id.action_employeeList_to_addEmployee, bundle)
                        }
                        1 -> { // Delete
                            AlertDialog.Builder(requireContext())
                                .setTitle("Delete Employee")
                                .setMessage("Are you sure? This will delete all attendance records for this employee.")
                                .setPositiveButton("Delete") { _, _ ->
                                    viewModel.deleteEmployee(employee)
                                }
                                .setNegativeButton("Cancel", null)
                                .show()
                        }
                    }
                }
                .show()
        }
        
        binding.rvEmployees.adapter = adapter
        binding.rvEmployees.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allEmployees.collect { employees ->
                    adapter.submitList(employees)
                }
            }
        }

        binding.fabAddEmployee.setOnClickListener {
             findNavController().navigate(R.id.action_employeeList_to_addEmployee)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
