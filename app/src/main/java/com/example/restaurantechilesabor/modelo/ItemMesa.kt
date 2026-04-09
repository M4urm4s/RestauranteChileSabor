package com.example.restaurantechilesabor.modelo

/**
 * Representa un ítem dentro del pedido de la mesa.
 *
 * Asocia un ItemMenu con la cantidad solicitada por el cliente.
 * Corresponde a la clase ItemMesa del diagrama de clases (Figura 2).
 *
 * @param itemMenu El ítem del menú seleccionado
 * @param cantidad Cantidad de unidades solicitadas
 */
data class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int = 0
) {
    /**
     * Calcula el subtotal del ítem.
     *
     * Multiplica la cantidad por el precio del ItemMenu.
     *
     * @return Subtotal en pesos chilenos (Int)
     */
    fun calcularSubtotal(): Int {
        return cantidad * itemMenu.precio
    }
}
