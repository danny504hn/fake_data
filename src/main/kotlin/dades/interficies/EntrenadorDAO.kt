package org.example.dades.interficies

import org.example.dades.model.Entrenador

interface EntrenadorDAO {
    fun insereix(entrenador: Entrenador): Boolean
    fun actualitza(entrenador : Entrenador): Boolean
    fun elimina(id : Int): Boolean
    fun obtenirPerID(id : Int): Entrenador?
    fun obtenirTots(): List<Entrenador>
}