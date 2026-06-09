package com.example.capitulo11

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class GridCalculatorActivity : AppCompatActivity() {
    private var displayValue = "0"
    private var currentOperator = ""
    private var firstOperand = 0.0
    private var isNewInput = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grid_calculator)

        val display = findViewById<TextView>(R.id.display)

        val numberButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3,
            R.id.btn_4, R.id.btn_5, R.id.btn_6,
            R.id.btn_7, R.id.btn_8, R.id.btn_9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener { v ->
                val digit = (v as Button).text.toString()
                if (isNewInput) {
                    displayValue = digit
                    isNewInput = false
                } else {
                    displayValue = if (displayValue == "0") digit else displayValue + digit
                }
                display.text = displayValue
            }
        }

        val operatorButtons = mapOf(
            R.id.btn_sum to "+",
            R.id.btn_sub to "-",
            R.id.btn_mul to "*",
            R.id.btn_div to "/"
        )

        operatorButtons.forEach { (id, op) ->
            findViewById<Button>(id).setOnClickListener {
                firstOperand = displayValue.toDoubleOrNull() ?: 0.0
                currentOperator = op
                isNewInput = true
                Log.d("Calculator", "Operador: $op")
            }
        }

        findViewById<Button>(R.id.btn_dot).setOnClickListener {
            if (isNewInput) {
                displayValue = "0."
                isNewInput = false
            } else if (!displayValue.contains(".")) {
                displayValue += "."
            }
            display.text = displayValue
        }

        findViewById<Button>(R.id.btn_igual).setOnClickListener {
            val secondOperand = displayValue.toDoubleOrNull() ?: 0.0
            val result = when (currentOperator) {
                "+" -> firstOperand + secondOperand
                "-" -> firstOperand - secondOperand
                "*" -> firstOperand * secondOperand
                "/" -> if (secondOperand != 0.0) firstOperand / secondOperand else Double.NaN
                else -> secondOperand
            }
            displayValue = if (result.isNaN()) "Error" else result.toString()
            display.text = displayValue
            isNewInput = true
            currentOperator = ""
            Log.d("Calculator", "Resultado: $displayValue")
            Toast.makeText(this, "Resultado: $displayValue", Toast.LENGTH_SHORT).show()
        }
    }
}
