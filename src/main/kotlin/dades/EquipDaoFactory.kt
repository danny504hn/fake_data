package org.example.dades

import org.example.dades.impl.EquipDaoImpl

import org.example.dades.interficies.EquipDao


object EquipDaoFactory {
    enum class Origen {
        MEMORIA, JSON, SQLITE, ROOM, JDBC
    }
    fun CrearDao(tipus : Origen) : EquipDao {
        return when(tipus){
            Origen.MEMORIA -> EquipDaoImpl()
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()
        }
    }
}