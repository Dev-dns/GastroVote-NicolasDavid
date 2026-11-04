package com.example.gastrovotedavidns.logic

const val DESCUENTO_ESTUDIANTE = 0.10
fun calcularPrecio(precio: Double, cantidad: Int, descuento: Boolean): Double {
    val subtotal = precio * cantidad
    return if (descuento) subtotal * (1 - DESCUENTO_ESTUDIANTE) else subtotal
}