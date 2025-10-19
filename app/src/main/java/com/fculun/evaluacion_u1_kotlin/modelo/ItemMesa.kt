package com.fculun.evaluacion_u1_kotlin.modelo

class ItemMesa(
    val platos: List<ItemMenu>,
    val cantidades: MutableList<Int> = MutableList(platos.size) { 0 }
)
