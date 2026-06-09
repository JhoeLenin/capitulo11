package com.example.capitulo11

import android.os.Bundle
import android.widget.Toast
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.capitulo11.databinding.ActivityFrameFragmentBinding

class HomeFragment : Fragment(R.layout.fragment_home)
class PerfilFragment : Fragment(R.layout.fragment_perfil)
class ConfiguracionFragment : Fragment(R.layout.fragment_configuracion)

class FrameFragmentActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFrameFragmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFrameFragmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        binding.bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_perfil -> loadFragment(PerfilFragment())
                R.id.nav_configuracion -> loadFragment(ConfiguracionFragment())
                else -> false
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_container, fragment)
            .addToBackStack(null)
            .commit()
        Log.d("FRAGMENT", "Fragment cargado: ${fragment::class.simpleName}")
        Toast.makeText(this, "Cargando sección: ${fragment::class.simpleName}", Toast.LENGTH_SHORT).show()
    }
}
