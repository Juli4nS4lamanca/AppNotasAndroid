package com.example.actividad2programacionmovil

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {

    private val notesList = mutableListOf<Nota>()
    private lateinit var adapter: NoteAdapter
    private lateinit var recyclerView: RecyclerView

    //Metodo para recibir los datos de la otra pantalla
    private val getNoteResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val text = result.data?.getStringExtra("note_text") ?: ""
            if (text.isNotEmpty()) {
                notesList.add(Nota(text))
                //Para mayor rendimiento usar notifyItemInserted ya que solo renderiza la nueva nota y no toda la lista
                adapter.notifyItemInserted(notesList.size - 1)
            }
        }
    }

    override fun onCreate(savedInstance: Bundle?){
        super.onCreate(savedInstance)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.rvNotes)

        // Le decimos que queremos cada item uno despues del otro
        recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)

        adapter = NoteAdapter(notesList)
        recyclerView.adapter = adapter

        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            getNoteResult.launch(intent)
        }
    }
}