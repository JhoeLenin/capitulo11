package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class GridBasicActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grid_basic)
        Log.d("GridBasic", "Galería básica cargada")
        Toast.makeText(this, "Galería 3x2", Toast.LENGTH_SHORT).show()
    }
}
