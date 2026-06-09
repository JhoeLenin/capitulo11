package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class TableBasicActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_table_basic)
        Log.d("TableBasic", "Tabla básica cargada")
        Toast.makeText(this, "Tabla básica de 3 productos", Toast.LENGTH_SHORT).show()
    }
}
