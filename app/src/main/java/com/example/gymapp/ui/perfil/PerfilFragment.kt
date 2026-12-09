package com.example.gymapp.ui.perfil

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.gymapp.R

class PerfilFragment : Fragment(R.layout.fragment_perfil) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.rowMiPerfil)?.setOnClickListener {
            Toast.makeText(requireContext(), "Mi perfil", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.rowHistorial)?.setOnClickListener {
            Toast.makeText(requireContext(), "Historial de rutinas", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.rowEstadisticas)?.setOnClickListener {
            Toast.makeText(requireContext(), "Estadísticas", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.rowConfiguracion)?.setOnClickListener {
            Toast.makeText(requireContext(), "Configuración", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.rowCerrarSesion)?.setOnClickListener {
            Toast.makeText(requireContext(), "Cerrar sesión", Toast.LENGTH_SHORT).show()
        }
    }
}