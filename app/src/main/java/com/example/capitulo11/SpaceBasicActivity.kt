package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivitySpaceBasicBinding

class SpaceBasicActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySpaceBasicBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpaceBasicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnFinal.setOnClickListener {
            Log.d("Space", "Botón al final presionado")
            Toast.makeText(this, "Botón final", Toast.LENGTH_SHORT).show()
        }
    }
}
