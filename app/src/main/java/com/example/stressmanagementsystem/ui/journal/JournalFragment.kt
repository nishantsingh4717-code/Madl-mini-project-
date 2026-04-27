package com.example.stressmanagementsystem.ui.journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.stressmanagementsystem.databinding.FragmentJournalBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class JournalFragment : Fragment() {

    private var _binding: FragmentJournalBinding? = null
    private val binding get() = _binding!!
    
    private val notesList = mutableListOf<JournalNote>()
    private lateinit var adapter: JournalAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.fabAddNote.setOnClickListener {
            showAddNoteDialog()
        }
        
        // Add a sample note if list is empty
        if (notesList.isEmpty()) {
            notesList.add(JournalNote(1, "Started my stress management journey today!", "24 May 2024"))
            adapter.notifyItemInserted(0)
        }
    }

    private fun setupRecyclerView() {
        adapter = JournalAdapter(notesList)
        binding.rvJournal.layoutManager = LinearLayoutManager(context)
        binding.rvJournal.adapter = adapter
    }

    private fun showAddNoteDialog() {
        val editText = EditText(requireContext())
        editText.hint = "Write your thoughts..."
        
        AlertDialog.Builder(requireContext())
            .setTitle("New Journal Note")
            .setView(editText)
            .setPositiveButton("Save") { _, _ ->
                val text = editText.text.toString()
                if (text.isNotBlank()) {
                    val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                    val newNote = JournalNote(notesList.size + 1, text, date)
                    notesList.add(0, newNote)
                    adapter.notifyItemInserted(0)
                    binding.rvJournal.scrollToPosition(0)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}