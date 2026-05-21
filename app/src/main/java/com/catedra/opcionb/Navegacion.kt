package com.catedra.opcionb

/**
 * Representa el estado de navegación de la aplicación de Buenos Modales.
 * Sealed class: garantiza que solo existen estas dos posibilidades de pantallas.
 * El compilador verifica que el when() cubra todos los casos[cite: 98].
 */
sealed class Pantalla {
    // La pantalla de los RadioButtons no lleva datos adjuntos [cite: 104]
    object Principal : Pantalla()

    // La pantalla de resumen lleva el sentimiento consigo (equivalente al Bundle/Intent) [cite: 99, 100, 105]
    data class Detalle(val sentimiento: String) : Pantalla()
}