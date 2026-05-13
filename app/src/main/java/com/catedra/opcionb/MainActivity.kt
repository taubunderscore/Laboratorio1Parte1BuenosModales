package com.catedra.opcionb

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.catedra.opcionb.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Usamos el delegado lazy para asegurar que el binding se inicialice correctamente
    private val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Forzamos el modo de pantalla completa antes de setear la vista
        enableEdgeToEdge()

        // 2. Usamos el root del binding inflado por el lazy
        setContentView(binding.root)

        // 3. Manejo de Insets (Asegurate de que el ID del ConstraintLayout sea 'main')
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 4. Configuración del Botón
        binding.button.setOnClickListener {
            // Obtenemos el ID del RadioGroup
            val selectedId = binding.radioContenedor.checkedRadioButtonId

            if (selectedId != -1) {
                // Buscamos el RadioButton físicamente
                val radioButton = findViewById<RadioButton>(selectedId)

                // Extraemos el texto base (antes del salto de línea)
                val textoBruto = radioButton.text.toString()
                val sentimiento = if (textoBruto.contains("\n")) {
                    textoBruto.split("\n")[0]
                } else {
                    textoBruto
                }

                // Disparamos el Intent
                val intent = Intent(this, ResumenActivity::class.java).apply {
                    putExtra("INPUT_SENTIMIENTO", sentimiento)
                }
                startActivity(intent)

            } else {
                Toast.makeText(this, "Por favor, seleccioná una opción", Toast.LENGTH_SHORT).show()
            }
        }
    }
}