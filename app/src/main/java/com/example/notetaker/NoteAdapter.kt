package com.example.notetaker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notetaker.databinding.ItemNoteBinding

class NoteAdapter(
    private val notes: MutableList<Note>,
    private val onNoteClick: (Int) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(
        private val binding: ItemNoteBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(
            note: Note,
            position: Int,
            onNoteClick: (Int) -> Unit,
            onDeleteClick: (Int) -> Unit
        ) {

            binding.tvTitle.text = note.title
            binding.tvContent.text = note.content

            binding.root.setOnClickListener {
                onNoteClick(position)
            }

            binding.btnDelete.setOnClickListener {
                onDeleteClick(position)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {

        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {

        holder.bind(
            notes[position],
            position,
            onNoteClick,
            onDeleteClick
        )
    }

    override fun getItemCount(): Int {
        return notes.size
    }
}