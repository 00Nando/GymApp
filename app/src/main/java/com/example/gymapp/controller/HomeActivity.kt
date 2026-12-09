package com.example.gymapp.controller

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gymapp.R

class HomeActivity : AppCompatActivity() {

    private val ejerciciosPreferidos = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        configurarSeleccionPreferidos()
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