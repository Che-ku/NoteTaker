package com.example.notetaker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.notetaker.databinding.FragmentAddEditNoteBinding

class AddEditNoteFragment : Fragment() {

    private var _binding: FragmentAddEditNoteBinding? = null

    private val binding
        get() = _binding!!

    private var notePosition = -1

    companion object {

        private const val ARG_POSITION = "note_position"

        fun newInstance(position: Int): AddEditNoteFragment {

            val fragment = AddEditNoteFragment()

            val bundle = Bundle()
            bundle.putInt(ARG_POSITION, position)

            fragment.arguments = bundle

            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        notePosition =
            arguments?.getInt(ARG_POSITION, -1) ?: -1
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentAddEditNoteBinding.inflate(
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

        if (notePosition != -1) {

            val note =
                NoteData.notes[notePosition]

            binding.tvScreenTitle.text = "Edit Note"

            binding.etTitle.setText(note.title)

            binding.etContent.setText(note.content)

        } else {

            binding.tvScreenTitle.text = "Add Note"
        }

        binding.btnSave.setOnClickListener {

            saveNote()
        }

        binding.btnCancel.setOnClickListener {

            parentFragmentManager.popBackStack()
        }
    }

    private fun saveNote() {

        val title =
            binding.etTitle.text
                .toString()
                .trim()

        val content =
            binding.etContent.text
                .toString()
                .trim()

        if (title.isEmpty()) {

            binding.etTitle.error =
                "Title is required"

            binding.etTitle.requestFocus()

            return
        }

        if (content.isEmpty()) {

            binding.etContent.error =
                "Content is required"

            binding.etContent.requestFocus()

            return
        }

        if (notePosition == -1) {

            val newNote = Note(
                title = title,
                content = content
            )

            NoteData.notes.add(newNote)

            Toast.makeText(
                requireContext(),
                "Note added successfully",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            NoteData.notes[notePosition].title =
                title

            NoteData.notes[notePosition].content =
                content

            Toast.makeText(
                requireContext(),
                "Note updated successfully",
                Toast.LENGTH_SHORT
            ).show()
        }

        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}