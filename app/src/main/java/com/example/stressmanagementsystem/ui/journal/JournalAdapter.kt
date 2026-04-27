package com.example.stressmanagementsystem.ui.journal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.stressmanagementsystem.databinding.ItemJournalNoteBinding

class JournalAdapter(private val notes: List<JournalNote>) : 
    RecyclerView.Adapter<JournalAdapter.NoteViewHolder>() {

    class NoteViewHolder(val binding: ItemJournalNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemJournalNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.binding.tvNoteText.text = note.text
        holder.binding.tvNoteDate.text = note.date
    }

    override fun getItemCount() = notes.size
}