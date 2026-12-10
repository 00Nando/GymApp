package com.example.gymapp.controller

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gymapp.MainActivity
import com.example.gymapp.R
import com.example.gymapp.model.entity.Usuario
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_USUARIO = "USUARIO_OBJ"
    }

    private val ejerciciosPreferidos = mutableSetOf<String>()
    private var usuario: Usuario? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        usuario = if (Build.VERSION.SDK_INT >= 33) {
            intent.getSerializableExtra(EXTRA_USUARIO, Usuario::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra(EXTRA_USUARIO) as? Usuario
        }

        usuario?.let {
            Toast.makeText(this, "¡Bienvenido, ${it.nombre}!", Toast.LENGTH_SHORT).show()
        }

        configurarSeleccionPreferidos()
        configurarBottomNav()
    }

    private fun configurarBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_inicio
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> true
                R.id.nav_rutina, R.id.nav_ejercicios, R.id.nav_perfil -> {
                    val intent = Intent(this, MainActivity::class.java).apply {
                        putExtra(MainActivity.EXTRA_TAB, item.itemId)
                        putExtra(EXTRA_USUARIO, usuario)
                    }
                    startActivity(intent)
                    false // Home se queda marcado en "Inicio" al volver
                }
                else -> false
            }
        }
    }

    private fun configurarSeleccionPreferidos() {
        findViewById<LinearLayout>(R.id.itemBenchPress).setOnClickListener {
            alternarPreferido("Bench Press")
        }
        findViewById<LinearLayout>(R.id.itemSquat).setOnClickListener {
            alternarPreferido("Squat")
        }
        findViewById<LinearLayout>(R.id.itemDeadlift).setOnClickListener {
            alternarPreferido("Deadlift")
        }
    }

    private fun alternarPreferido(nombreEjercicio: String) {
        val mensaje = if (ejerciciosPreferidos.add(nombreEjercicio)) {
            "Agregado a preferidos: $nombreEjercicio"
        } else {
            ejerciciosPreferidos.remove(nombreEjercicio)
            "Quitado de preferidos: $nombreEjercicio"
        }
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}
