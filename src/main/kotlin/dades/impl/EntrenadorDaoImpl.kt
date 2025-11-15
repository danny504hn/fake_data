package org.example.dades.impl

import net.datafaker.Faker
import org.example.dades.interficies.EntrenadorDAO
import org.example.dades.model.Atleta
import org.example.dades.model.Entrenador
import org.example.enumerators.Entrenaments
import kotlin.collections.any
import kotlin.random.Random

class EntrenadorDaoImpl : EntrenadorDAO {
    var id = 1;
    var random  = Random.nextInt()
    var faker = Faker();
    val certicacions = listOf(
        Entrenador.Certificacio.ISSA,
        Entrenador.Certificacio.NASM
    )
    private val dades = (1..200).map { id ->
        val nom = faker.name().name()
        val cognom = faker.name().lastName()
        val descripcio = faker.leagueOfLegends().quote()
        Entrenador(
            id,
            faker.name().name(),
            faker.name().lastName(),
            descripcio,
            faker.shakespeare().hamletQuote(),
            faker.hipster().word(),
            random,
            faker.image().base64PNG(),
            faker.bool().bool(),
            random,
            1125.0,
            Entrenaments.POWERLIFTING,
            certicacions,
            Entrenador.TipusEntrenador.ATLETAS
        )
    }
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