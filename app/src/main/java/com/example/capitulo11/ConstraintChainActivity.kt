package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class ConstraintChainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_chain)

        val btnA = findViewById<Button>(R.id.btn_a)
        val btnB = findViewById<Button>(R.id.btn_b)
        val btnC = findViewById<Button>(R.id.btn_c)

        listOf(btnA, btnB, btnC).forEach { btn ->
            btn.setOnClickListener {
                Log.d("Chain", "Botón ${btn.text} clickeado")
                Toast.makeText(this, "Botón ${btn.text}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
