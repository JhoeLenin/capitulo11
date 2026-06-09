package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityRelativeTransformBinding

class RelativeTransformActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRelativeTransformBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRelativeTransformBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEjemplo.translationX = 50f
        binding.btnEjemplo.translationY = 30f
        Log.d("TRANSFORM", "Botón trasladado a X=50, Y=30")

        binding.btnEjemplo.scaleX = 1.2f
        binding.btnEjemplo.scaleY = 0.8f
        Log.d("TRANSFORM", "Botón escalado: X=1.2, Y=0.8")

        binding.btnEjemplo.rotation = 45f
        Log.d("TRANSFORM", "Botón rotado 45 grados")

        binding.btnEjemplo.alpha = 0.7f
        Log.d("TRANSFORM", "Alpha cambiado a 0.7")

        Toast.makeText(this, "Transformaciones aplicadas", Toast.LENGTH_SHORT).show()
    }
}
