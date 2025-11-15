package org.example.dades.interficies

import org.example.dades.model.Equip

interface EquipDao {
    fun insereix(equip: Equip): Boolean
    fun actualitza(equip : Equip): Boolean
    fun elimina(id : Int): Boolean
    fun obtenirPerID(id : Int): Equip?
    fun obtenirTots(): List<Equip>
}