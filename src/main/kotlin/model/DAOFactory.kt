package org.example.model
import org.example.dades.interficies.IDAO
object DAOFactory {
    enum class Origen {
        MEMORIA, JSON, SQLITE, ROOM, JDBC
    }
    fun CrearDao(tipus : Origen) : IDAO{
        return when(tipus){
            DAOFactory.Origen.MEMORIA -> IDAOImpl()
            DAOFactory.Origen.JSON -> TODO()
            DAOFactory.Origen.SQLITE -> TODO()
            DAOFactory.Origen.ROOM -> TODO()
            DAOFactory.Origen.JDBC -> TODO()
        }
    }
}