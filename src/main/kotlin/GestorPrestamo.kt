
package org.example

import kotlinx.coroutines.delay
import kotlin.math.roundToInt

object GestorPrestamo{

    fun inicioCatalogo(): List<Libro>{
        return listOf(
            LibroFisico("Estructura de datos", "Goodrich", 15500, diasPrestamo = 7, esReferencia = false ),
            LibroFisico("Diccionario del programador","Varios",12800, diasPrestamo = 5, esReferencia = true),
            LibroDigital("Programacion Kotlin","Juan Azocar", 20500, diasPrestamo = 10, drm = true),
            LibroDigital("Programacion POO","Juan Azocar", 12670, diasPrestamo = 5, drm = false)
        )
    }

    fun mostrarCatalogo(catalogo: List<Libro>){
        println("Catalogo disponible")
        catalogo.forEachIndexed{index, libro -> println("${index + 1}. ${libro.obtenerDescripcion()}") }
    }


    suspend fun procesarPrestamo(): EstadoPrestamo{
        manejarEstadoPrestamo(Buscando)
        delay(3000)
        return EnPrestamo("Libro prestado exitosamente")
    }

    fun aplicarDescuento(subtotal: Int, tipoUsuario: String): Pair<Int,Int>{
        val porcentaje = when(tipoUsuario.lowercase()){
            "estudiante" -> 10
            "docente" -> 15
            else -> 0
        }
        val montoDescuento = (subtotal*(porcentaje/100.0)).roundToInt()
        return Pair(montoDescuento, porcentaje)
    }

    fun calcularMulta(diasRetraso: Int):Int{
        val costoDia = 500
        return if (diasRetraso > 0){
            diasRetraso * costoDia

        }else{
            0
        }
    }
}