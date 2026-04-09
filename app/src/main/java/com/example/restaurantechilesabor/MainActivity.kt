package com.example.restaurantechilesabor

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.restaurantechilesabor.modelo.CuentaMesa
import com.example.restaurantechilesabor.modelo.ItemMenu
import com.example.restaurantechilesabor.modelo.ItemMesa

/**
 * Activity principal de la aplicacion de toma de pedidos.
 *
 * Conecta la interfaz XML con las clases del modelo y
 * gestiona los eventos de usuario para actualizar los
 * montos dinamicamente.
 */
class MainActivity : AppCompatActivity() {

    // === REFERENCIAS A CONTROLES DE LA INTERFAZ ===
    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvSubtotalGeneral: TextView
    private lateinit var tvPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var swPropina: SwitchCompat

    // === INSTANCIAS DEL MODELO ===
    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var itemPastel: ItemMesa
    private lateinit var itemCazuela: ItemMesa

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarModelo()
        inicializarVistas()
        configurarEventos()
    }

    private fun inicializarModelo() {
        val pastelDeChoclo = ItemMenu("Pastel de Choclo", 12000)
        val cazuela = ItemMenu("Cazuela", 10000)

        itemPastel = ItemMesa(pastelDeChoclo)
        itemCazuela = ItemMesa(cazuela)

        cuentaMesa = CuentaMesa(1)
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)
    }

    private fun inicializarVistas() {
        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvSubtotalGeneral = findViewById(R.id.tvSubtotalGeneral)
        tvPropina = findViewById(R.id.tvPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
        swPropina = findViewById(R.id.swPropina)
    }

    private fun configurarEventos() {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {}

            override fun afterTextChanged(s: Editable?) {
                actualizarTotales()
            }
        }

        etCantidadPastel.addTextChangedListener(textWatcher)
        etCantidadCazuela.addTextChangedListener(textWatcher)

        swPropina.setOnCheckedChangeListener { _: CompoundButton, _: Boolean ->
            actualizarTotales()
        }
    }

    @Suppress("SetTextI18n")
    private fun actualizarTotales() {
        val cantPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

        itemPastel.cantidad = cantPastel
        itemCazuela.cantidad = cantCazuela
        cuentaMesa.aceptaPropina = swPropina.isChecked

        tvSubtotalPastel.text =
            "Subtotal: ${cuentaMesa.formatearMonto(itemPastel.calcularSubtotal())}"
        tvSubtotalCazuela.text =
            "Subtotal: ${cuentaMesa.formatearMonto(itemCazuela.calcularSubtotal())}"
        tvSubtotalGeneral.text =
            "Subtotal: ${cuentaMesa.formatearMonto(cuentaMesa.calcularTotalSinPropina())}"
        tvPropina.text =
            "Propina (10%): ${cuentaMesa.formatearMonto(cuentaMesa.calcularPropina())}"
        tvTotalFinal.text =
            "TOTAL: ${cuentaMesa.formatearMonto(cuentaMesa.calcularTotalConPropina())}"
    }
}