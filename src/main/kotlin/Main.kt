package org.example

import org.example.enumerators.Entrenaments
import org.example.enumerators.Objectius
import org.example.model.DAOFactory
import dades.model.Atleta
import org.example.dades.AtletaDaoFactory
import org.example.dades.EntrenadorDaoFactory
import org.example.dades.EquipDaoFactory
import org.example.dades.model.Entrenador
import org.example.dades.model.Equip

fun main(){
}




fun obtenirEquips() : List<Equip>{
    val daoEquip = EquipDaoFactory.CrearDao(EquipDaoFactory.Origen.MEMORIA)
    return daoEquip.obtenirTots()
}

fun obtenirEntrenador() : List<Entrenador>{
    val daoEntrenador = EntrenadorDaoFactory.CrearDao(EntrenadorDaoFactory.Origen.MEMORIA)
    return daoEntrenador.obtenirTots()
}

fun obtenirAtletas() : List<Atleta>{
    val daoAtletas = AtletaDaoFactory.CrearDao(AtletaDaoFactory.Origen.MEMORIA)
    return daoAtletas.obtenirTots()
}