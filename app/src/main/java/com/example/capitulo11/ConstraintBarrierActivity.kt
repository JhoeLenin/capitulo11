package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class ConstraintBarrierActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_constraint_barrier)
        Log.d("Barrier", "ConstraintBarrierActivity iniciada")
        Toast.makeText(this, "Barrier Layout", Toast.LENGTH_SHORT).show()
    }
}
