package com.catedra.opcionb

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import com.catedra.opcionb.databinding.FragmentPrincipalBinding

class PrincipalFragment : Fragment() {

    // ViewBinding seguro para Fragments según el estándar de la cátedra
    private var _binding: FragmentPrincipalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPrincipalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Programación imperativa para capturar el clic del botón
        binding.button.setOnClickListener {
            // Cambiá "radioContenedor" por el ID real de tu RadioGroup
            val selectedId = binding.radioContenedor.checkedRadioButtonId

            if (selectedId != -1) {
                // Buscamos el RadioButton seleccionado dentro de la actividad
                val radioButton = requireActivity().findViewById<RadioButton>(selectedId)
                // Tomamos el texto del sentimiento (ej: "Excelente")
                val sentimiento = radioButton.text.toString().split("\n")[0]

                // Creamos el Fragment de destino usando el patrón de fábrica newInstance()
                val detalleFragment = DetalleFragment.newInstance(sentimiento)

                // Navegamos de forma imperativa usando el FragmentManager de la Activity padre
                parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, detalleFragment)
                .addToBackStack(null) // Permite usar el botón físico "atrás" del celular
                    .commit()
            } else {
                // Si no seleccionó nada
                 binding.button.error = "Seleccioná una opción"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Evita fugas de memoria (Memory Leaks)
    }
}