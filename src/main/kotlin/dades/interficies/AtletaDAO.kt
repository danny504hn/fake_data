package org.example.dades.interficies

import org.example.dades.model.Atleta

public interface AtletaDAO {
    fun insereix(atleta : Atleta): Boolean
    fun actualitza(atleta : Atleta): Boolean
    fun elimina(id : Int): Boolean
    fun obtenirPerID(id : Int): Atleta?
    fun obtenirTots(): List<Atleta>
}