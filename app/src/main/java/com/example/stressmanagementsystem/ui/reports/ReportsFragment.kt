package com.example.stressmanagementsystem.ui.reports

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.stressmanagementsystem.databinding.FragmentReportsBinding

class ReportsFragment : Fragment() {

    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadReports()
    }

    private fun loadReports() {
        val sharedPref = requireContext().getSharedPreferences("stress_reports", Context.MODE_PRIVATE)
        val reportsSet = sharedPref.getStringSet("reports", emptySet()) ?: emptySet()
        val reportsList = reportsSet.toList().sortedDescending()

        if (reportsList.isEmpty()) {
            binding.tvEmptyReports.visibility = View.VISIBLE
            binding.rvReports.visibility = View.GONE
        } else {
            binding.tvEmptyReports.visibility = View.GONE
            binding.rvReports.visibility = View.VISIBLE
            binding.rvReports.adapter = ReportsAdapter(reportsList)
        }
    }

    private class ReportsAdapter(private val reports: List<String>) :
        RecyclerView.Adapter<ReportsAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val textView: TextView = view.findViewById(android.R.id.text1)
            val subTextView: TextView = view.findViewById(android.R.id.text2)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_2, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = reports[position]
            val parts = item.split(" - ", limit = 2)
            if (parts.size == 2) {
                holder.textView.text = parts[1] // The report message
                holder.subTextView.text = parts[0] // The timestamp
            } else {
                holder.textView.text = item
                holder.subTextView.text = ""
            }
        }

        override fun getItemCount() = reports.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}