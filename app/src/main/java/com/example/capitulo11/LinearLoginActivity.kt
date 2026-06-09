package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityLinearLoginBinding

class LinearLoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLinearLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLinearLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.inputEmail.text.toString().trim()
            val password = binding.inputPassword.text.toString()
            if (email.isNotEmpty() && password.length >= 6) {
                Log.d("LOGIN", "Validación exitosa - Email: $email")
                Toast.makeText(this, "Conectando...", Toast.LENGTH_SHORT).show()
            } else {
                Log.w("LOGIN", "Datos inválidos - Email: $email, Password length: ${password.length}")
                Toast.makeText(this, "Datos inválidos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.txtRegistro.setOnClickListener {
            Log.d("NAVIGATION", "Usuario navega a registro")
            Toast.makeText(this, "Registro no implementado en este ejemplo", Toast.LENGTH_SHORT).show()
        }
    }
}
