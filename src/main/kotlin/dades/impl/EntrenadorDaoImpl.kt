package org.example.dades.impl

import org.example.dades.interficies.AtletaDAO
import net.datafaker.Faker
import org.example.dades.AtletaDaoFactory
import org.example.dades.EquipDaoFactory
import org.example.dades.interficies.EntrenadorDAO
import org.example.dades.model.Atleta
import org.example.dades.model.Entrenador
import org.example.dades.model.Entrenador.Certificacio
import org.example.dades.model.Entrenador.TipusEntrenador
import kotlin.collections.any
import kotlin.random.Random
import kotlin.random.nextInt

class EntrenadorDaoImpl : EntrenadorDAO {

    val dao  = AtletaDaoFactory.CrearDao(AtletaDaoFactory.Origen.MEMORIA)

    var random  = Random.nextInt()
    var faker = Faker();

    val certicacion = listOf(
        Certificacio.ISSA,
        Certificacio.NASM,
        Certificacio.ACE,
        Certificacio.NSCA
    )
    val tipus = listOf<TipusEntrenador>(
        TipusEntrenador.ATLETAS,
        TipusEntrenador.EQUIP
    )

    private val dades = (1..200).map { id ->
        val idAtleta = dao.obtenirPerID(Random.Default.nextInt(1,200))!!.id
        val nom = faker.name().name()
        val cognom = faker.name().lastName()
        val descripcio = faker.leagueOfLegends().quote()
        val descripcioLlarga = faker.bigBangTheory().quote()
        val historial  = faker.shakespeare().hamletQuote()
        val atletas = (1..20).map {
            dao.obtenirPerID(Random.nextInt(1, 200))!!.id
        }.toSet()
        val edat = Random.Default.nextInt(18,40)
        val fotoPerfil = "https://example.com/fotos/$id.jpg"
        val actiu = Random.Default.nextBoolean()
        val anysDeExperiencia = Random.Default.nextInt(3,10)
        val sou = Random.Default.nextDouble(0.1,0.3) *10000
        val certificacions  = setOf<Certificacio>(certicacion.random(),certicacion.random())
        val tipusEntrenador = tipus.random()
        Entrenador(
            id,
            nom,
            cognom,
            descripcio,
            descripcioLlarga,
            historial,
            atletas,
            edat,
            fotoPerfil,
            actiu,
            anysDeExperiencia,
            sou,
            certificacions,
            tipusEntrenador
        )
    }.toMutableList()
    override fun insereix(entrenador: Entrenador): Boolean {
        if (dades.any{it.idEntrenadors == entrenador.idEntrenadors})
            return false
        else{
            dades.add(entrenador)
            return true
        }
    }

    override fun actualitza(entrenador: Entrenador): Boolean {
        val posicio = dades.indexOfFirst{it.idEntrenadors == entrenador.idEntrenadors}
        if(posicio < 0)
            return false
        else{
            dades[posicio] = entrenador
            return true
        }
    }

    override fun elimina(id: Int): Boolean {
        val posicio = dades.indexOfFirst{it.idEntrenadors == id}
        if(posicio < 0)
            return false
        else{
            dades.removeAt(posicio)
            return true
        }
    }

    override fun obtenirPerID(id: Int): Entrenador? {
        return dades.firstOrNull{id == it.idEntrenadors}
    }

    override fun obtenirTots(): List<Entrenador> {
        return dades
    }
}