package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class LinearWeightActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_linear_weight)

        val btnA = findViewById<Button>(R.id.btn_a)
        val btnB = findViewById<Button>(R.id.btn_b)
        val btnC = findViewById<Button>(R.id.btn_c)

        listOf(btnA, btnB, btnC).forEach { btn ->
            btn.setOnClickListener {
                Log.d("LinearWeight", "Botón ${btn.text} clickeado")
                Toast.makeText(this, "Botón ${btn.text} presionado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
