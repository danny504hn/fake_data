package org.example.dades.impl

import net.datafaker.Faker
import org.example.dades.interficies.AtletaDAO
import org.example.dades.model.Atleta
import org.example.dades.EntrenadorDaoFactory
import org.example.dades.EquipDaoFactory
import kotlin.random.Random

class AtletaDaoImpl : AtletaDAO {

    val faker = Faker()
    val daoCoach = EntrenadorDaoFactory.CrearDao(EntrenadorDaoFactory.Origen.MEMORIA)
    val daoEquip = EquipDaoFactory.CrearDao(EquipDaoFactory.Origen.MEMORIA)


    private val dades = (1..200).map { id ->

        val coach = daoCoach.obtenirPerID(Random.Default.nextInt(1,200))!!.idEntrenadors
        val nom = faker.name().name()
        val cognom = faker.name().lastName()
        val genere = faker.gender().types()
        val edat = Random.Default.nextInt(18, 61)
        val descripcioCurta = faker.lorem().paragraph(2)
        val descripcioLlarga = faker.lorem().paragraph(10)
        val actiu = Random.Default.nextBoolean()
        val fotoPerfil = "https://example.com/fotos/$id.jpg"
        val equip = daoEquip.obtenirPerID(Random.Default.nextInt(1,200))!!.id
        val altura = Random.Default.nextInt(140, 210)
        val pes = Random.Default.nextDouble(30.0, 100.0)
        val correu = "${nom.lowercase()}.${cognom.lowercase()}@gmail.com"
        val objectiu = Atleta.ObjectiuFisic.values().random()
        val premis = setOf(
                Atleta.PremisIndividuals.values().random(),
                Atleta.PremisIndividuals.values().random()
            ).toMutableList()

        Atleta(
            id,
            coach,
            nom,
            cognom,
            genere,
            edat,
            descripcioCurta,
            descripcioLlarga,
            actiu,
            fotoPerfil,
            equip,
            altura,
            pes,
            correu,
            objectiu,
            premis
            )
        }.toMutableList()


    override fun insereix(atleta: Atleta): Boolean {
            if (dades.any{it.id == atleta.id})
                return false
            else{
                dades.add(atleta)
                return true
            }
        }

    override fun actualitza(atleta: Atleta): Boolean {
            val posicio = dades.indexOfFirst{it.id == atleta.id}
            if(posicio < 0)
                return false
            else{
                dades[posicio] = atleta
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

    override fun obtenirPerID(id: Int): Atleta? {
            return dades.firstOrNull{id == it.id}
        }

    override fun obtenirTots(): List<Atleta> {
            return dades
        }
}