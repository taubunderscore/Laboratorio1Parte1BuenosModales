package com.catedra.opcionb

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.activity.compose.BackHandler // Para interceptar el botón físico atrás [cite: 171, 189]

/**
 * Pantalla Principal - STATELESS (No maneja estado propio, se lo pasan) [cite: 122]
 */
@Composable
fun PantallaPrincipal(
    sentimientoSeleccionado: String,
    onSentimientoCambia: (String) -> Unit,
    onVerResumen: () -> Unit,
    modifier: Modifier = Modifier
) {
    val opciones = listOf("Excelente", "Bien", "Regular", "Mal")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¿Cómo te sentís hoy?",
            style = MaterialTheme.typography.headlineMedium,
        modifier = Modifier.padding(bottom = 24.dp)
        )

        // Simulamos el "RadioGroup" de forma declarativa con Compose
        opciones.forEach { texto ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (texto == sentimientoSeleccionado),
                        onClick = { onSentimientoCambia(texto) }
                    )
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (texto == sentimientoSeleccionado),
                    onClick = { onSentimientoCambia(texto) }
                )
                Text(
                    text = texto,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onVerResumen,
        // El botón se habilita solo si el usuario seleccionó una opción
        enabled = sentimientoSeleccionado.isNotBlank(),
        modifier = Modifier.fillMaxWidth()
        ) {
        Text("Ver Resumen")
    }
    }
}

/**
 * Pantalla de Detalle - STATELESS [cite: 164]
 */
@Composable
fun PantallaDetalle(
    sentimiento: String,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Intercepta el botón físico de retroceso del celular (Paso 4 del PDF) [cite: 170, 171, 189]
    BackHandler(onBack = onVolver)

    // Mapeamos el emoji y la descripción según el sentimiento recibido [cite: 105, 259]
    val emoji = when (sentimiento) {
        "Excelente" -> "😀"
        "Bien" -> "🙂"
        "Regular" -> "😐"
        "Mal" -> "🙁"
        else -> "😶"
    }

    val descripcion = when (sentimiento) {
        "Excelente" -> "¡Qué bueno! Todo está perfecto."
        "Bien" -> "Sin novedades, un día tranquilo."
        "Regular" -> "Podría haber sido mejor."
        "Mal" -> "Fue un día difícil, ¡fuerza!"
        else -> ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = emoji,
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Te sentís: $sentimiento",
            style = MaterialTheme.typography.headlineLarge,
        modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = descripcion,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedButton(
            onClick = onVolver,
        modifier = Modifier.fillMaxWidth()
        ) {
        Text("Volver")
    }
    }
}