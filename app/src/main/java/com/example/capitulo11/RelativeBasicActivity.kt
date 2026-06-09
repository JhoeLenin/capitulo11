package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityRelativeBasicBinding

class RelativeBasicActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRelativeBasicBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRelativeBasicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val params = binding.btnEditar.layoutParams as android.widget.RelativeLayout.LayoutParams
        params.addRule(android.widget.RelativeLayout.ALIGN_PARENT_BOTTOM, 1)
        params.addRule(android.widget.RelativeLayout.ALIGN_PARENT_START, 1)
        binding.btnEditar.layoutParams = params

        binding.btnEditar.setOnClickListener {
            Log.d("PERFIL", "Usuario presionó editar")
            Toast.makeText(this, "Editar perfil", Toast.LENGTH_SHORT).show()
        }
    }
}
