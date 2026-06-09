package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class ConstraintBasicActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_basic)

        val btnEnviar = findViewById<Button>(R.id.btn_enviar)
        btnEnviar.setOnClickListener {
            Log.d("ConstraintBasic", "Botón Enviar clickeado")
            Toast.makeText(this, "ConstraintLayout básico", Toast.LENGTH_SHORT).show()
        }
    }
}
