package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class ConstraintGuidelineActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_guideline)

        val btnIzquierda = findViewById<Button>(R.id.btn_izquierda)
        val btnDerecha = findViewById<Button>(R.id.btn_derecha)

        btnIzquierda.setOnClickListener {
            Log.d("Guideline", "Botón Izquierda clickeado")
            Toast.makeText(this, "Izquierda", Toast.LENGTH_SHORT).show()
        }
        btnDerecha.setOnClickListener {
            Log.d("Guideline", "Botón Derecha clickeado")
            Toast.makeText(this, "Derecha", Toast.LENGTH_SHORT).show()
        }
    }
}
