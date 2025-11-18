package org.example.dades.impl

import org.example.dades.model.Atleta
import net.datafaker.Faker
import org.example.dades.AtletaDaoFactory
import org.example.dades.EntrenadorDaoFactory
import org.example.dades.EquipDaoFactory
import org.example.dades.interficies.EquipDao
import org.example.dades.model.Entrenador
import org.example.dades.model.Equip
import org.example.dades.model.Equip.Estat
import org.example.dades.model.Equip.Premis
import kotlin.random.Random

class EquipDaoImpl : EquipDao {

    var random = Random.nextInt()
    val faker = Faker()
    var daoEntrenador = EntrenadorDaoFactory.CrearDao(EntrenadorDaoFactory.Origen.MEMORIA)
    var daoAtleta = AtletaDaoFactory.CrearDao(AtletaDaoFactory.Origen.MEMORIA)

    val premis = listOf<Equip.Premis>(
        Premis.MEDALLAPLATA,
        Premis.MEDALLABRONZE,
        Premis.MEDALLADOR,
        Premis.SUBCAMPIO,
        Premis.CAMPIO
    )
    var ids = mutableListOf<Int>()
    val range = (1..200)
    val coach = daoEntrenador.obtenirPerID(random)
    val jugadorsDao = (1..20).map { player ->
        ids.add(daoAtleta.obtenirPerID(range.random())!!.id)
    }.toMutableList()




    private val dades = (1..200).map { id ->

        val entrenador = coach!!.idEntrenadors
        val jugadors  = ids
        val nom = faker.name().name()
        val ciutat = faker.country().capital()
        val pais = faker.country().name()
        val descripcio  = faker.lorem().paragraph(2)
        val descripcioLlarga = faker.lorem().paragraph(10)
        val actiu = Random.Default.nextBoolean()
        val fotoPerfil = "https://example.com/fotos/$id.jpg"
        val premis = setOf<Premis>(premis.random(),premis.random())
        val estatDelEquip = Estat.values().random()
        Equip(
            id,
            entrenador,
            jugadors,
            nom,
            ciutat,
            pais,
            descripcio,
            descripcioLlarga,
            actiu,
            fotoPerfil,
            premis,
            estatDelEquip
        )
    }.toMutableList()






    override fun insereix(equip: Equip): Boolean {
        if (dades.any{it.id == equip.id})
            return false
        else{
            dades.add(equip)
            return true
        }
    }

    override fun actualitza(equip: Equip): Boolean {
        val posicio = dades.indexOfFirst{it.id == equip.id}
        if(posicio < 0)
            return false
        else{
            dades[posicio] = equip
            return true
        }
    }

    override fun elimina(id: Int): Boolean {
        val posicio = dades.indexOfFirst{it.id == id}
        if(posicio < 0)
            return false
        else{
            dades.removeAt(posicio)
            return true
        }
    }

    override fun obtenirPerID(id: Int): Equip? {
        return dades.firstOrNull{id == it.id}
    }

    override fun obtenirTots(): List<Equip> {
        return dades
    }
}