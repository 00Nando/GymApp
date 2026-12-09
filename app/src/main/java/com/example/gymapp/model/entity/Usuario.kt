package com.example.gymapp.model.entity

import java.io.Serializable

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val correo: String = "",
    val contrasena: String = "",
    val edad: Int = 0,
    val pesoKg: Double = 0.0,
    val alturaCm: Double = 0.0,
    val objetivo: String = "",
    val fotoUrl: String? = null
) : Serializable