package com.example.gymapp

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var screenLogin: View
    private lateinit var screenHome: View
    private lateinit var bottomNav: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Enlazar las vistas principales
        screenLogin = findViewById(R.id.screenLogin)
        screenHome = findViewById(R.id.screenHome)
        bottomNav = findViewById(R.id.bottomNav)

        // 2. Botones de la pantalla de Login
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            showHome()
        }

        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            Toast.makeText(this, "Continuar con Google: prototipo visual", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.btnBackLogin).setOnClickListener {
            Toast.makeText(this, "Ya estás en la pantalla de inicio", Toast.LENGTH_SHORT).show()
        }

        // 3. Botones dentro de la pantalla Home
        findViewById<ImageButton>(R.id.btnStartWorkout).setOnClickListener {
            Toast.makeText(this, "Iniciando rutina: Pecho & Tríceps", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.btnHomeRoutines).setOnClickListener {
            Toast.makeText(this, "Pestaña de Ejercicios", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.btnHomeProgress).setOnClickListener {
            Toast.makeText(this, "Progreso semanal: 4 de 5 días", Toast.LENGTH_SHORT).show()
        }

        // 4. Barra de navegación inferior
        findViewById<View>(R.id.navHome).setOnClickListener {
            showHome()
        }

        findViewById<View>(R.id.navRoutines).setOnClickListener {
            Toast.makeText(this, "Sección Rutina", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.navProgress).setOnClickListener {
            Toast.makeText(this, "Sección Ejercicios", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.navProfile).setOnClickListener {
            // Al tocar Perfil regresamos al Login para que puedas probar ambas vistas fácilmente
            showLogin()
        }

        // Iniciar mostrando el Login
        showLogin()
    }

    private fun showLogin() {
        screenLogin.visibility = View.VISIBLE
        screenHome.visibility = View.GONE
        bottomNav.visibility = View.GONE
    }

    private fun showHome() {
        screenLogin.visibility = View.GONE
        screenHome.visibility = View.VISIBLE
        bottomNav.visibility = View.VISIBLE
    }
}