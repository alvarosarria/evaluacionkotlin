package org.example

sealed class EstadoPrestamo
data class Devuelto(val mensaje: String): EstadoPrestamo()
data class EnPrestamo(val mensaje: String) : EstadoPrestamo()
data class Error(val mensaje: String) : EstadoPrestamo()
object Buscando: EstadoPrestamo()

fun manejarEstadoPrestamo(resultado: EstadoPrestamo){
    when(resultado){
        is Devuelto -> println("Estado: ${resultado.mensaje}")
        is EnPrestamo -> println("Estado: ${resultado.mensaje}")
        is Error -> println("Error libro no encontrado: ${resultado.mensaje}")
        Buscando -> println("Buscando Libro......")

    }


}