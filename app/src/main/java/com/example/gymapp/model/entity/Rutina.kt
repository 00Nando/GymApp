package com.example.gymapp.model.entity

data class Rutina(val id: String = "",
                  val usuarioId: String = "", // Relaciona la rutina con su dueño
                  val nombre: String = "", // Ej. "Día 1: Torso"
                  val diaSemana: String = "", // Ej. "Lunes"
                  val duracionEstimadaMin: Int = 45,
                  val ejercicios: List<Ejercicio> = emptyList())