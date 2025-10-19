package com.fculun.evaluacion_u1_kotlin.modelo

class CuentaMesa(private val itemMesa: ItemMesa) {

    fun totalComida(): Int {
        var total = 0
        for (i in itemMesa.platos.indices) {
            total += itemMesa.platos[i].precio * itemMesa.cantidades[i]
        }
        return total
    }

    fun calcularPropina(conPropina: Boolean): Int {
        return if (conPropina) (totalComida() * 0.1).toInt() else 0
    }

    fun totalFinal(conPropina: Boolean): Int {
        return totalComida() + calcularPropina(conPropina)
    }
}
