package com.example.attendanceoffline.ui.reports

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.attendanceoffline.data.Attendance
import com.example.attendanceoffline.databinding.ItemAttendanceBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AttendanceAdapter(
    private val getEmployeeName: (Int) -> String,
    private val onDeleteClick: (Attendance) -> Unit // New callback for delete
) : ListAdapter<Attendance, AttendanceAdapter.AttendanceViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceViewHolder {
        val binding = ItemAttendanceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AttendanceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AttendanceViewHolder, position: Int) {
        val currentItem = getItem(position)
        holder.bind(currentItem)
    }

    inner class AttendanceViewHolder(private val binding: ItemAttendanceBinding) : RecyclerView.ViewHolder(binding.root) {
        
        init {
            binding.root.setOnLongClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDeleteClick(getItem(position))
                    true
                } else false
            }
        }

        fun bind(attendance: Attendance) {
            val empName = getEmployeeName(attendance.employeeDbId)
            binding.tvEmployeeName.text = empName
            binding.tvDate.text = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(attendance.date)
            binding.tvStatus.text = attendance.status
            
            val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            binding.tvCheckIn.text = "In: ${timeFormat.format(Date(attendance.checkInTime))}"
            binding.tvCheckOut.text = "Out: ${timeFormat.format(Date(attendance.checkOutTime))}"
            
            binding.tvTaAmount.text = String.format("TA: ₹%.2f", attendance.taAmount)
            binding.tvOtAmount.text = String.format("OT: ₹%.2f (%.1fh)", attendance.otAmount, attendance.otHours)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Attendance>() {
        override fun areItemsTheSame(oldItem: Attendance, newItem: Attendance) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Attendance, newItem: Attendance) = oldItem == newItem
    }
}
