package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityLinearNestedBinding

class LinearNestedActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLinearNestedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLinearNestedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAtras.setOnClickListener {
            Log.d("Nested", "Botón Atrás presionado")
            Toast.makeText(this, "Atrás", Toast.LENGTH_SHORT).show()
        }
        binding.btnSiguiente.setOnClickListener {
            Log.d("Nested", "Botón Siguiente presionado")
            Toast.makeText(this, "Siguiente", Toast.LENGTH_SHORT).show()
        }
    }
}
