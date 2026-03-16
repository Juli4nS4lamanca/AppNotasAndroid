package com.example.actividad2programacionmovil

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoteAdapter(private val notes: List<Nota>) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    //Infla el diseño de cada fila (item_note.xml)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    // Conecta los datos del contenido de la nota con el item visual nota
    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.tvNoteContent.text = note.content
    }

    // Para sacar los elementos totales de la lista
    override fun getItemCount(): Int = notes.size

    // Clase interna que mantiene las referencias a los IDs del XML
    class NoteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNoteContent: TextView = view.findViewById(R.id.tvNoteContent)
    }
}