package com.fculun.evaluacion_u1_kotlin

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.fculun.evaluacion_u1_kotlin.modelo.ItemMenu
import com.fculun.evaluacion_u1_kotlin.modelo.ItemMesa
import com.fculun.evaluacion_u1_kotlin.modelo.CuentaMesa

class MainActivity : AppCompatActivity() {

    private var etCantPastel: EditText? = null
    private var etCantCazuela: EditText? = null
    private var tvValorComida: TextView? = null
    private var tvValorPropina: TextView? = null
    private var tvValorTotal: TextView? = null
    private var swPropina: Switch? = null

    private lateinit var itemMesa: ItemMesa
    private lateinit var cuenta: CuentaMesa

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Vincular vistas
        etCantPastel = findViewById<EditText>(R.id.etCantPastelDeChoclo)
        etCantCazuela = findViewById<EditText>(R.id.etCantCazuela)
        tvValorComida = findViewById<TextView>(R.id.tvValorComida)
        tvValorPropina = findViewById<TextView>(R.id.tvValorPropina)
        tvValorTotal = findViewById<TextView>(R.id.tvValorTotal)
        swPropina = findViewById<Switch>(R.id.swPropina)

        // Crear menú con la lista de platos
        val menu = listOf(
            ItemMenu("Pastel de Choclo", 36000),
            ItemMenu("Cazuela", 10000)
        )

        // Crear mesa y cuenta
        itemMesa = ItemMesa(menu)
        cuenta = CuentaMesa(itemMesa)

        // Función para calcular automáticamente
        fun calcularMontos() {
            // Actualizar cantidades según EditText
            itemMesa.cantidades[0] = etCantPastel?.text.toString().toIntOrNull() ?: 0
            itemMesa.cantidades[1] = etCantCazuela?.text.toString().toIntOrNull() ?: 0

            val totalComida = cuenta.totalComida()
            val propina = cuenta.calcularPropina(swPropina?.isChecked ?: false)
            val totalFinal = cuenta.totalFinal(swPropina?.isChecked ?: false)


            tvValorComida?.text = "$$totalComida"
            tvValorPropina?.text = "$$propina"
            tvValorTotal?.text = "$$totalFinal"
        }

        // Detectar cambios en EditText
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calcularMontos()
            }
        }

        etCantPastel?.addTextChangedListener(watcher)
        etCantCazuela?.addTextChangedListener(watcher)

        // Detectar cambio en switch
        swPropina?.setOnCheckedChangeListener { _, isChecked ->
            calcularMontos()
        }
    }
}
