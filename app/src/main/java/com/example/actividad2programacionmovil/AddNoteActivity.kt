package com.example.actividad2programacionmovil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity: AppCompatActivity() {
    override fun onCreate(savedInstance: Bundle?){
        super.onCreate(savedInstance)
        setContentView(R.layout.activity_add_note)

        val editText = findViewById<EditText>(R.id.etNote)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        btnAdd.setOnClickListener {
            val text = editText.text.toString()
            if (text.isNotEmpty()){
                val resultIntent = Intent()
                resultIntent.putExtra("note_text", text)
                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }

        btnCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

}