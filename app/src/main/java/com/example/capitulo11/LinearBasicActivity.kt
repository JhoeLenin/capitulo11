package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class LinearBasicActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_linear_basic)

        val btnEnviar = findViewById<Button>(R.id.btn_enviar)
        btnEnviar.setOnClickListener {
            Log.d("LinearBasic", "Botón Enviar clickeado")
            Toast.makeText(this, "Formulario enviado", Toast.LENGTH_SHORT).show()
        }

        val btnSeguir = findViewById<Button>(R.id.btn_seguir)
        btnSeguir.setOnClickListener {
            Log.d("LinearBasic", "Botón Seguir clickeado")
            Toast.makeText(this, "Siguiendo usuario", Toast.LENGTH_SHORT).show()
        }
    }
}
