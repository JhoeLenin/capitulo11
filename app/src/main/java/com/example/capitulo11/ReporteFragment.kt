package com.example.capitulo11

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.capitulo11.databinding.FragmentReporteBinding

class ReporteFragment : Fragment() {
    private var _binding: FragmentReporteBinding? = null
    private val binding get() = _binding!!

    private val ventas = listOf(
        Venta("2024-01-15", "Cliente A", 150.0),
        Venta("2024-01-16", "Cliente B", 200.0),
        Venta("2024-01-17", "Cliente C", 120.0)
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentReporteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        agregarEncabezado()
        ventas.forEach { agregarFilaVenta(it) }
        agregarFilaTotal()
        Log.d("Reporte", "Tabla de ventas generada con ${ventas.size} filas")
        Toast.makeText(requireContext(), "Reporte generado", Toast.LENGTH_SHORT).show()
    }

    private fun agregarEncabezado() {
        val fila = TableRow(requireContext()).apply { setBackgroundColor(Color.parseColor("#6200EE")) }
        listOf("Fecha", "Cliente", "Monto").forEach { titulo ->
            fila.addView(createTextView(titulo, true))
        }
        binding.tableVentas.addView(fila)
    }

    private fun agregarFilaVenta(venta: Venta) {
        val fila = TableRow(requireContext())
        fila.addView(createTextView(venta.fecha, false))
        fila.addView(createTextView(venta.cliente, false))
        fila.addView(createTextView("$${venta.monto}", false, Color.parseColor("#4CAF50")))
        binding.tableVentas.addView(fila)
    }

    private fun agregarFilaTotal() {
        val total = ventas.sumOf { it.monto }
        val fila = TableRow(requireContext()).apply { setBackgroundColor(Color.parseColor("#F5F5F5")) }
        fila.addView(createTextView("", false))
        fila.addView(createTextView("TOTAL", false, isBold = true))
        fila.addView(createTextView("$${String.format("%.2f", total)}", false, Color.parseColor("#6200EE"), true))
        binding.tableVentas.addView(fila)
    }

    private fun createTextView(texto: String, esEncabezado: Boolean = false, color: Int = Color.BLACK, isBold: Boolean = false): TextView {
        return TextView(requireContext()).apply {
            this.text = texto
            gravity = Gravity.CENTER
            setTextColor(if (esEncabezado) Color.WHITE else color)
            if (isBold) setTypeface(null, Typeface.BOLD)
            layoutParams = TableRow.LayoutParams(0, 60, 1f)
            setPadding(8, 8, 8, 8)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    data class Venta(val fecha: String, val cliente: String, val monto: Double)
}
