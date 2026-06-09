package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityFrameBadgeBinding

class FrameBadgeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFrameBadgeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFrameBadgeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.badgeOferta.setOnClickListener {
            Log.d("BADGE", "Badge de oferta clickeado")
            Toast.makeText(this, "50% de descuento!", Toast.LENGTH_SHORT).show()
        }
    }
}
