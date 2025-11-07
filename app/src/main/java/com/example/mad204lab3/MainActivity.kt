package com.example.mad204lab3

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNote: EditText
    private lateinit var buttonAdd: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyAdapter
    private val notesList = mutableListOf<String>()

    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        editTextNote = findViewById(R.id.editTextNote)
        buttonAdd = findViewById(R.id.buttonAdd)
        recyclerView = findViewById(R.id.recyclerViewNotes)

        // Load saved notes
        sharedPreferences = getSharedPreferences("notes_prefs", MODE_PRIVATE)
        loadNotes()

        // Setup adapter with delete (long press) functionality
        adapter = MyAdapter(notesList) { position ->
            val removedNote = notesList[position]
            notesList.removeAt(position)
            adapter.notifyItemRemoved(position)

            Snackbar.make(recyclerView, "Note deleted", Snackbar.LENGTH_LONG)
                .setAction("UNDO") {
                    notesList.add(position, removedNote)
                    adapter.notifyItemInserted(position)
                }.show()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Add button click: Add note to list
        buttonAdd.setOnClickListener {
            val note = editTextNote.text.toString().trim()
            if (note.isNotEmpty()) {
                notesList.add(note)
                adapter.notifyItemInserted(notesList.size - 1)
                editTextNote.text.clear()
                Toast.makeText(this, "Note added!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a note", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadNotes() {
        val json = sharedPreferences.getString("notes", null)
        if (json != null) {
            val type = object : TypeToken<MutableList<String>>() {}.type
            val savedNotes: MutableList<String> = gson.fromJson(json, type)
            notesList.addAll(savedNotes)
        }
    }

    private fun saveNotes() {
        val editor = sharedPreferences.edit()
        val json = gson.toJson(notesList)
        editor.putString("notes", json)
        editor.apply()
    }

    override fun onPause() {
        super.onPause()
        saveNotes()
    }
}
