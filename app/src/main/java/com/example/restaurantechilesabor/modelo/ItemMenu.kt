package com.example.restaurantechilesabor.modelo

/**
 * Data class que representa un platillo del menú del restaurante.
 *
 * Se utiliza una data class porque su propósito principal es mantener
 * datos. El compilador genera automáticamente equals(), hashCode(),
 * toString() y copy().
 *
 * @param nombre Nombre del platillo (ej: "Pastel de Choclo")
 * @param precio Precio del platillo en pesos chilenos
 */
data class ItemMenu(
    val nombre: String,
    val precio: Int
)
