package org.example
import java.text.NumberFormat
import java.util.Locale

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val priceFormatter = NumberFormat.getNumberInstance(Locale("es", "CLP")).apply {
        maximumFractionDigits = 0
    }
    println("SISTEMA BOOKSMART")

    val catalogo = GestorPrestamo.inicioCatalogo()
    GestorPrestamo.mostrarCatalogo(catalogo)

    val librosSeleccionados= mutableListOf<Libro>()
    try{
        println("\n Seleccione libro para el prestamo (numeros separados por comas): 1,3")
        val seleccionInput = readlnOrNull()?:""
        val indicesSeleccionados = seleccionInput.split(',').map {it.trim().toInt()-1}

        print("Validando la solicitud.....")
        indicesSeleccionados.forEach(){
            index -> if(index in catalogo.indices){
                val libro = catalogo[index]
                if (libro is LibroFisico && libro.esReferencia){
                    println("--Libro ${index + 1}(${libro.titulo}) Libro(#2) no fue seleccionado, no se puede prestas...OK")
                }else{
                    librosSeleccionados.add(libro)
                }
            }
        }
        println("Verificacion de libros completada exitosamente")
    }catch (e: NumberFormatException){
        println("Error, por favor, ingrese los numeros separados por comas(,).")
        return@runBlocking
    }

    if(librosSeleccionados.isEmpty()){
        println("No se selecciono ningun libro valido para el prestamo")
        return@runBlocking
    }

    print("Tipo de usuario (estudiante/docente/externo):")
    val tipoUsuario = readlnOrNull() ?:"externo"

    println("\nProcesando prestamos...")
    val estadoFinal = GestorPrestamo.procesarPrestamo()
    println("Estado: En prestamos")




    val subtotal = librosSeleccionados.sumOf { it.precioBase }
    val (montoDescuento, porcentajeDescuento) = GestorPrestamo.aplicarDescuento(subtotal, tipoUsuario)
    val diasDeRetraso = 0
    val multa = GestorPrestamo.calcularMulta(diasDeRetraso)
    val total = subtotal - montoDescuento + multa

    manejarEstadoPrestamo(estadoFinal)

    println("======RESUMEN DE PRESTAMO======")
    librosSeleccionados.forEach{Libro ->
        println("--$${Libro.obtenerDescripcion()}")
    }
    println("SUBTOTAL: $${priceFormatter.format(subtotal).replace("CLP","")}")
    if (porcentajeDescuento > 0){
        println("Descuento $${tipoUsuario.replaceFirstChar { it.uppercase() }}($porcentajeDescuento%): -${priceFormatter.format(montoDescuento).replace("CLP","")}")
    }
    println("Multa por retraso: $${priceFormatter.format(multa).replace("CLP","")} (Sin retraso)")

    println("\nTOTAL: $${priceFormatter.format(total).replace("CLP","")}")
    println("\n Estado Final: En Prestamo")
    println("\nTiempo estimado para retiro/activacion digital: 3s")

}