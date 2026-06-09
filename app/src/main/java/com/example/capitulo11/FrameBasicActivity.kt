package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityFrameBasicBinding

class FrameBasicActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFrameBasicBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFrameBasicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.frameContainer.elevation = 10f
        val primerElemento = binding.frameContainer.getChildAt(0)
        Log.d("FRAME", "Primer elemento: ${primerElemento::class.simpleName}")
        Toast.makeText(this, "FrameLayout con superposición", Toast.LENGTH_SHORT).show()
    }
}
