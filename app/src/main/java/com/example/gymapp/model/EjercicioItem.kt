package com.example.gymapp.model

data class EjercicioItem(
    val numero: String,
    val series: Int,
    val nombre: String,
    val reps: Int,
    val pesoKg: Int,
    val descansoSegundos: Int,
    var completado: Boolean = false
)