package com.example.notetaker

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notetaker.databinding.FragmentNoteListBinding

class NoteListFragment : Fragment() {

    private var _binding: FragmentNoteListBinding? = null

    private val binding
        get() = _binding!!

    private lateinit var adapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentNoteListBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        adapter = NoteAdapter(
            NoteData.notes,

            onNoteClick = { position ->

                val fragment =
                    AddEditNoteFragment.newInstance(position)

                parentFragmentManager.beginTransaction()
                    .replace(
                        R.id.fragment_container,
                        fragment
                    )
                    .addToBackStack(null)
                    .commit()
            },

            onDeleteClick = { position ->

                showDeleteDialog(position)
            }
        )

        binding.recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerView.adapter = adapter

        binding.fabAdd.setOnClickListener {

            val fragment =
                AddEditNoteFragment.newInstance(-1)

            parentFragmentManager.beginTransaction()
                .replace(
                    R.id.fragment_container,
                    fragment
                )
                .addToBackStack(null)
                .commit()
        }

        updateEmptyMessage()
    }

    private fun showDeleteDialog(position: Int) {

        AlertDialog.Builder(requireContext())
            .setTitle("Delete Note")
            .setMessage(
                "Are you sure you want to delete this note?"
            )
            .setPositiveButton("Delete") { _, _ ->

                NoteData.notes.removeAt(position)

                adapter.notifyItemRemoved(position)

                updateEmptyMessage()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateEmptyMessage() {

        if (NoteData.notes.isEmpty()) {

            binding.tvEmpty.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE

        } else {

            binding.tvEmpty.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()

        if (::adapter.isInitialized) {
            adapter.notifyDataSetChanged()
            updateEmptyMessage()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}