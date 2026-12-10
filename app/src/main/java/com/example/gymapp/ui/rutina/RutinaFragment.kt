package com.example.gymapp.ui.rutina

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gymapp.R
import com.example.gymapp.model.EjercicioItem

class RutinaFragment : Fragment(R.layout.fragment_rutina) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvEjercicios = view.findViewById<RecyclerView>(R.id.rvEjercicios)
        rvEjercicios.layoutManager = LinearLayoutManager(requireContext())

        val listaEjercicios = mutableListOf(
            EjercicioItem("01", 4, "Bench Press", 10, 70, 90, completado = true),
            EjercicioItem("02", 3, "Inclined DB Press", 12, 24, 60, completado = true),
            EjercicioItem("03", 3, "Cable Flyes", 15, 18, 45, completado = false)
        )

        rvEjercicios.adapter = EjercicioAdapter(listaEjercicios) { _, _ -> }
    }
}