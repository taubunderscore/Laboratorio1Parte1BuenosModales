package com.catedra.opcionb

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.catedra.opcionb.databinding.FragmentDetalleBinding

class DetalleFragment : Fragment() {

    // 1. Definimos el Binding seguro para el Fragment
    private var _binding: FragmentDetalleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 3. Recuperamos el "paquete" de datos de forma imperativa usando la constante
        val sentimientoRecibido = arguments?.getString(ARG_SENTIMIENTO) ?: "Sin datos"

        binding.textoSentimientoOut.text = sentimientoRecibido

        // 4. Lógica de los 'when' para mapear el string con su emoji/descripción
        val emoji = when (sentimientoRecibido) {
            "Excelente" -> "😀"
            "Bien" -> "🙂"
            "Regular" -> "😐"
            "Mal" -> "🙁"
            else -> "😶"
        }

        val descripcion = when (sentimientoRecibido) {
            "Excelente" -> "Todo está perfecto"
                "Bien" -> "Sin novedades"
                "Regular" -> "Podría haber sido mejor"
                "Mal" -> "Fue un día difícil"
            else -> ""
        }

        // Asignamos a las vistas de fragment_detalle.xml
        binding.tvEmojiOut.text = emoji // Reemplazá por tus IDs reales si varían
        binding.textoSentimientoOut.text = descripcion

        // 5. Configuración imperativa del botón Volver
        binding.buttonVolver.setOnClickListener {
            // Le dice al manager: "Sacá este fragmento de la pila y mostrá el anterior"
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Evitamos fugas de memoria en el back stack
    }

    // 2. El "Patrón de Fábrica" que reemplaza al Intent
    companion object {
        //  constante privada para evitar errores de tipeo (Typos)
        private const val ARG_SENTIMIENTO = "ARG_SENTIMIENTO"

        @JvmStatic
        fun newInstance(sentimiento: String) =
        DetalleFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_SENTIMIENTO, sentimiento) // Guardamos el dato en el paquete
            }
        }
    }
}