package com.example.capitulo11

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.capitulo11.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("MainActivity", "Aplicación iniciada")
        Toast.makeText(this, "Bienvenido a la demo de Layouts", Toast.LENGTH_SHORT).show()

        // LinearLayout
        binding.btnLinearBasic.setOnClickListener {
            Log.d("Navigation", "Abriendo LinearBasicActivity")
            startActivity(Intent(this, LinearBasicActivity::class.java))
        }
        binding.btnLinearLogin.setOnClickListener {
            startActivity(Intent(this, LinearLoginActivity::class.java))
        }
        binding.btnLinearCard.setOnClickListener {
            startActivity(Intent(this, LinearCardActivity::class.java))
        }
        binding.btnLinearNested.setOnClickListener {
            startActivity(Intent(this, LinearNestedActivity::class.java))
        }
        binding.btnLinearWeight.setOnClickListener {
            startActivity(Intent(this, LinearWeightActivity::class.java))
        }

        // FrameLayout
        binding.btnFrameBasic.setOnClickListener {
            startActivity(Intent(this, FrameBasicActivity::class.java))
        }
        binding.btnFrameBadge.setOnClickListener {
            startActivity(Intent(this, FrameBadgeActivity::class.java))
        }
        binding.btnFrameFragment.setOnClickListener {
            startActivity(Intent(this, FrameFragmentActivity::class.java))
        }

        // RelativeLayout
        binding.btnRelativeBasic.setOnClickListener {
            startActivity(Intent(this, RelativeBasicActivity::class.java))
        }

        // ConstraintLayout
        binding.btnConstraintBasic.setOnClickListener {
            startActivity(Intent(this, ConstraintBasicActivity::class.java))
        }
        binding.btnConstraintGuideline.setOnClickListener {
            startActivity(Intent(this, ConstraintGuidelineActivity::class.java))
        }
        binding.btnConstraintBarrier.setOnClickListener {
            startActivity(Intent(this, ConstraintBarrierActivity::class.java))
        }
        binding.btnConstraintChain.setOnClickListener {
            startActivity(Intent(this, ConstraintChainActivity::class.java))
        }

        // TableLayout
        binding.btnTableBasic.setOnClickListener {
            startActivity(Intent(this, TableBasicActivity::class.java))
        }
        binding.btnTableDinamic.setOnClickListener {
            startActivity(Intent(this, TableDinamicActivity::class.java))
        }
        binding.btnFragmentReport.setOnClickListener {
            startActivity(Intent(this, ReporteHostActivity::class.java))
        }

        // GridLayout
        binding.btnGridBasic.setOnClickListener {
            startActivity(Intent(this, GridBasicActivity::class.java))
        }
        binding.btnGridCalculator.setOnClickListener {
            startActivity(Intent(this, GridCalculatorActivity::class.java))
        }
        binding.btnGridGaleria.setOnClickListener {
            startActivity(Intent(this, GridGaleriaActivity::class.java))
        }

        // Space
        binding.btnSpaceBasic.setOnClickListener {
            startActivity(Intent(this, SpaceBasicActivity::class.java))
        }
    }
}
