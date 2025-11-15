package org.example.dades

import org.example.dades.impl.EntrenadorDaoImpl
import org.example.dades.interficies.EntrenadorDAO

object EntrenadorDaoFactory {
    enum class Origen {
        MEMORIA, JSON, SQLITE, ROOM, JDBC
    }
    fun CrearDao(tipus : Origen) : EntrenadorDAO {
        return when(tipus){
            Origen.MEMORIA -> EntrenadorDaoImpl()
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()
        }
    }
}