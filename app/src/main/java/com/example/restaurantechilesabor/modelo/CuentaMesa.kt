package com.example.restaurantechilesabor.modelo

import java.text.NumberFormat
import java.util.Locale

/**
 * Representa la cuenta de una mesa del restaurante.
 *
 * Gestiona la lista de ítems del pedido y los cálculos
 * de totales con y sin propina. Corresponde a la clase
 * CuentaMesa del diagrama de clases (Figura 2).
 *
 * @param mesa Número identificador de la mesa
 */
class CuentaMesa(val mesa: Int) {

    private val _items: MutableList<ItemMesa> = mutableListOf()

    var aceptaPropina: Boolean = true

    private val porcentajePropina: Double = 0.10

    private val formateadorMoneda: NumberFormat = NumberFormat
        .getCurrencyInstance(Locale.Builder().setLanguage("es").setRegion("CL").build())

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        _items.add(ItemMesa(itemMenu, cantidad))
    }

    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            (calcularTotalSinPropina() * porcentajePropina).toInt()
        } else {
            0
        }
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }

    fun formatearMonto(monto: Int): String {
        return formateadorMoneda.format(monto)
    }
}