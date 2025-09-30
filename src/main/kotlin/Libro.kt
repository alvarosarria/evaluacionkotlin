package org.example

open class Libro(
    val titulo: String,
    val autor: String,
    val precioBase: Int,
    val diasPrestamo: Int

){
    open fun obtenerDescripcion(): String{
        val tipo = when(this){
            is LibroFisico -> if(esReferencia)"(FISICO - Referencia: NO SE PRESTA)" else "(FISICO)"
            is LibroDigital -> if(drm) "(Digital - DRM)" else "(DIGITAL)"
            else -> ""
        }
        return "$titulo - $autor - $ $precioBase "
    }
}

class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Int,
    diasPrestamo:Int,
    val esReferencia: Boolean
): Libro(titulo,autor, precioBase, diasPrestamo){
    override fun obtenerDescripcion(): String {
        val infoBase = super.obtenerDescripcion()
        val infoExtra = if (esReferencia)"(Referencia: NO ES POSIBLE PRESTAR)" else "(Fisico)"
        return "$infoBase$infoExtra"
    }
}

class LibroDigital(
    titulo:String,
    autor:String,
    precioBase:Int,
    diasPrestamo: Int,
    val drm: Boolean
): Libro(titulo, autor, precioBase, diasPrestamo){
    override fun obtenerDescripcion(): String {
        val infoBase = super.obtenerDescripcion()
        val infoExtra = if (drm) "(Digital drm) " else "(Digital)"
        return "$infoBase$infoExtra"
    }
}

