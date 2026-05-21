package com.catedra.opcionb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Habilita el diseño de pantalla completa de borde a borde

        setContent {
            // Ponemos el contenedor de estado principal aquí
            var pantallaActual by remember { mutableStateOf<Pantalla>(Pantalla.Principal) }
            var sentimiento by remember { mutableStateOf("") }

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                // El motor de navegación: un simple "when" que reacciona al estado
                when (val pantalla = pantallaActual) {
                    is Pantalla.Principal -> {
                        PantallaPrincipal(
                            sentimientoSeleccionado = sentimiento,
                            onSentimientoCambia = { nuevoSentimiento ->
                                sentimiento = nuevoSentimiento
                            },
                            onVerResumen = {
                                // Navegamos cambiando el estado y pasándole el dato
                                pantallaActual = Pantalla.Detalle(sentimiento)
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    is Pantalla.Detalle -> {
                        PantallaDetalle(
                            sentimiento = pantalla.sentimiento,
                            onVolver = {
                                // Volvemos cambiando el estado a la pantalla inicial
                                pantallaActual = Pantalla.Principal
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}