package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class ReporteHostActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reporte_host)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ReporteFragment())
                .commit()
        }
        Log.d("ReporteHost", "ReporteHostActivity iniciada")
        Toast.makeText(this, "Reporte de Ventas", Toast.LENGTH_SHORT).show()
    }
}
