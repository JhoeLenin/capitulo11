package com.example.capitulo11

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityTableDinamicBinding

class TableDinamicActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTableDinamicBinding
    private val productos = listOf(
        Triple("001", "Producto A", "$25.00"),
        Triple("002", "Producto B", "$35.00"),
        Triple("003", "Producto C", "$45.00")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTableDinamicBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productos.forEach { (id, nombre, precio) ->
            val fila = TableRow(this)
            fila.addView(createTextView(id))
            fila.addView(createTextView(nombre))
            fila.addView(createTextView(precio, true))
            binding.tableProductos.addView(fila)
            Log.d("TableDinamic", "Fila agregada: $id - $nombre")
        }
        Toast.makeText(this, "Tabla cargada con ${productos.size} productos", Toast.LENGTH_SHORT).show()
    }

    private fun createTextView(texto: String, isPrecio: Boolean = false): TextView {
        return TextView(this).apply {
            this.text = texto
            gravity = Gravity.CENTER
            setPadding(8, 8, 8, 8)
            if (isPrecio) setTextColor(Color.parseColor("#6200EE"))
            layoutParams = TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f)
        }
    }
}
