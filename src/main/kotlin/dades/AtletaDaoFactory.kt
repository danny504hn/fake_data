package org.example.dades

import org.example.dades.interficies.AtletaDAO
import org.example.dades.impl.AtletaDaoImpl

object AtletaDaoFactory {
    enum class Origen {
        MEMORIA, JSON, SQLITE, ROOM, JDBC
    }
    fun CrearDao(tipus : Origen) : AtletaDAO {
        return when(tipus){
            Origen.MEMORIA -> AtletaDaoImpl()
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()
        }
    }
}