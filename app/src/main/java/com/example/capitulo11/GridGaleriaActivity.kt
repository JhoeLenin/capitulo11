package com.example.capitulo11

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.gridlayout.widget.GridLayout
import com.example.capitulo11.databinding.ActivityGridGaleriaBinding

class GridGaleriaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGridGaleriaBinding
    private val imagenes = listOf(R.drawable.img_1, R.drawable.img_2, R.drawable.img_3)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGridGaleriaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        imagenes.forEachIndexed { index, res ->
            val imageView = ImageView(this).apply {
                setImageResource(res)
                scaleType = ImageView.ScaleType.CENTER_CROP
                contentDescription = "Imagen ${index + 1}"
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 0
                    height = 150
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    setMargins(4, 4, 4, 4)
                }
                setOnClickListener {
                    Toast.makeText(this@GridGaleriaActivity, "Imagen ${index + 1}", Toast.LENGTH_SHORT).show()
                    Log.d("GridGaleria", "Imagen ${index + 1} clickeada")
                }
            }
            binding.gridGaleria.addView(imageView)
            Log.d("GridGaleria", "Imagen ${index + 1} añadida al grid")
        }
        Toast.makeText(this, "Galería cargada con ${imagenes.size} imágenes", Toast.LENGTH_SHORT).show()
    }
}
